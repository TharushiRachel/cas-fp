package lk.sampath.cas_facility_paper.entity.master;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "T_CREDIT_FACILITY_TYPE")
@Data
public class CreditFacilityType {

    @Id
    @Column(name = "CREDIT_FACILITY_TYPE_ID")
    private Integer creditFacilityTypeID;

    @Column(name = "FACILITY_TYPE_NAME")
    private String facilityTypeName;
}
