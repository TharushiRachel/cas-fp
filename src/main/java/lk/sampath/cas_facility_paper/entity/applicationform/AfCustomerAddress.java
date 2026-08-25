package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_CUSTOMER_ADDRESS")
@Data
public class AfCustomerAddress {

    @Id
    @Column(name = "AF_CUSTOMER_ADDRESS_ID")
    private Integer afCustomerAddressID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_CUSTOMER_ID")
    @ToString.Exclude
    private AfCustomer afCustomer;

    @Column(name = "ADDRESS_TYPE")
    private String addressType;

    @Column(name = "ADDRESS1")
    private String address1;

    @Column(name = "ADDRESS2")
    private String address2;

    @Column(name = "CITY")
    private String city;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
