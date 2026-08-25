package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperAssignmentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperGenerateRQ;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.applicationform.AfComment;
import lk.sampath.cas_facility_paper.entity.applicationform.AfFacility;
import lk.sampath.cas_facility_paper.entity.applicationform.AfFacilityDocument;
import lk.sampath.cas_facility_paper.entity.applicationform.AfFacilityInterestRate;
import lk.sampath.cas_facility_paper.entity.applicationform.AfFacilityVitalInfoData;
import lk.sampath.cas_facility_paper.entity.applicationform.AfStatusHistory;
import lk.sampath.cas_facility_paper.entity.applicationform.ApplicationForm;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.Facility;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityDocument;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityInterestRate;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityVitalInfoData;
import lk.sampath.cas_facility_paper.entity.master.WorkFlowTemplate;
import lk.sampath.cas_facility_paper.enums.ApplicationFormStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.WebAuditSubCategory;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityRepository;
import lk.sampath.cas_facility_paper.repository.applicationform.ApplicationFormRepository;
import lk.sampath.cas_facility_paper.service.IntegrationService;
import lk.sampath.cas_facility_paper.service.audit.WebAuditService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;

@Component
@Log4j2
public class ApplicationFormFacilityPaperHelper {

    private final ApplicationFormRepository applicationFormRepository;
    private final FacilityPaperRepository facilityPaperRepository;
    private final FacilityPaperDraftHelper facilityPaperDraftHelper;
    private final TemplateValidationHelper templateValidationHelper;
    private final IntegrationService integrationService;
    private final FacilityRepository facilityRepository;
    private final FacilityPaperHistoryHelper facilityPaperHistoryHelper;
    private final FacilityPaperCommentHelper facilityPaperCommentHelper;
    private final WebAuditService webAuditService;

    public ApplicationFormFacilityPaperHelper(
            ApplicationFormRepository applicationFormRepository,
            FacilityPaperRepository facilityPaperRepository,
            FacilityPaperDraftHelper facilityPaperDraftHelper,
            TemplateValidationHelper templateValidationHelper,
            IntegrationService integrationService,
            FacilityRepository facilityRepository,
            FacilityPaperHistoryHelper facilityPaperHistoryHelper,
            FacilityPaperCommentHelper facilityPaperCommentHelper,
            WebAuditService webAuditService) {
        this.applicationFormRepository = applicationFormRepository;
        this.facilityPaperRepository = facilityPaperRepository;
        this.facilityPaperDraftHelper = facilityPaperDraftHelper;
        this.templateValidationHelper = templateValidationHelper;
        this.integrationService = integrationService;
        this.facilityRepository = facilityRepository;
        this.facilityPaperHistoryHelper = facilityPaperHistoryHelper;
        this.facilityPaperCommentHelper = facilityPaperCommentHelper;
        this.webAuditService = webAuditService;
    }

    public FacilityPaperDTO draftFromApplicationForm(FacilityPaperGenerateRQ generateRQ) {
        if (generateRQ == null || generateRQ.getApplicationFormId() == null) {
            throw new ApiRequestException("Application form ID is required");
        }

        ApplicationForm applicationForm = applicationFormRepository.findById(generateRQ.getApplicationFormId())
                .orElseThrow(() -> new ApiRequestException("Application Form not found with id: " + generateRQ.getApplicationFormId()));

        WorkFlowTemplate defaultWorkflow = templateValidationHelper.getDefaultApprovedWorkflowTemplate();
        LocalDateTime now = LocalDateTime.now();
        String createdBy = generateRQ.resolveCreatedBy();

        applicationForm.setCurrentApplicationFormStatus(ApplicationFormStatus.PAPER_CREATED);

        FacilityPaperDTO draftDTO = buildDraftDto(generateRQ, applicationForm, defaultWorkflow);
        facilityPaperDraftHelper.applyDraftDefaults(draftDTO, true);
        draftDTO.getSettings().setIsEsgPaper(applicationForm.getIsESGPaper());
        draftDTO.getSettings().setIsEsgApproved(applicationForm.getIsESGApproved());
        draftDTO.getSettings().setApprovedEsgScore(applicationForm.getApprovedESGScore());

        FacilityPaper facilityPaper = new FacilityPaper();
        facilityPaper.setFpRefNumber(integrationService.getFpRefNumber());
        facilityPaper.setUpcTemplateID(draftDTO.getUpcTemplateId());
        facilityPaper.setWorkFlowTemplateID(draftDTO.getWorkflowTemplateId());
        facilityPaper.setLeadID(applicationForm.getLeadID());
        facilityPaper.setApplicationFormID(applicationForm.getApplicationFormID());
        facilityPaper.setApplicationFormType(applicationForm.getFormType());
        facilityPaper.setApplicationFormRefNumber(applicationForm.getAfRefNumber());
        facilityPaper.setBranchCode(applicationForm.getBranchCode());

        FacilityPaper saved = facilityPaperRepository.saveAndFlush(facilityPaper);
        facilityPaperDraftHelper.saveChildren(saved, draftDTO);

        copyFacilities(saved, applicationForm, createdBy, now);

        FacilityPaperAssignmentDTO assignment = draftDTO.getAssignment();
        facilityPaperHistoryHelper.saveDraftHistory(saved, assignment,
                "Drafted Facility Paper from Application Ref No : " + applicationForm.getAfRefNumber());
        facilityPaperCommentHelper.saveDraftComment(saved, assignment, generateRQ.resolveComment(),
                "Drafted Facility Paper from Application Ref No : " + applicationForm.getAfRefNumber(), createdBy);

        addApplicationFormHistory(applicationForm, generateRQ, saved, now, createdBy);
        applicationFormRepository.saveAndFlush(applicationForm);

        FacilityPaperDTO response = new FacilityPaperDTO(saved);
        response.setFpCommentDTOList(facilityPaperCommentHelper.loadComments(saved.getFacilityPaperID()));
        webAuditService.saveFacilityPaperAudit(response, null, createdBy, generateRQ.getCurrentAssignUserId(),
                WebAuditSubCategory.FACILITY_PAPER_ADD);
        log.info("Facility paper {} drafted from application form {}", saved.getFacilityPaperID(), applicationForm.getApplicationFormID());
        return response;
    }

    private FacilityPaperDTO buildDraftDto(FacilityPaperGenerateRQ generateRQ, ApplicationForm applicationForm,
                                           WorkFlowTemplate defaultWorkflow) {
        FacilityPaperDTO dto = new FacilityPaperDTO();
        dto.setApplicationFormId(applicationForm.getApplicationFormID());
        dto.setApplicationFormType(applicationForm.getFormType());
        dto.setApplicationFormRefNumber(applicationForm.getAfRefNumber());
        dto.setLeadId(applicationForm.getLeadID());
        dto.setBranchCode(applicationForm.getBranchCode());
        dto.setWorkflowTemplateId(defaultWorkflow.getWorkFlowTemplateID());

        FacilityPaperAssignmentDTO assignment = new FacilityPaperAssignmentDTO();
        assignment.setCurrentAssignUser(generateRQ.getCurrentAssignUser());
        assignment.setCurrentAssignUserId(generateRQ.getCurrentAssignUserId());
        assignment.setCurrentAssignAdUserId(generateRQ.getCurrentAssignAdUserId() != null
                ? generateRQ.getCurrentAssignAdUserId() : generateRQ.getCurrentAssignUser());
        assignment.setAssignUserDisplayName(generateRQ.getAssignUserDisplayName());
        assignment.setAssignUserUpmId(generateRQ.getAssignUserUpmId());
        assignment.setAssignUserUpmGroupCode(generateRQ.getAssignUserUpmGroupCode());
        assignment.setCurrentAssignUserDivCode(generateRQ.getCurrentAssignUserDivCode());
        assignment.setCreatedUserBranchCode(applicationForm.getBranchCode());
        assignment.setCreatedUserDisplayName(generateRQ.getCreatedUserDisplayName());
        assignment.setAssignDepartmentCode(null);
        dto.setAssignment(assignment);
        return dto;
    }

    private void copyFacilities(FacilityPaper facilityPaper, ApplicationForm applicationForm, String createdBy,
                                LocalDateTime now) {
        for (AfFacility afFacility : applicationForm.getParentAfFacilitiesFirst()) {
            if (afFacility.getStatus() != null && afFacility.getStatus() != Status.ACT) {
                continue;
            }
            Facility facility = new Facility();
            facility.setFacilityPaper(facilityPaper);
            facility.setFacilityRefCode(afFacility.getFacilityRefCode());
            facility.setCreditFacilityTemplate(afFacility.getCreditFacilityTemplate());
            facility.setCreditFacilityType(afFacility.getCreditFacilityType());
            facility.setFacilityCurrency(afFacility.getFacilityCurrency());
            facility.setDisbursementAccNumber(afFacility.getDisbursementAccNumber());
            facility.setFacilityAmount(afFacility.getFacilityAmount());
            facility.setExistingAmount(afFacility.getExistingAmount());
            facility.setOriginalAmount(afFacility.getOriginalAmount());
            facility.setIsCooperate(afFacility.getIsCooperate());
            facility.setOutstandingAmount(afFacility.getOutstandingAmount());
            facility.setSectorID(afFacility.getSectorID());
            facility.setSubSectorID(afFacility.getSubSectorID());
            facility.setCashFlowGenerationSectorID(afFacility.getCashFlowGenerationSectorID());
            facility.setPurposeOfAdvance(afFacility.getPurposeOfAdvance());
            facility.setFacilityType(afFacility.getFacilityType());
            facility.setIsOneOff(afFacility.getIsOneOff());
            facility.setDirectFacility(afFacility.getDirectFacility());
            facility.setSeriesOfLoans(afFacility.getSeriesOfLoans());
            facility.setRevolving(afFacility.getRevolving());
            facility.setReduction(afFacility.getReduction());
            facility.setEnhancement(afFacility.getEnhancement());
            facility.setRepayment(afFacility.getRepayment());
            facility.setCondition(afFacility.getCondition());
            facility.setPurpose(afFacility.getPurpose());
            facility.setIsNew(afFacility.getIsNew());
            facility.setDisplayOrder(afFacility.getDisplayOrder());
            facility.setRemark(afFacility.getRemark());
            facility.setParentFacilityID(afFacility.getParentFacilityID());
            facility.setStatus(afFacility.getStatus() != null ? afFacility.getStatus() : Status.ACT);
            facility.setCreatedBy(createdBy);
            facility.setCreatedDate(now);

            copyAfVitalInfo(afFacility, facility, createdBy, now);
            copyAfInterestRates(afFacility, facility, createdBy, now);
            copyAfDocuments(afFacility, facility, createdBy, now);
            facilityRepository.save(facility);
        }
    }

    private void copyAfVitalInfo(AfFacility afFacility, Facility facility, String createdBy, LocalDateTime now) {
        for (AfFacilityVitalInfoData vitalInfo : safe(afFacility.getAfFacilityVitalInfoData())) {
            FacilityVitalInfoData copied = new FacilityVitalInfoData();
            copied.setCftVitalInfoID(vitalInfo.getCftVitalInfoID());
            copied.setVitalInfoName(vitalInfo.getVitalInfoName());
            copied.setVitalInfoData(vitalInfo.getVitalInfoData());
            copied.setMandatory(vitalInfo.getMandatory());
            copied.setDisplayOrder(vitalInfo.getDisplayOrder());
            copied.setStatus(vitalInfo.getStatus() != null ? vitalInfo.getStatus() : Status.ACT);
            copied.setCreatedBy(createdBy);
            copied.setCreatedDate(now);
            facility.addVitalInfo(copied);
        }
    }

    private void copyAfInterestRates(AfFacility afFacility, Facility facility, String createdBy, LocalDateTime now) {
        for (AfFacilityInterestRate rate : safe(afFacility.getAfFacilityInterestRates())) {
            FacilityInterestRate copied = new FacilityInterestRate();
            copied.setCftInterestRateID(rate.getCftInterestRateID());
            copied.setRateCode(rate.getRateCode());
            copied.setUserComment(rate.getUserComment());
            copied.setValue(rate.getValue());
            copied.setIsDefault(rate.getIsDefault());
            copied.setStatus(rate.getStatus() != null ? rate.getStatus() : Status.ACT);
            copied.setCreatedBy(createdBy);
            copied.setCreatedDate(now);
            facility.addInterestRate(copied);
        }
    }

    private void copyAfDocuments(AfFacility afFacility, Facility facility, String createdBy, LocalDateTime now) {
        for (AfFacilityDocument document : safe(afFacility.getAfFacilityDocuments())) {
            if (document.getStatus() != Status.ACT) {
                continue;
            }
            FacilityDocument copied = new FacilityDocument();
            copied.setCftSupportDocID(document.getCftSupportDocID());
            copied.setMandatory(document.getMandatory());
            copied.setDisplayOrder(document.getDisplayOrder());
            copied.setRemark(document.getRemark());
            copied.setStatus(Status.ACT);
            copied.setCreatedBy(createdBy);
            copied.setCreatedDate(now);
            facility.addDocument(copied);
        }
    }

    private void addApplicationFormHistory(ApplicationForm applicationForm, FacilityPaperGenerateRQ generateRQ,
                                           FacilityPaper facilityPaper, LocalDateTime now, String createdBy) {
        AfStatusHistory history = new AfStatusHistory();
        history.setApplicationFormStatus(ApplicationFormStatus.PAPER_CREATED);
        history.setAssignUser(generateRQ.getAssignUserDisplayName());
        history.setUpdateBy(generateRQ.getCurrentAssignUser());
        history.setUpdatedUserDisplayName(generateRQ.getAssignUserDisplayName());
        history.setUpdateDate(now);
        history.setAssignUserID(generateRQ.getCurrentAssignUserId());
        history.setAssignUserDisplayName(generateRQ.getAssignUserDisplayName());
        history.setAssignUserUpmID(generateRQ.getAssignUserUpmId());
        history.setAssignUserUpmGroupCode(generateRQ.getAssignUserUpmGroupCode());
        history.setAssignUserDivCode(generateRQ.getCurrentAssignUserDivCode());
        history.setAssignDepartmentCode(null);
        history.setActionMessage("Facility Paper Ref No : " + facilityPaper.getFpRefNumber() + " created");
        applicationForm.addAfStatusHistory(history);

        AfComment comment = new AfComment();
        comment.setCreatedUserDisplayName(generateRQ.getAssignUserDisplayName());
        comment.setUserComment(generateRQ.resolveComment());
        comment.setStatus(Status.ACT);
        comment.setCreatedBy(createdBy);
        comment.setCreatedDate(now);
        comment.setCreatedUserID(generateRQ.getCurrentAssignUserId());
        comment.setCreatedUser(generateRQ.getCurrentAssignUser());
        comment.setCreatedUserDivCode(generateRQ.getCurrentAssignUserDivCode());
        comment.setCreatedUserUpmCode(generateRQ.getAssignUserUpmGroupCode());
        comment.setAssignedUserID(generateRQ.getCurrentAssignUserId());
        comment.setAssignedUser(generateRQ.getCurrentAssignUser());
        comment.setAssignedUserDisplayName(generateRQ.getAssignUserDisplayName());
        comment.setAssignedUserDivCode(generateRQ.getCurrentAssignUserDivCode());
        comment.setIsPublic(YesNo.Y);
        comment.setIsUsersOnly(YesNo.N);
        comment.setIsDivisionOnly(YesNo.N);
        comment.setCurrentApplicationFormStatus(ApplicationFormStatus.PAPER_CREATED);
        comment.setActionMessage("Facility paper Ref No : " + facilityPaper.getFpRefNumber() + " created");
        applicationForm.addAfComment(comment);
    }

    private <T> Collection<T> safe(Collection<T> values) {
        return values == null ? Collections.emptyList() : values;
    }
}
