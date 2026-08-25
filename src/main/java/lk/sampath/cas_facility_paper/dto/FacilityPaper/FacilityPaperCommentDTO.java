package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperComment;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityPaperCommentDTO {

    @JsonProperty("fpCommentID")
    @JsonAlias({"fpCommentId"})
    private Integer fpCommentId;

    @JsonProperty("facilityPaperID")
    @JsonAlias({"facilityPaperId"})
    private Integer facilityPaperId;

    private String comment;

    @JsonProperty("createdUserID")
    @JsonAlias({"createdUserId"})
    private Long createdUserId;

    private String createdUser;
    private String createdUserDisplayName;
    private String createdUserDivCode;
    private String createdUserUpmCode;

    @JsonProperty("assignedUserID")
    @JsonAlias({"assignedUserId"})
    private Long assignedUserId;

    private String assignedUser;
    private String assignedUserDisplayName;
    private String assignedUserDivCode;
    private String actionMessage;
    private YesNo isPublic;
    private YesNo isDivisionOnly;
    private YesNo isUsersOnly;
    private FPStatus currentFacilityPaperStatus;
    private Status status;
    private String createdBy;

    public FacilityPaperCommentDTO() {
    }

    public FacilityPaperCommentDTO(FacilityPaperComment entity) {
        if (entity == null) {
            return;
        }
        this.fpCommentId = entity.getFpCommentID();
        if (entity.getFacilityPaper() != null) {
            this.facilityPaperId = entity.getFacilityPaper().getFacilityPaperID();
        }
        this.comment = entity.getComment();
        this.createdUserId = entity.getCreatedUserID();
        this.createdUser = entity.getCreatedUser();
        this.createdUserDisplayName = entity.getCreatedUserDisplayName();
        this.createdUserDivCode = entity.getCreatedUserDivCode();
        this.createdUserUpmCode = entity.getCreatedUserUpmCode();
        this.assignedUserId = entity.getAssignedUserID();
        this.assignedUser = entity.getAssignedUser();
        this.assignedUserDisplayName = entity.getAssignedUserDisplayName();
        this.assignedUserDivCode = entity.getAssignedUserDivCode();
        this.actionMessage = entity.getActionMessage();
        this.isPublic = entity.getIsPublic();
        this.isDivisionOnly = entity.getIsDivisionOnly();
        this.isUsersOnly = entity.getIsUsersOnly();
        this.currentFacilityPaperStatus = entity.getCurrentFacilityPaperStatus();
        this.status = entity.getStatus();
        this.createdBy = entity.getCreatedBy();
    }
}
