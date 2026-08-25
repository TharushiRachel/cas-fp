package lk.sampath.cas_facility_paper.service.impl;

import jakarta.transaction.Transactional;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperRepository;
import lk.sampath.cas_facility_paper.service.helper.FacilityPaperDraftHelper;
import lk.sampath.cas_facility_paper.service.FacilityPaperService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class FacilityPaperServiceImpl implements FacilityPaperService {

	private final FacilityPaperRepository facilityPaperRepository;
	private final FacilityPaperDraftHelper facilityPaperChildHelper;

	public FacilityPaperServiceImpl(
			FacilityPaperRepository facilityPaperRepository,
			FacilityPaperDraftHelper facilityPaperChildHelper) {
		this.facilityPaperRepository = facilityPaperRepository;
		this.facilityPaperChildHelper = facilityPaperChildHelper;
	}

	@Override
	@Transactional
	public FacilityPaperDTO draftFacilityPaper(FacilityPaperDTO facilityPaperDTO) {

		FacilityPaper facilityPaper = buildDraftFacilityPaper(facilityPaperDTO);
		FacilityPaper saved = facilityPaperRepository.saveAndFlush(facilityPaper);

		facilityPaperChildHelper.saveChildren(saved, facilityPaperDTO);

		return toDTO(saved);
	}

	private FacilityPaper buildDraftFacilityPaper(FacilityPaperDTO dto) {
		log.info("START : buildDraftFacilityPaper - FacilityPaperServiceImpl | FacilityPaperDTO : {}", dto);
		FacilityPaper facilityPaper = new FacilityPaper();

		if (dto.getFacilityPaperId() != null) {
			facilityPaper = facilityPaperRepository.findById(dto.getFacilityPaperId()).orElse(new FacilityPaper());
		}

		facilityPaper.setFpRefNumber(dto.getFpRefNumber());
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

		log.info("END : buildDraftFacilityPaper - FacilityPaperServiceImpl | FacilityPaperDTO : {}", dto);
		return facilityPaper;
	}

	private FacilityPaperDTO toDTO(FacilityPaper saved) {
		FacilityPaperDTO dto = new FacilityPaperDTO(saved);
		//facilityPaperChildHelper.populateChildDTOs(saved, dto);
		return dto;
	}
}