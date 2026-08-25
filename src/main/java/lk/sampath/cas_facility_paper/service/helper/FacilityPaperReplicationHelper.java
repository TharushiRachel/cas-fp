package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperAssignmentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperExposureDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperGroupExposureDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperMarginDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperReplicationRQ;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperRoaDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperSettingsDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperStatusDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.Facility;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityDocument;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityInterestRate;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityPurposeOfAdvance;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityVitalInfoData;
import lk.sampath.cas_facility_paper.entity.master.WorkFlowTemplate;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.WebAuditSubCategory;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityRepository;
import lk.sampath.cas_facility_paper.service.IntegrationService;
import lk.sampath.cas_facility_paper.service.audit.WebAuditService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;

@Component
@Log4j2
public class FacilityPaperReplicationHelper {

    private final FacilityPaperRepository facilityPaperRepository;
    private final FacilityPaperDraftHelper facilityPaperDraftHelper;
    private final TemplateValidationHelper templateValidationHelper;
    private final IntegrationService integrationService;
    private final FacilityRepository facilityRepository;
    private final FacilityPaperHistoryHelper facilityPaperHistoryHelper;
    private final WebAuditService webAuditService;

    public FacilityPaperReplicationHelper(
            FacilityPaperRepository facilityPaperRepository,
            FacilityPaperDraftHelper facilityPaperDraftHelper,
            TemplateValidationHelper templateValidationHelper,
            IntegrationService integrationService,
            FacilityRepository facilityRepository,
            FacilityPaperHistoryHelper facilityPaperHistoryHelper,
            WebAuditService webAuditService) {
        this.facilityPaperRepository = facilityPaperRepository;
        this.facilityPaperDraftHelper = facilityPaperDraftHelper;
        this.templateValidationHelper = templateValidationHelper;
        this.integrationService = integrationService;
        this.facilityRepository = facilityRepository;
        this.facilityPaperHistoryHelper = facilityPaperHistoryHelper;
        this.webAuditService = webAuditService;
    }

    public FacilityPaperDTO replicate(FacilityPaperReplicationRQ replicationRQ) {
        if (replicationRQ == null || replicationRQ.getOriginalFacilityPaperId() == null) {
            throw new ApiRequestException("Original facility paper ID is required");
        }

        FacilityPaper original = facilityPaperRepository.findById(replicationRQ.getOriginalFacilityPaperId())
                .orElseThrow(() -> new ApiRequestException(
                        "Facility paper not found with id: " + replicationRQ.getOriginalFacilityPaperId()));

        Integer workflowTemplateId = resolveWorkflowTemplateId(replicationRQ, original);
        LocalDateTime now = LocalDateTime.now();
        String createdBy = replicationRQ.resolveCreatedBy();

        FacilityPaper replicated = new FacilityPaper();
        replicated.setFpRefNumber(integrationService.getFpRefNumber());
        replicated.setFacilityPaperNumber(original.getFacilityPaperNumber());
        replicated.setUpcTemplateID(original.getUpcTemplateID());
        replicated.setWorkFlowTemplateID(workflowTemplateId);
        replicated.setBranchCode(replicationRQ.getBranchCode() != null ? replicationRQ.getBranchCode() : original.getBranchCode());
        replicated.setBankAccountID(original.getBankAccountID());

        FacilityPaper saved = facilityPaperRepository.saveAndFlush(replicated);
        FacilityPaperDTO childDto = buildReplicatedChildren(original, replicationRQ, now);
        facilityPaperDraftHelper.saveChildren(saved, childDto);

        copyFacilities(original, saved, createdBy, now);

        facilityPaperHistoryHelper.saveDraftHistory(saved, childDto.getAssignment(),
                "Copy by " + (replicationRQ.getAssignUserDisplayName() != null
                        ? replicationRQ.getAssignUserDisplayName() : createdBy));

        FacilityPaperDTO response = new FacilityPaperDTO(saved);
        webAuditService.saveFacilityPaperAudit(response, original.getFacilityPaperID(), createdBy,
                replicationRQ.getCurrentAssignUserId(), WebAuditSubCategory.REPLICATE_FACILITY_PAPER);
        log.info("Facility paper {} replicated from {}", saved.getFacilityPaperID(), original.getFacilityPaperID());
        return response;
    }

    private Integer resolveWorkflowTemplateId(FacilityPaperReplicationRQ replicationRQ, FacilityPaper original) {
        if (replicationRQ.getWorkflowTemplateId() != null) {
            WorkFlowTemplate template = templateValidationHelper.validateWorkflowTemplate(replicationRQ.getWorkflowTemplateId());
            return template.getWorkFlowTemplateID();
        }
        return original.getWorkFlowTemplateID();
    }

    private FacilityPaperDTO buildReplicatedChildren(FacilityPaper original, FacilityPaperReplicationRQ replicationRQ,
                                                     LocalDateTime now) {
        FacilityPaperDTO dto = new FacilityPaperDTO();

        FacilityPaperAssignmentDTO assignment = new FacilityPaperAssignmentDTO();
        assignment.setCurrentAssignUser(replicationRQ.getCurrentAssignUser());
        assignment.setCurrentAssignUserId(replicationRQ.getCurrentAssignUserId());
        assignment.setCurrentAssignAdUserId(replicationRQ.getCurrentAssignUser());
        assignment.setAssignUserDisplayName(replicationRQ.getAssignUserDisplayName());
        assignment.setAssignUserUpmId(replicationRQ.getAssignUserUpmId());
        assignment.setAssignUserUpmGroupCode(replicationRQ.getAssignUserUpmGroupCode());
        assignment.setCurrentAssignUserDivCode(replicationRQ.getCurrentAssignUserDivCode());
        assignment.setCreatedUserDisplayName(replicationRQ.getCreatedUserDisplayName());
        assignment.setCreatedUserBranchCode(replicationRQ.getCurrentAssignUserDivCode());
        assignment.setAssignDepartmentCode(null);
        dto.setAssignment(assignment);

        FacilityPaperStatusDTO status = original.getStatus() == null
                ? new FacilityPaperStatusDTO()
                : new FacilityPaperStatusDTO(original.getStatus(), original.getFacilityPaperID());
        status.setStatusId(null);
        status.setFacilityPaperId(null);
        status.setCurrentFacilityPaperStatus(FPStatus.DRAFT);
        status.setCurrentCycle(0L);
        if (replicationRQ.getCurrentAuthorityLevel() != null) {
            status.setCurrentAuthorityLevel(replicationRQ.getCurrentAuthorityLevel());
        }
        dto.setStatus(status);

        FacilityPaperSettingsDTO settings = original.getSettings() == null
                ? new FacilityPaperSettingsDTO()
                : new FacilityPaperSettingsDTO(original.getSettings(), original.getFacilityPaperID());
        settings.setSettingId(null);
        settings.setFacilityPaperId(null);
        settings.setIsCooperate(YesNo.N);
        settings.setIsBccCreated(YesNo.N);
        settings.setIsEsgPaper(YesNo.N);
        settings.setIsEsgApproved(YesNo.N);
        settings.setApprovedEsgScore(null);
        dto.setSettings(settings);

        FacilityPaperExposureDTO exposure = original.getExposure() == null
                ? new FacilityPaperExposureDTO()
                : new FacilityPaperExposureDTO(original.getExposure(), original.getFacilityPaperID());
        exposure.setExposureId(null);
        exposure.setFacilityPaperId(null);
        exposure.setOutstandingDate(now);
        dto.setExposure(exposure);

        if (original.getGroupExposure() != null) {
            FacilityPaperGroupExposureDTO groupExposure =
                    new FacilityPaperGroupExposureDTO(original.getGroupExposure(), original.getFacilityPaperID());
            groupExposure.setGroupExposureId(null);
            groupExposure.setFacilityPaperId(null);
            dto.setGroupExposure(groupExposure);
        }
        if (original.getMargin() != null) {
            FacilityPaperMarginDTO margin = new FacilityPaperMarginDTO(original.getMargin(), original.getFacilityPaperID());
            margin.setMarginId(null);
            margin.setFacilityPaperId(null);
            dto.setMargin(margin);
        }
        if (original.getRoa() != null) {
            FacilityPaperRoaDTO roa = new FacilityPaperRoaDTO(original.getRoa(), original.getFacilityPaperID());
            roa.setRoaId(null);
            roa.setFacilityPaperId(null);
            dto.setRoa(roa);
        }
        return dto;
    }

    private void copyFacilities(FacilityPaper original, FacilityPaper replicated, String createdBy, LocalDateTime now) {
        for (Facility originalFacility : facilityRepository.findByFacilityPaper_FacilityPaperID(original.getFacilityPaperID())) {
            Facility copied = new Facility();
            copied.setFacilityPaper(replicated);
            copied.setCreatedBy(createdBy);
            copied.setCreatedDate(now);
            copied.setCreditFacilityType(originalFacility.getCreditFacilityType());
            copied.setCreditFacilityTemplate(originalFacility.getCreditFacilityTemplate());
            copied.setCondition(originalFacility.getCondition());
            copied.setDisbursementAccNumber(originalFacility.getDisbursementAccNumber());
            copied.setDisplayOrder(originalFacility.getDisplayOrder());
            copied.setFacilityAmount(originalFacility.getFacilityAmount());
            copied.setExistingAmount(originalFacility.getExistingAmount());
            copied.setOriginalAmount(originalFacility.getOriginalAmount());
            copied.setFacilityCurrency(originalFacility.getFacilityCurrency());
            copied.setIsCooperate(YesNo.N);
            copied.setIsOneOff(originalFacility.getIsOneOff());
            copied.setSeriesOfLoans(originalFacility.getSeriesOfLoans());
            copied.setRevolving(originalFacility.getRevolving());
            copied.setDirectFacility(originalFacility.getDirectFacility());
            copied.setIsNew(originalFacility.getIsNew());
            copied.setReduction(originalFacility.getReduction());
            copied.setEnhancement(originalFacility.getEnhancement());
            copied.setIsAnnual(originalFacility.getIsAnnual());
            copied.setIsTermsAmended(originalFacility.getIsTermsAmended());
            copied.setIsAdditional(originalFacility.getIsAdditional());
            copied.setIsReStructure(originalFacility.getIsReStructure());
            copied.setIsReSchedule(originalFacility.getIsReSchedule());
            copied.setSectorID(originalFacility.getSectorID());
            copied.setSubSectorID(originalFacility.getSubSectorID());
            copied.setCashFlowGenerationSectorID(originalFacility.getCashFlowGenerationSectorID());
            copied.setStatus(originalFacility.getStatus());
            copied.setOutstandingAmount(originalFacility.getOutstandingAmount());
            copied.setRepayment(originalFacility.getRepayment());
            copied.setPurpose(originalFacility.getPurpose());
            copied.setPurposeOfAdvance(originalFacility.getPurposeOfAdvance());
            copied.setFacilityRefCode(originalFacility.getFacilityRefCode());
            copied.setFacilityType(originalFacility.getFacilityType());
            copied.setRemark(originalFacility.getRemark());
            copied.setParentFacilityID(originalFacility.getParentFacilityID());
            copied.setExchangeRate(originalFacility.getExchangeRate());
            copied.setLoanLimitId(originalFacility.getLoanLimitId());

            for (FacilityVitalInfoData vitalInfo : safe(originalFacility.getFacilityVitalInfoData())) {
                FacilityVitalInfoData copiedVital = new FacilityVitalInfoData();
                copiedVital.setCftVitalInfoID(vitalInfo.getCftVitalInfoID());
                copiedVital.setVitalInfoName(vitalInfo.getVitalInfoName());
                copiedVital.setVitalInfoData(vitalInfo.getVitalInfoData());
                copiedVital.setMandatory(vitalInfo.getMandatory());
                copiedVital.setDisplayOrder(vitalInfo.getDisplayOrder());
                copiedVital.setStatus(vitalInfo.getStatus());
                copiedVital.setCreatedBy(createdBy);
                copiedVital.setCreatedDate(now);
                copied.addVitalInfo(copiedVital);
            }
            for (FacilityInterestRate rate : safe(originalFacility.getFacilityInterestRates())) {
                FacilityInterestRate copiedRate = new FacilityInterestRate();
                copiedRate.setCftInterestRateID(rate.getCftInterestRateID());
                copiedRate.setRateName(rate.getRateName());
                copiedRate.setInterestRatingSubCategory(rate.getInterestRatingSubCategory());
                copiedRate.setIsEditable(rate.getIsEditable());
                copiedRate.setRateCode(rate.getRateCode());
                copiedRate.setUserComment(rate.getUserComment());
                copiedRate.setValue(rate.getValue());
                copiedRate.setIsDefault(rate.getIsDefault());
                copiedRate.setStatus(rate.getStatus());
                copiedRate.setCreatedBy(createdBy);
                copiedRate.setCreatedDate(now);
                copied.addInterestRate(copiedRate);
            }
            for (FacilityPurposeOfAdvance purpose : safe(originalFacility.getFacilityPurposeOfAdvances())) {
                FacilityPurposeOfAdvance copiedPurpose = new FacilityPurposeOfAdvance();
                copiedPurpose.setPurposeOfAdvance(purpose.getPurposeOfAdvance());
                copiedPurpose.setReferenceCode(purpose.getReferenceCode());
                copiedPurpose.setReferenceDescription(purpose.getReferenceDescription());
                copiedPurpose.setStatus(purpose.getStatus());
                copiedPurpose.setCreatedBy(createdBy);
                copiedPurpose.setCreatedDate(now);
                copied.addPurposeOfAdvance(copiedPurpose);
            }
            for (FacilityDocument document : safe(originalFacility.getFacilityDocuments())) {
                FacilityDocument copiedDocument = new FacilityDocument();
                copiedDocument.setRemark(document.getRemark());
                copiedDocument.setCftSupportDocID(document.getCftSupportDocID());
                copiedDocument.setDisplayOrder(document.getDisplayOrder());
                copiedDocument.setMandatory(document.getMandatory());
                copiedDocument.setStatus(document.getStatus());
                copiedDocument.setCreatedBy(createdBy);
                copiedDocument.setCreatedDate(now);
                copied.addDocument(copiedDocument);
            }
            facilityRepository.save(copied);
        }
    }

    private <T> Collection<T> safe(Collection<T> values) {
        return values == null ? Collections.emptyList() : values;
    }
}
