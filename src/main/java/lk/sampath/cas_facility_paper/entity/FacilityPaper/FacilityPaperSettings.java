package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_SETTINGS_CASV3")
public class FacilityPaperSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_SETTINGS_CASV3")
    @SequenceGenerator(name = "SEQ_FP_SETTINGS_CASV3", sequenceName = "SEQ_FP_SETTINGS_CASV3", allocationSize = 1)
    @Column(name = "SETTING_ID")
    private Long settingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_COOPERATE")
    private YesNo isCooperate;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_COMMITTEE")
    private YesNo isCommittee;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_FINANCIAL_YEAR")
    private YesNo isFinancialYear;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_BCC_CREATED")
    private YesNo isBccCreated;

    @Column(name = "BCC_CREATED_USER_DISPLAY_NAME")
    private String bccCreatedUserDisplayName;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ESG_PAPER")
    private YesNo isEsgPaper;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ESG_APPROVED")
    private YesNo isEsgApproved;

    @Column(name = "APPROVED_ESG_SCORE")
    private String approvedEsgScore;
}
