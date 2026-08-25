package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityPaperGenerateRQ {

    @JsonProperty("applicationFormID")
    @JsonAlias({"applicationFormId"})
    private Integer applicationFormId;

    private String afRefNumber;

    @JsonProperty("currentAssignUserID")
    @JsonAlias({"currentAssignUserId"})
    private Long currentAssignUserId;

    @JsonProperty("currentAssignADUserID")
    @JsonAlias({"currentAssignAdUserId"})
    private String currentAssignAdUserId;

    private String currentAssignUser;
    private String currentAssignUserDivCode;
    private String assignUserDisplayName;
    private String createdUserDisplayName;

    @JsonProperty("assignUserUpmID")
    @JsonAlias({"assignUserUpmId"})
    private Long assignUserUpmId;

    private String assignUserUpmGroupCode;
    private String comment;
    private AfCommentDTO afCommentDTO;

    @JsonIgnore
    public String resolveComment() {
        if (comment != null) {
            return comment;
        }
        if (afCommentDTO != null) {
            return afCommentDTO.getComment();
        }
        return null;
    }

    @JsonIgnore
    public String resolveCreatedBy() {
        if (currentAssignUser != null) {
            return currentAssignUser;
        }
        return "SYSTEM";
    }
}
