package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.ApplicationFormStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "T_AF_COMMENT")
@Data
public class AfComment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_AF_COMMENT")
    @SequenceGenerator(name = "SEQ_T_AF_COMMENT", sequenceName = "SEQ_T_AF_COMMENT", allocationSize = 1)
    @Column(name = "AF_COMMENT_ID")
    private Integer commentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APPLICATION_FORM_ID")
    @ToString.Exclude
    private ApplicationForm applicationForm;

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

    @Column(name = "USER_COMMENT")
    private String userComment;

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
    @Column(name = "CURRENT_APP_FORM_STATUS")
    private ApplicationFormStatus currentApplicationFormStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "CREATED_DATE")
    private LocalDateTime createdDate;
}
