package lk.sampath.cas_facility_paper.dto.facility;

import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

@Data
public class FacilityVitalInfoDataDTO {
    private Integer facilityVitalInfoDataId;
    private Integer cftVitalInfoId;
    private String vitalInfoName;
    private String vitalInfoData;
    private YesNo mandatory;
    private Integer displayOrder;
    private Status status;
}
