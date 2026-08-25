package lk.sampath.cas_facility_paper.dto.facility;

import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

@Data
public class FacilityDocumentDTO {
    private Integer facilityDocumentId;
    private Integer cftSupportDocId;
    private YesNo mandatory;
    private Integer displayOrder;
    private String remark;
    private Status status;
}
