package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperAssignment;
import lombok.Data;

@Data
public class FacilityPaperAssignmentDTO {

    private Long assignmentId;
    private Integer facilityPaperId;
    private String currentAssignUser;
    private Long currentAssignUserId;
    private String currentAssignAdUserId;
    private String assignUserDisplayName;
    private Long assignUserUpmId;
    private String assignUserUpmGroupCode;
    private String assignDepartmentCode;
    private String currentAssignUserDivCode;
    private String createdUserBranchCode;
    private String createdUserDisplayName;

    public FacilityPaperAssignmentDTO() {
    }

    @JsonIgnore
    public FacilityPaperAssignmentDTO(FacilityPaperAssignment entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.assignmentId = entity.getAssignmentId();
        this.facilityPaperId = facilityPaperId;
        this.currentAssignUser = entity.getCurrentAssignUser();
        this.currentAssignUserId = entity.getCurrentAssignUserID();
        this.currentAssignAdUserId = entity.getCurrentAssignAdUserId();
        this.assignUserDisplayName = entity.getAssignUserDisplayName();
        this.assignUserUpmId = entity.getAssignUserUpmId();
        this.assignUserUpmGroupCode = entity.getAssignUserUpmGroupCode();
        this.assignDepartmentCode = entity.getAssignDepartmentCode();
        this.currentAssignUserDivCode = entity.getCurrentAssignUserDivCode();
        this.createdUserBranchCode = entity.getCreatedUserBranchCode();
        this.createdUserDisplayName = entity.getCreatedUserDisplayName();
    }
}
