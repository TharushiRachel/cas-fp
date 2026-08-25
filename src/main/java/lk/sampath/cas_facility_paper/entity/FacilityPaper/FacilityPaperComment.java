package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.common.UserTrackableEntity;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "T_FP_COMMENT")
@Data
@EqualsAndHashCode(callSuper = false)
public class FacilityPaperComment extends UserTrackableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FP_COMMENT")
    @SequenceGenerator(name = "SEQ_T_FP_COMMENT", sequenceName = "SEQ_T_FP_COMMENT", allocationSize = 1)
    @Column(name = "FP_COMMENT_ID")
    private Integer fpCommentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    @ToString.Exclude
    private FacilityPaper facilityPaper;

    @Column(name = "FP_COMMENT")
    private String comment;

    @Column(name = "CREATED_USER_ID")
    private Long createdUserID;

    @Column(name = "CREATED_USER")
    private String createdUser;

    @Column(name = "CREATED_USER_DISPLAY_NAME")
    private String createdUserDisplayName;

    @Column(name = "CREATED_USER_DIV_CODE")
    private String createdUserDivCode;

    @Column(name = "CREATED_USER_UPM_CODE")
    private String createdUserUpmCode;

    @Column(name = "ASSIGNED_USER_ID")
    private Long assignedUserID;

    @Column(name = "ASSIGNED_USER")
    private String assignedUser;

    @Column(name = "ASSIGNED_USER_DISPLAY_NAME")
    private String assignedUserDisplayName;

    @Column(name = "ASSIGNED_USER_DIV_CODE")
    private String assignedUserDivCode;

    @Column(name = "ACTION_MESSAGE")
    private String actionMessage;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_PUBLIC")
    private YesNo isPublic;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_DIVISION_ONLY")
    private YesNo isDivisionOnly;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_USERS_ONLY")
    private YesNo isUsersOnly;

    @Enumerated(EnumType.STRING)
    @Column(name = "CURRENT_FACILITY_PAPER_STATUS")
    private FPStatus currentFacilityPaperStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
