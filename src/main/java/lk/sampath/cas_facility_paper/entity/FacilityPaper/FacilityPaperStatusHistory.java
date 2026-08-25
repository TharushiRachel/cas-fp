package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "T_FP_STATUS_HISTORY")
@Data
public class FacilityPaperStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FP_STATUS_HISTORY")
    @SequenceGenerator(name = "SEQ_T_FP_STATUS_HISTORY", sequenceName = "SEQ_T_FP_STATUS_HISTORY", allocationSize = 1)
    @Column(name = "FP_STATUS_HISTORY_ID")
    private Integer fpStatusHistoryID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    @ToString.Exclude
    private FacilityPaper facilityPaper;

    @Enumerated(EnumType.STRING)
    @Column(name = "FACILITY_PAPER_STATUS")
    private FPStatus facilityPaperStatus;

    @Column(name = "AUTHORITY_LEVEL")
    private String authorityLevel;

    @Column(name = "ASSIGN_USER")
    private String assignUser;

    @Column(name = "WORK_FLOW_ORDER")
    private String workflowOrder;

    @Column(name = "UPDATE_BY")
    private String updateBy;

    @Column(name = "UPDATED_USER")
    private String updatedUser;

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

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_PUBLIC")
    private YesNo isPublic;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_DIVISION_ONLY")
    private YesNo isDivisionOnly;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_USERS_ONLY")
    private YesNo isUsersOnly;
}
