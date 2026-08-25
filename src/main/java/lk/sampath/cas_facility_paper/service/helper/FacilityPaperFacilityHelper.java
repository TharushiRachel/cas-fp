package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.dto.facility.FacilityDTO;
import lk.sampath.cas_facility_paper.dto.facility.FacilityDocumentDTO;
import lk.sampath.cas_facility_paper.dto.facility.FacilityInterestRateDTO;
import lk.sampath.cas_facility_paper.dto.facility.FacilityPurposeOfAdvanceDTO;
import lk.sampath.cas_facility_paper.dto.facility.FacilityVitalInfoDataDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.Facility;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityDocument;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityInterestRate;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityPurposeOfAdvance;
import lk.sampath.cas_facility_paper.entity.facilitypaper.facility.FacilityVitalInfoData;
import lk.sampath.cas_facility_paper.entity.master.CftInterestRate;
import lk.sampath.cas_facility_paper.entity.master.CftVitalInfo;
import lk.sampath.cas_facility_paper.entity.master.CreditFacilityTemplate;
import lk.sampath.cas_facility_paper.enums.MasterDataApproveStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityRepository;
import lk.sampath.cas_facility_paper.repository.master.CreditFacilityTemplateRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Log4j2
public class FacilityPaperFacilityHelper {

    private final CreditFacilityTemplateRepository creditFacilityTemplateRepository;
    private final FacilityRepository facilityRepository;

    public FacilityPaperFacilityHelper(CreditFacilityTemplateRepository creditFacilityTemplateRepository,
                                       FacilityRepository facilityRepository) {
        this.creditFacilityTemplateRepository = creditFacilityTemplateRepository;
        this.facilityRepository = facilityRepository;
    }

    public void saveFacilities(FacilityPaper facilityPaper, List<FacilityDTO> facilityDTOs, String createdBy) {
        if (facilityDTOs == null || facilityDTOs.isEmpty()) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        for (FacilityDTO dto : facilityDTOs) {
            if (dto.getStatus() != Status.ACT) {
                continue;
            }
            log.info("START : Facility save : {}", dto);
            Facility facility = buildFacility(facilityPaper, dto, createdBy, now);
            facilityPaperFacilityLink(facilityPaper, facility);
            facilityRepository.save(facility);
        }
    }

    public Facility buildFacility(FacilityPaper facilityPaper, FacilityDTO dto, String createdBy, LocalDateTime now) {
        if (dto.getCreditFacilityTemplateID() == null) {
            throw new ApiRequestException("Facility template is mandatory to create a facility");
        }
        CreditFacilityTemplate template = creditFacilityTemplateRepository.findById(dto.getCreditFacilityTemplateID())
                .orElseThrow(() -> new ApiRequestException("Credit facility template not found"));

        validateFacilityAmount(dto, template);

        Facility facility = new Facility();
        facility.setCreatedBy(createdBy);
        facility.setCreatedDate(now);
        facility.setFacilityPaper(facilityPaper);
        facility.setCreditFacilityTemplate(template);
        facility.setCreditFacilityType(template.getCreditFacilityType());
        if (template.getCreditFacilityType() != null) {
            facility.setFacilityType(template.getCreditFacilityType().getFacilityTypeName());
        }
        facility.setFacilityRefCode(dto.getFacilityRefCode());
        facility.setFacilityCurrency(dto.getFacilityCurrency());
        facility.setDisbursementAccNumber(dto.getDisbursementAccNumber());
        facility.setFacilityAmount(dto.getFacilityAmount());
        facility.setExistingAmount(dto.getExistingAmount());
        facility.setOriginalAmount(dto.getOriginalAmount());
        facility.setIsCooperate(dto.getIsCooperate() != null ? dto.getIsCooperate() : YesNo.N);
        facility.setOutstandingAmount(dto.getOutstandingAmount());
        facility.setParentFacilityID(dto.getParentFacilityID());
        facility.setSectorID(dto.getSectorID());
        facility.setSubSectorID(dto.getSubSectorID());
        facility.setCashFlowGenerationSectorID(dto.getCashFlowGenerationSectorID());
        facility.setPurposeOfAdvance(dto.getPurposeOfAdvance());
        facility.setPurpose(dto.getPurpose());
        facility.setIsOneOff(dto.getIsOneOff());
        facility.setDirectFacility(dto.getDirectFacility());
        facility.setSeriesOfLoans(dto.getSeriesOfLoans());
        facility.setRevolving(dto.getRevolving());
        facility.setEnhancement(dto.getEnhancement());
        facility.setReduction(dto.getReduction());
        facility.setRepayment(dto.getRepayment());
        facility.setCondition(dto.getCondition());
        facility.setIsNew(dto.getIsNew());
        facility.setIsAnnual(dto.getIsAnnual());
        facility.setIsAdditional(dto.getIsAdditional());
        facility.setIsTermsAmended(dto.getIsTermsAmended());
        facility.setIsReStructure(dto.getIsReStructure());
        facility.setIsReSchedule(dto.getIsReSchedule());
        facility.setDisplayOrder(dto.getDisplayOrder());
        facility.setRemark(dto.getRemark());
        facility.setStatus(dto.getStatus() != null ? dto.getStatus() : Status.ACT);
        facility.setExchangeRate(dto.getExchangeRate());
        facility.setLoanLimitId(dto.getLoanLimitId());

        copyDocuments(dto, facility, createdBy, now);
        copyPurposeOfAdvance(dto, facility, createdBy, now);
        copyInterestRates(dto, facility, template, createdBy, now);
        copyVitalInfo(dto, facility, template, createdBy, now);
        return facility;
    }

    private void facilityPaperFacilityLink(FacilityPaper facilityPaper, Facility facility) {
        facility.setFacilityPaper(facilityPaper);
    }

    private void validateFacilityAmount(FacilityDTO dto, CreditFacilityTemplate template) {
        if (dto.getIsNew() != YesNo.Y || dto.getFacilityAmount() == null) {
            return;
        }
        if (template.getMaxFacilityAmount() != null && dto.getFacilityAmount().compareTo(template.getMaxFacilityAmount()) > 0) {
            throw new ApiRequestException("Requested facility amount is not allowed for this facility template");
        }
        if (template.getMinFacilityAmount() != null && dto.getFacilityAmount().compareTo(template.getMinFacilityAmount()) < 0) {
            throw new ApiRequestException("Requested facility amount is not allowed for this facility template");
        }
        if (dto.getParentFacilityID() != null) {
            Facility parent = facilityRepository.findById(dto.getParentFacilityID()).orElse(null);
            if (parent != null && parent.getFacilityAmount() != null
                    && sameCurrency(dto.getFacilityCurrency(), parent.getFacilityCurrency())
                    && dto.getFacilityAmount().compareTo(parent.getFacilityAmount()) > 0) {
                throw new ApiRequestException("Parent facility remaining amount is less than requested amount");
            }
        }
    }

    private boolean sameCurrency(String child, String parent) {
        return child == null || parent == null || child.equalsIgnoreCase(parent);
    }

    private void copyDocuments(FacilityDTO dto, Facility facility, String createdBy, LocalDateTime now) {
        if (dto.getFacilityDocumentList() == null) {
            return;
        }
        for (FacilityDocumentDTO documentDTO : dto.getFacilityDocumentList()) {
            FacilityDocument document = new FacilityDocument();
            document.setCreatedBy(createdBy);
            document.setCreatedDate(now);
            document.setCftSupportDocID(documentDTO.getCftSupportDocId());
            document.setDisplayOrder(documentDTO.getDisplayOrder());
            document.setMandatory(documentDTO.getMandatory());
            document.setRemark(documentDTO.getRemark());
            document.setStatus(documentDTO.getStatus() != null ? documentDTO.getStatus() : Status.ACT);
            facility.addDocument(document);
        }
    }

    private void copyPurposeOfAdvance(FacilityDTO dto, Facility facility, String createdBy, LocalDateTime now) {
        if (dto.getFacilityPurposeOfAdvanceList() == null) {
            return;
        }
        facility.getFacilityPurposeOfAdvances().clear();
        for (FacilityPurposeOfAdvanceDTO purposeDTO : dto.getFacilityPurposeOfAdvanceList()) {
            FacilityPurposeOfAdvance purpose = new FacilityPurposeOfAdvance();
            purpose.setCreatedBy(createdBy);
            purpose.setCreatedDate(now);
            purpose.setPurposeOfAdvance(purposeDTO.getPurposeOfAdvance());
            purpose.setStatus(purposeDTO.getStatus() != null ? purposeDTO.getStatus() : Status.ACT);
            facility.addPurposeOfAdvance(purpose);
        }
    }

    private void copyInterestRates(FacilityDTO dto, Facility facility, CreditFacilityTemplate template,
                                   String createdBy, LocalDateTime now) {
        if (dto.getFacilityInterestRateList() != null) {
            for (FacilityInterestRateDTO rateDTO : dto.getFacilityInterestRateList()) {
                FacilityInterestRate rate = new FacilityInterestRate();
                rate.setCreatedBy(createdBy);
                rate.setCreatedDate(now);
                rate.setCftInterestRateID(rateDTO.getCftInterestRateId());
                rate.setInterestRatingSubCategory(rateDTO.getInterestRatingSubCategory());
                rate.setValue(rateDTO.getValue());
                rate.setRateName(rateDTO.getRateName());
                rate.setIsEditable(rateDTO.getIsEditable());
                rate.setRateCode(rateDTO.getRateCode());
                rate.setUserComment(rateDTO.getUserComment());
                rate.setIsDefault(rateDTO.getIsDefault());
                rate.setStatus(rateDTO.getStatus() != null ? rateDTO.getStatus() : Status.ACT);
                facility.addInterestRate(rate);
            }
        }
        if (template.getCftInterestRates() == null) {
            return;
        }
        for (CftInterestRate templateRate : template.getCftInterestRates()) {
            boolean alreadyAdded = facility.getFacilityInterestRates().stream()
                    .anyMatch(rate -> templateRate.getCftInterestRateID().equals(rate.getCftInterestRateID()));
            if (alreadyAdded || templateRate.getApproveStatus() != MasterDataApproveStatus.APPROVED) {
                continue;
            }
            FacilityInterestRate rate = new FacilityInterestRate();
            rate.setCreatedBy(createdBy);
            rate.setCreatedDate(now);
            rate.setCftInterestRateID(templateRate.getCftInterestRateID());
            rate.setRateName(templateRate.getRateName());
            rate.setIsEditable(templateRate.getIsEditable());
            rate.setInterestRatingSubCategory(templateRate.getInterestRatingSubCategory());
            rate.setRateCode(templateRate.getRateCode());
            rate.setValue(templateRate.getValue());
            rate.setIsDefault(templateRate.getIsDefault());
            rate.setStatus(templateRate.getStatus());
            facility.addInterestRate(rate);
        }
    }

    private void copyVitalInfo(FacilityDTO dto, Facility facility, CreditFacilityTemplate template,
                               String createdBy, LocalDateTime now) {
        if (dto.getFacilityVitalInfoDataDTOList() != null) {
            for (FacilityVitalInfoDataDTO vitalDTO : dto.getFacilityVitalInfoDataDTOList()) {
                FacilityVitalInfoData vitalInfo = new FacilityVitalInfoData();
                vitalInfo.setCreatedBy(createdBy);
                vitalInfo.setCreatedDate(now);
                vitalInfo.setCftVitalInfoID(vitalDTO.getCftVitalInfoId());
                vitalInfo.setMandatory(vitalDTO.getMandatory());
                vitalInfo.setDisplayOrder(vitalDTO.getDisplayOrder());
                vitalInfo.setVitalInfoName(vitalDTO.getVitalInfoName());
                vitalInfo.setVitalInfoData(vitalDTO.getVitalInfoData());
                vitalInfo.setStatus(vitalDTO.getStatus() != null ? vitalDTO.getStatus() : Status.ACT);
                facility.addVitalInfo(vitalInfo);
            }
        }
        if (template.getCftVitalInfos() == null) {
            return;
        }
        for (CftVitalInfo cftVitalInfo : template.getCftVitalInfos()) {
            boolean alreadyAdded = facility.getFacilityVitalInfoData().stream()
                    .anyMatch(info -> cftVitalInfo.getCftVitalInfoID().equals(info.getCftVitalInfoID()));
            if (alreadyAdded || cftVitalInfo.getStatus() != Status.ACT) {
                continue;
            }
            FacilityVitalInfoData vitalInfo = new FacilityVitalInfoData();
            vitalInfo.setCreatedBy(createdBy);
            vitalInfo.setCreatedDate(now);
            vitalInfo.setCftVitalInfoID(cftVitalInfo.getCftVitalInfoID());
            vitalInfo.setVitalInfoName(cftVitalInfo.getVitalInfoName());
            vitalInfo.setDisplayOrder(cftVitalInfo.getDisplayOrder());
            vitalInfo.setMandatory(cftVitalInfo.getMandatory());
            vitalInfo.setStatus(cftVitalInfo.getStatus());
            facility.addVitalInfo(vitalInfo);
        }
    }
}
