package lk.sampath.cas_facility_paper.dto.facility;

import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;

@Data
public class FacilityPurposeOfAdvanceDTO {
    private Integer facilityPurposeOfAdvanceId;
    private String purposeOfAdvance;
    private Status status;
}
