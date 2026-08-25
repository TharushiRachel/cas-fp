package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperReview;
import lk.sampath.cas_facility_paper.enums.PaperReviewStatus;
import lombok.Data;

@Data
public class FacilityPaperReviewDTO {

    private Long reviewId;
    private Integer facilityPaperId;
    private Long reviewUserId;
    private String reviewUserName;
    private String reviewUserDisplayName;
    private PaperReviewStatus paperReviewStatus;

    public FacilityPaperReviewDTO() {
    }

    @JsonIgnore
    public FacilityPaperReviewDTO(FacilityPaperReview entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.reviewId = entity.getReviewId();
        this.facilityPaperId = facilityPaperId;
        this.reviewUserId = entity.getReviewUserId();
        this.reviewUserName = entity.getReviewUserName();
        this.reviewUserDisplayName = entity.getReviewUserDisplayName();
        this.paperReviewStatus = entity.getPaperReviewStatus();
    }
}
