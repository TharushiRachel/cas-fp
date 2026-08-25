package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Entity
@Table(name = "T_FACILITY_PAPER_STATUS_CASV3")
public class FacilityPaperStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_STATUS_CASV3")
    @SequenceGenerator(name = "SEQ_FP_STATUS_CASV3", sequenceName = "SEQ_FP_STATUS_CASV3", allocationSize = 1)
    @Column(name = "STATUS_ID")
    private Long statusId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Enumerated(EnumType.STRING)
    @Column(name = "CURRENT_FACILITY_PAPER_STATUS")
    private FPStatus currentFacilityPaperStatus;

    @Column(name = "CURRENT_AUTHORITY_LEVEL")
    private String currentAuthorityLevel;

    @Column(name = "FP_APPROVING_AUTHORITY_LEVEL")
    private String fpApprovingAuthorityLevel;

    @Column(name = "CURRENT_CYCLE")
    private Long currentCycle;

    @Column(name = "IN_PROGRESS_DATE")
    private LocalDateTime inProgressDate;

    @Column(name = "APPROVED_DATE")
    private LocalDateTime approvedDate;

    @Column(name = "CANCELED_DATE")
    private LocalDateTime canceledDate;

    @Column(name = "REJECTED_DATE")
    private LocalDateTime rejectedDate;
}
