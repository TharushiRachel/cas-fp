package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperStatus;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FacilityPaperStatusDTO {

    private Long statusId;
    private Integer facilityPaperId;
    private FPStatus currentFacilityPaperStatus;
    private String currentAuthorityLevel;
    private String fpApprovingAuthorityLevel;
    private Long currentCycle;
    private LocalDateTime inProgressDate;
    private LocalDateTime approvedDate;
    private LocalDateTime canceledDate;
    private LocalDateTime rejectedDate;

    public FacilityPaperStatusDTO() {
    }

    @JsonIgnore
    public FacilityPaperStatusDTO(FacilityPaperStatus entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.statusId = entity.getStatusId();
        this.facilityPaperId = facilityPaperId;
        this.currentFacilityPaperStatus = entity.getCurrentFacilityPaperStatus();
        this.currentAuthorityLevel = entity.getCurrentAuthorityLevel();
        this.fpApprovingAuthorityLevel = entity.getFpApprovingAuthorityLevel();
        this.currentCycle = entity.getCurrentCycle();
        this.inProgressDate = entity.getInProgressDate();
        this.approvedDate = entity.getApprovedDate();
        this.canceledDate = entity.getCanceledDate();
        this.rejectedDate = entity.getRejectedDate();
    }
}
