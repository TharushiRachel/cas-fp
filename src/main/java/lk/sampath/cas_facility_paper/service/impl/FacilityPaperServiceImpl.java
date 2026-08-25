package lk.sampath.cas_facility_paper.service.impl;

import jakarta.transaction.Transactional;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperCommentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperGenerateRQ;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperReplicationRQ;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.enums.WebAuditSubCategory;
import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperRepository;
import lk.sampath.cas_facility_paper.service.FacilityPaperService;
import lk.sampath.cas_facility_paper.service.IntegrationService;
import lk.sampath.cas_facility_paper.service.audit.WebAuditService;
import lk.sampath.cas_facility_paper.service.helper.ApplicationFormFacilityPaperHelper;
import lk.sampath.cas_facility_paper.service.helper.FacilityPaperCommentHelper;
import lk.sampath.cas_facility_paper.service.helper.FacilityPaperDraftHelper;
import lk.sampath.cas_facility_paper.service.helper.FacilityPaperFacilityHelper;
import lk.sampath.cas_facility_paper.service.helper.FacilityPaperHistoryHelper;
import lk.sampath.cas_facility_paper.service.helper.FacilityPaperReplicationHelper;
import lk.sampath.cas_facility_paper.service.helper.TemplateValidationHelper;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class FacilityPaperServiceImpl implements FacilityPaperService {

	private final FacilityPaperRepository facilityPaperRepository;
	private final FacilityPaperDraftHelper facilityPaperChildHelper;
	private final IntegrationService integrationService;
	private final TemplateValidationHelper templateValidationHelper;
	private final FacilityPaperFacilityHelper facilityPaperFacilityHelper;
	private final FacilityPaperHistoryHelper facilityPaperHistoryHelper;
	private final FacilityPaperCommentHelper facilityPaperCommentHelper;
	private final WebAuditService webAuditService;
	private final ApplicationFormFacilityPaperHelper applicationFormFacilityPaperHelper;
	private final FacilityPaperReplicationHelper facilityPaperReplicationHelper;

	public FacilityPaperServiceImpl(
			FacilityPaperRepository facilityPaperRepository,
			FacilityPaperDraftHelper facilityPaperChildHelper,
			IntegrationService integrationService,
			TemplateValidationHelper templateValidationHelper,
			FacilityPaperFacilityHelper facilityPaperFacilityHelper,
			FacilityPaperHistoryHelper facilityPaperHistoryHelper,
			FacilityPaperCommentHelper facilityPaperCommentHelper,
			WebAuditService webAuditService,
			ApplicationFormFacilityPaperHelper applicationFormFacilityPaperHelper,
			FacilityPaperReplicationHelper facilityPaperReplicationHelper) {
		this.facilityPaperRepository = facilityPaperRepository;
		this.facilityPaperChildHelper = facilityPaperChildHelper;
		this.integrationService = integrationService;
		this.templateValidationHelper = templateValidationHelper;
		this.facilityPaperFacilityHelper = facilityPaperFacilityHelper;
		this.facilityPaperHistoryHelper = facilityPaperHistoryHelper;
		this.facilityPaperCommentHelper = facilityPaperCommentHelper;
		this.webAuditService = webAuditService;
		this.applicationFormFacilityPaperHelper = applicationFormFacilityPaperHelper;
		this.facilityPaperReplicationHelper = facilityPaperReplicationHelper;
	}

	@Override
	@Transactional
	public FacilityPaperDTO draftFacilityPaper(FacilityPaperDTO facilityPaperDTO) {
		log.info("START : draftFacilityPaper - FacilityPaperServiceImpl | FacilityPaperDTO : {}", facilityPaperDTO);

		boolean isNewFacilityPaper = facilityPaperDTO.getFacilityPaperId() == null;
		templateValidationHelper.validateUpcTemplate(facilityPaperDTO.getUpcTemplateId());
		templateValidationHelper.validateWorkflowTemplate(facilityPaperDTO.getWorkflowTemplateId());
		facilityPaperChildHelper.applyDraftDefaults(facilityPaperDTO, isNewFacilityPaper);

		FacilityPaper facilityPaper = buildDraftFacilityPaper(facilityPaperDTO, isNewFacilityPaper);
		FacilityPaper saved = facilityPaperRepository.saveAndFlush(facilityPaper);

		facilityPaperChildHelper.saveChildren(saved, facilityPaperDTO);
		String createdBy = resolveCreatedBy(facilityPaperDTO);
		facilityPaperFacilityHelper.saveFacilities(saved, facilityPaperDTO.getFacilityDTOList(), createdBy);
		facilityPaperCommentHelper.saveComments(saved, facilityPaperDTO.getFpCommentDTOList(), createdBy);
		facilityPaperHistoryHelper.saveDraftHistory(saved, facilityPaperDTO.getAssignment(),
				"Draft by " + resolveAssignDisplayName(facilityPaperDTO));
		if (facilityPaperDTO.getBankAccountId() == null && saved.getBankAccountID() != null) {
			saved.setBankAccountID(saved.getBankAccountID());
			facilityPaperRepository.save(saved);
		}

		FacilityPaperDTO response = toDTO(saved);
		webAuditService.saveFacilityPaperAudit(response, isNewFacilityPaper ? null : facilityPaperDTO.getFacilityPaperId(),
				createdBy, resolveUserId(facilityPaperDTO),
				isNewFacilityPaper ? WebAuditSubCategory.FACILITY_PAPER_ADD : WebAuditSubCategory.FACILITY_PAPER_EDIT);

		log.info("END : draftFacilityPaper - FacilityPaperServiceImpl | FacilityPaperID : {}", saved.getFacilityPaperID());
		return response;
	}

	@Override
	@Transactional
	public FacilityPaperDTO draftFacilityPaperByApplicationForm(FacilityPaperGenerateRQ generateRQ) {
		log.info("START : draftFacilityPaperByApplicationForm | {}", generateRQ);
		FacilityPaperDTO response = applicationFormFacilityPaperHelper.draftFromApplicationForm(generateRQ);
		log.info("END : draftFacilityPaperByApplicationForm | {}", response.getFacilityPaperId());
		return response;
	}

	@Override
	@Transactional
	public FacilityPaperDTO replicateFacilityPaper(FacilityPaperReplicationRQ replicationRQ) {
		log.info("START : replicateFacilityPaper | {}", replicationRQ);
		FacilityPaperDTO response = facilityPaperReplicationHelper.replicate(replicationRQ);
		log.info("END : replicateFacilityPaper | {}", response.getFacilityPaperId());
		return response;
	}

	@Override
	@Transactional
	public FacilityPaperDTO addEditComment(FacilityPaperCommentDTO commentDTO) {
		log.info("START : addEditComment | {}", commentDTO);
		String createdBy = commentDTO.getCreatedUser() != null ? commentDTO.getCreatedUser() : "SYSTEM";
		facilityPaperCommentHelper.addEditComment(commentDTO, createdBy);
		FacilityPaper saved = facilityPaperRepository.findById(commentDTO.getFacilityPaperId())
				.orElseThrow(() -> new ApiRequestException(
						"Facility paper not found with id: " + commentDTO.getFacilityPaperId()));
		FacilityPaperDTO response = toDTO(saved);
		log.info("END : addEditComment | {}", response.getFacilityPaperId());
		return response;
	}

	private FacilityPaper buildDraftFacilityPaper(FacilityPaperDTO dto, boolean isNewFacilityPaper) {
		log.info("START : buildDraftFacilityPaper - FacilityPaperServiceImpl | FacilityPaperDTO : {}", dto);
		FacilityPaper facilityPaper = new FacilityPaper();

		if (!isNewFacilityPaper) {
			facilityPaper = facilityPaperRepository.findById(dto.getFacilityPaperId()).orElse(new FacilityPaper());
		}

		if (isNewFacilityPaper || facilityPaper.getFpRefNumber() == null) {
			facilityPaper.setFpRefNumber(integrationService.getFpRefNumber());
		} else if (dto.getFpRefNumber() != null) {
			facilityPaper.setFpRefNumber(dto.getFpRefNumber());
		}

		facilityPaper.setFacilityPaperNumber(dto.getFacilityPaperNumber());
		facilityPaper.setUpcTemplateID(dto.getUpcTemplateId());
		facilityPaper.setWorkFlowTemplateID(dto.getWorkflowTemplateId());
		facilityPaper.setLeadID(dto.getLeadId());
		facilityPaper.setLeadRefNumber(dto.getLeadRefNumber());
		facilityPaper.setLeadType(dto.getLeadType());
		facilityPaper.setApplicationFormID(dto.getApplicationFormId());
		facilityPaper.setApplicationFormType(dto.getApplicationFormType());
		facilityPaper.setApplicationFormRefNumber(dto.getApplicationFormRefNumber());
		facilityPaper.setBranchCode(dto.getBranchCode());
		facilityPaper.setDasCaseID(dto.getDasCaseId());
		facilityPaper.setBankAccountID(dto.getBankAccountId());

		log.info("END : buildDraftFacilityPaper - FacilityPaperServiceImpl | FacilityPaperDTO : {}", dto);
		return facilityPaper;
	}

	private String resolveCreatedBy(FacilityPaperDTO dto) {
		if (dto.getAssignment() != null && dto.getAssignment().getCurrentAssignUser() != null) {
			return dto.getAssignment().getCurrentAssignUser();
		}
		return "SYSTEM";
	}

	private Long resolveUserId(FacilityPaperDTO dto) {
		if (dto.getAssignment() != null) {
			return dto.getAssignment().getCurrentAssignUserId();
		}
		return null;
	}

	private String resolveAssignDisplayName(FacilityPaperDTO dto) {
		if (dto.getAssignment() != null && dto.getAssignment().getAssignUserDisplayName() != null) {
			return dto.getAssignment().getAssignUserDisplayName();
		}
		return resolveCreatedBy(dto);
	}

	private FacilityPaperDTO toDTO(FacilityPaper saved) {
		FacilityPaperDTO dto = new FacilityPaperDTO(saved);
		dto.setFpCommentDTOList(facilityPaperCommentHelper.loadComments(saved.getFacilityPaperID()));
		return dto;
	}
}
