package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.PaperReviewStatus;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_REVIEW_CASV3")
@ToString
public class FacilityPaperReview {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_REVIEW_CASV3")
    @SequenceGenerator(name = "SEQ_FP_REVIEW_CASV3", sequenceName = "SEQ_FP_REVIEW_CASV3", allocationSize = 1)
    @Column(name = "REVIEW_ID")
    private Long reviewId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Column(name = "REVIEW_USER_ID")
    private Long reviewUserId;

    @Column(name = "REVIEW_USER_NAME")
    private String reviewUserName;

    @Column(name = "REVIEW_USER_DISPLAY_NAME")
    private String reviewUserDisplayName;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAPER_REVIEW_STATUS")
    private PaperReviewStatus paperReviewStatus;
}