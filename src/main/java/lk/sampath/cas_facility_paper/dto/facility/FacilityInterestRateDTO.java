package lk.sampath.cas_facility_paper.dto.facility;

import lk.sampath.cas_facility_paper.enums.InterestRatingSubCategory;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

@Data
public class FacilityInterestRateDTO {
    private Integer facilityInterestRateId;
    private Integer cftInterestRateId;
    private String rateName;
    private String rateCode;
    private String userComment;
    private Double value;
    private YesNo isDefault;
    private InterestRatingSubCategory interestRatingSubCategory;
    private YesNo isEditable;
    private Status status;
}
