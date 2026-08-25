package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.BasicInformationType;
import lk.sampath.cas_facility_paper.enums.LeadType;
import lombok.Data;

@Entity
@Table(name = "T_FACILITY_PAPER")
@Data
public class FacilityPaper {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FACILITY_PAPER")
    @SequenceGenerator(name = "SEQ_T_FACILITY_PAPER", sequenceName = "SEQ_T_FACILITY_PAPER", allocationSize = 1)
    @Column(name = "FACILITY_PAPER_ID")
    private Integer facilityPaperID;

    @Column(name = "FP_REF_NUMBER")
    private String fpRefNumber;

    @Column(name = "FACILITY_PAPER_NUMBER")
    private String facilityPaperNumber;

    @Column(name = "UPC_TEMPLATE_ID")
    private Integer upcTemplateID;

    @Column(name = "WORKFLOW_TEMPLATE_ID")
    private Integer workFlowTemplateID;

    @Column(name = "LEAD_ID")
    private Integer leadID;

    @Enumerated(EnumType.STRING)
    @Column(name = "LEAD_TYPE")
    private LeadType leadType;

    @Column(name = "LEAD_REF_NUMBER")
    private String leadRefNumber;

    @Column(name = "APPLICATION_FORM_ID")
    private Integer applicationFormID;

    @Enumerated(EnumType.STRING)
    @Column(name = "APPLICATION_FORM_TYPE")
    private BasicInformationType applicationFormType;

    @Column(name = "APP_FORM_REF_NUMBER")
    private String applicationFormRefNumber;

    @Column(name = "BRANCH_CODE")
    private String branchCode;

    @Version
    @Column(name = "VERSION", nullable = false)
    protected Long version = null;

    @Column(name = "DAS_CASE_ID")
    private String dasCaseID;

    @Column(name = "BANK_ACCOUNT_ID")
    private String bankAccountID;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperAssignment assignment;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperExposure exposure;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperGroupExposure groupExposure;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperMargin margin;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperRoa roa;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperSettings settings;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperReview review;

    @OneToOne(mappedBy = "facilityPaper")
    private FacilityPaperStatus status;
}
