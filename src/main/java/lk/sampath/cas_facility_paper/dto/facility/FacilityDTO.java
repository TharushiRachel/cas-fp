package lk.sampath.cas_facility_paper.dto.facility;

import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
public class FacilityDTO {

    private Integer facilityID;
    private String facilityRefCode;
    private Integer creditFacilityTemplateID;
    private Integer facilityPaperID;
    private Integer parentFacilityID;
    private String facilityCurrency;
    private String disbursementAccNumber;
    private BigDecimal facilityAmount;
    private BigDecimal existingAmount;
    private BigDecimal originalAmount;
    private BigDecimal outstandingAmount;
    private YesNo isCooperate;
    private Integer sectorID;
    private Integer subSectorID;
    private Integer cashFlowGenerationSectorID;
    private String purposeOfAdvance;
    private String purpose;
    private String facilityType;
    private YesNo isOneOff;
    private YesNo directFacility;
    private YesNo seriesOfLoans;
    private YesNo revolving;
    private YesNo reduction;
    private YesNo enhancement;
    private String repayment;
    private String condition;
    private YesNo isNew;
    private YesNo isAnnual;
    private YesNo isAdditional;
    private YesNo isTermsAmended;
    private YesNo isReStructure;
    private YesNo isReSchedule;
    private Integer displayOrder;
    private String remark;
    private Status status;
    private BigDecimal exchangeRate;
    private String loanLimitId;

    private List<FacilityDocumentDTO> facilityDocumentList = new ArrayList<>();
    private List<FacilityInterestRateDTO> facilityInterestRateList = new ArrayList<>();
    private List<FacilityVitalInfoDataDTO> facilityVitalInfoDataDTOList = new ArrayList<>();
    private List<FacilityPurposeOfAdvanceDTO> facilityPurposeOfAdvanceList = new ArrayList<>();
}
