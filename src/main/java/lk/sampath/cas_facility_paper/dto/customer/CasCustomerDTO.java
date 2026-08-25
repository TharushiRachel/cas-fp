package lk.sampath.cas_facility_paper.dto.customer;

import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;

@Data
public class CasCustomerDTO {

    private Integer casCustomerID;
    private Integer customerID;
    private Integer facilityPaperID;
    private Boolean isPrimary;
    private Integer displayOrder;
    private Status status;
}
