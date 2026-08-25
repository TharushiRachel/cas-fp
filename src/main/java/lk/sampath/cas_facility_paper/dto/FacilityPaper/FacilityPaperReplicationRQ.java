package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FacilityPaperReplicationRQ {

    @JsonProperty("originalFacilityPaperID")
    @JsonAlias({"originalFacilityPaperId"})
    private Integer originalFacilityPaperId;

    private String assignUserDisplayName;
    private String createdUserDisplayName;
    private String currentAssignUser;

    @JsonProperty("currentAssignUserID")
    @JsonAlias({"currentAssignUserId"})
    private Long currentAssignUserId;

    private String currentAssignUserDivCode;
    private String currentAuthorityLevel;

    @JsonProperty("workflowTemplateID")
    @JsonAlias({"workflowTemplateId"})
    private Integer workflowTemplateId;

    private String branchCode;

    @JsonProperty("assignUserUpmID")
    @JsonAlias({"assignUserUpmId"})
    private Long assignUserUpmId;

    private String assignUserUpmGroupCode;

    @JsonIgnore
    public String resolveCreatedBy() {
        if (currentAssignUser != null) {
            return currentAssignUser;
        }
        return "SYSTEM";
    }
}
