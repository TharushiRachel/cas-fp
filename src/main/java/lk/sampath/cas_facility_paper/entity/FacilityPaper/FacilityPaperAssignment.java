package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_ASSIGNMENT_CASV3")
public class FacilityPaperAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_ASSIGNMENT_CASV3")
    @SequenceGenerator(name = "SEQ_FP_ASSIGNMENT_CASV3", sequenceName = "SEQ_FP_ASSIGNMENT_CASV3", allocationSize = 1)
    @Column(name = "ASSIGNMENT_ID")
    private Long assignmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Column(name = "CURRENT_ASSIGN_USER")
    private String currentAssignUser;

    @Column(name = "CURRENT_ASSIGN_USER_ID")
    private Long currentAssignUserID;

    @Column(name = "CURRENT_ASSIGN_AD_USER_ID")
    private String currentAssignAdUserId;

    @Column(name = "ASSIGN_USER_DISPLAY_NAME")
    private String assignUserDisplayName;

    @Column(name = "ASSIGN_USER_UPM_ID")
    private Long assignUserUpmId;

    @Column(name = "ASSIGN_USER_UPM_GROUP_CODE")
    private String assignUserUpmGroupCode;

    @Column(name = "ASSIGN_DEPARTMENT_CODE")
    private String assignDepartmentCode;

    @Column(name = "CURRENT_ASSIGN_USER_DIV_CODE")
    private String currentAssignUserDivCode;

    @Column(name = "CREATED_USER_BRANCH_CODE")
    private String createdUserBranchCode;

    @Column(name = "CREATED_USER_DISPLAY_NAME")
    private String createdUserDisplayName;
}