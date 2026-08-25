package lk.sampath.cas_facility_paper.entity.facilitypaper.facility;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.common.UserTrackableEntity;
import lk.sampath.cas_facility_paper.entity.master.CreditFacilityTemplate;
import lk.sampath.cas_facility_paper.entity.master.CreditFacilityType;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "T_FACILITY")
@Data
@EqualsAndHashCode(callSuper = false)
public class Facility extends UserTrackableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FACILITY")
    @SequenceGenerator(name = "SEQ_T_FACILITY", sequenceName = "SEQ_T_FACILITY", allocationSize = 1)
    @Column(name = "FACILITY_ID")
    private Integer facilityID;

    @Column(name = "FACILITY_REF_CODE")
    private String facilityRefCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDIT_FACILITY_TEMPLATE_ID")
    @ToString.Exclude
    private CreditFacilityTemplate creditFacilityTemplate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    @ToString.Exclude
    private FacilityPaper facilityPaper;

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

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ANNUAL")
    private YesNo isAnnual;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ADDITIONAL")
    private YesNo isAdditional;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_TERMS_AMENDED")
    private YesNo isTermsAmended;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_RESTRUCTURE")
    private YesNo isReStructure;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_RESCHEDULE")
    private YesNo isReSchedule;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;

    @Column(name = "REMARK")
    private String remark;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @Column(name = "EXCHANGE_RATE")
    private BigDecimal exchangeRate;

    @Column(name = "LOAN_LIMIT_ID")
    private String loanLimitId;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "facility")
    @ToString.Exclude
    private Set<FacilityDocument> facilityDocuments = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "facility")
    @ToString.Exclude
    private Set<FacilityInterestRate> facilityInterestRates = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "facility")
    @ToString.Exclude
    private Set<FacilityVitalInfoData> facilityVitalInfoData = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "facility")
    @ToString.Exclude
    private Set<FacilityPurposeOfAdvance> facilityPurposeOfAdvances = new HashSet<>();

    public void addDocument(FacilityDocument document) {
        document.setFacility(this);
        this.facilityDocuments.add(document);
    }

    public void addInterestRate(FacilityInterestRate interestRate) {
        interestRate.setFacility(this);
        this.facilityInterestRates.add(interestRate);
    }

    public void addVitalInfo(FacilityVitalInfoData vitalInfoData) {
        vitalInfoData.setFacility(this);
        this.facilityVitalInfoData.add(vitalInfoData);
    }

    public void addPurposeOfAdvance(FacilityPurposeOfAdvance purposeOfAdvance) {
        purposeOfAdvance.setFacility(this);
        this.facilityPurposeOfAdvances.add(purposeOfAdvance);
    }
}
