package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.ApplicationFormStatus;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "T_AF_STATUS_HISTORY")
@Data
public class AfStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_AF_STATUS_HISTORY")
    @SequenceGenerator(name = "SEQ_T_AF_STATUS_HISTORY", sequenceName = "SEQ_T_AF_STATUS_HISTORY", allocationSize = 1)
    @Column(name = "AF_STATUS_HISTORY_ID")
    private Integer statusHistoryID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APPLICATION_FORM_ID")
    @ToString.Exclude
    private ApplicationForm applicationForm;

    @Enumerated(EnumType.STRING)
    @Column(name = "APPLICATION_FROM_STATUS")
    private ApplicationFormStatus applicationFormStatus;

    @Column(name = "ASSIGN_USER")
    private String assignUser;

    @Column(name = "UPDATE_BY")
    private String updateBy;

    @Column(name = "UPDATED_USER_DISPLAY_NAME")
    private String updatedUserDisplayName;

    @Column(name = "UPDATED_DATE")
    private LocalDateTime updateDate;

    @Column(name = "ACTION_MESSAGE")
    private String actionMessage;

    @Column(name = "ASSIGN_USER_ID")
    private Long assignUserID;

    @Column(name = "ASSIGN_USER_DISPLAY_NAME")
    private String assignUserDisplayName;

    @Column(name = "ASSIGN_USER_UPM_ID")
    private Long assignUserUpmID;

    @Column(name = "ASSIGN_USER_UPM_GROUP_CODE")
    private String assignUserUpmGroupCode;

    @Column(name = "ASSIGN_USER_DIV_CODE")
    private String assignUserDivCode;

    @Column(name = "ASSIGN_DEPARTMENT_CODE")
    private String assignDepartmentCode;
}
