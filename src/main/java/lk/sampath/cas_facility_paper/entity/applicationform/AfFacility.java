package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.master.CreditFacilityTemplate;
import lk.sampath.cas_facility_paper.entity.master.CreditFacilityType;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "T_AF_FACILITY")
@Data
public class AfFacility {

    @Id
    @Column(name = "FACILITY_ID")
    private Integer facilityID;

    @Column(name = "FACILITY_REF_CODE")
    private String facilityRefCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDIT_FACILITY_TEMPLATE_ID")
    @ToString.Exclude
    private CreditFacilityTemplate creditFacilityTemplate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APPLICATION_FORM_ID")
    @ToString.Exclude
    private ApplicationForm applicationForm;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDIT_FACILITY_TYPE_ID")
    @ToString.Exclude
    private CreditFacilityType creditFacilityType;

    @Column(name = "FACILITY_CURRENCY")
    private String facilityCurrency;

    @Column(name = "DISBURSEMENT_ACC_NUM")
    private String disbursementAccNumber;

    @Column(name = "PARENT_REC_ID")
    private Integer parentFacilityID;

    @Column(name = "FACILITY_AMOUNT")
    private BigDecimal facilityAmount;

    @Column(name = "EXISTING_AMOUNT")
    private BigDecimal existingAmount;

    @Column(name = "ORIGINAL_AMOUNT")
    private BigDecimal originalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_COOPERATE")
    private YesNo isCooperate;

    @Column(name = "OUTSTANDING_AMOUNT")
    private BigDecimal outstandingAmount;

    @Column(name = "SECTOR_ID")
    private Integer sectorID;

    @Column(name = "SUB_SECTOR_ID")
    private Integer subSectorID;

    @Column(name = "CASH_FLOW_GENERATION_SECTOR_ID")
    private Integer cashFlowGenerationSectorID;

    @Column(name = "PURPOSE_OF_ADVANCE")
    private String purposeOfAdvance;

    @Column(name = "PURPOSE")
    private String purpose;

    @Column(name = "FACILITY_TYPE")
    private String facilityType;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ONE_OFF")
    private YesNo isOneOff;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_DIRECT_FACILITY")
    private YesNo directFacility;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_SERIES_OF_LOANS")
    private YesNo seriesOfLoans;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_REVOLVING")
    private YesNo revolving;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_REDUCTION")
    private YesNo reduction;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ENHANCEMENT")
    private YesNo enhancement;

    @Column(name = "REPAYMENT")
    private String repayment;

    @Column(name = "CONDITION")
    private String condition;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_NEW")
    private YesNo isNew;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;

    @Column(name = "REMARK")
    private String remark;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afFacility")
    @ToString.Exclude
    private Set<AfFacilityVitalInfoData> afFacilityVitalInfoData = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afFacility")
    @ToString.Exclude
    private Set<AfFacilityInterestRate> afFacilityInterestRates = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afFacility")
    @ToString.Exclude
    private Set<AfFacilityDocument> afFacilityDocuments = new HashSet<>();
}
