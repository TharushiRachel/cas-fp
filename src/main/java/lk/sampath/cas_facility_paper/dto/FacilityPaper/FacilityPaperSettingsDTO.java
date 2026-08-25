package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperSettings;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

@Data
public class FacilityPaperSettingsDTO {

    private Long settingId;
    private Integer facilityPaperId;
    private YesNo isCooperate;
    private YesNo isCommittee;
    private YesNo isFinancialYear;
    private YesNo isBccCreated;
    private String bccCreatedUserDisplayName;
    private String currentUpcCommented;
    private YesNo isEsgPaper;
    private YesNo isEsgApproved;
    private String approvedEsgScore;

    public FacilityPaperSettingsDTO() {
    }

    @JsonIgnore
    public FacilityPaperSettingsDTO(FacilityPaperSettings entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.settingId = entity.getSettingId();
        this.facilityPaperId = facilityPaperId;
        this.isCooperate = entity.getIsCooperate();
        this.isCommittee = entity.getIsCommittee();
        this.isFinancialYear = entity.getIsFinancialYear();
        this.isBccCreated = entity.getIsBccCreated();
        this.bccCreatedUserDisplayName = entity.getBccCreatedUserDisplayName();
        this.isEsgPaper = entity.getIsEsgPaper();
        this.isEsgApproved = entity.getIsEsgApproved();
        this.approvedEsgScore = entity.getApprovedEsgScore();
    }
}
