package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_CUSTOMER_TELEPHONE")
@Data
public class AfCustomerTelephone {

    @Id
    @Column(name = "AF_CUSTOMER_TELEPHONE_ID")
    private Integer afCustomerTelephoneID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_CUSTOMER_ID")
    @ToString.Exclude
    private AfCustomer afCustomer;

    @Column(name = "CONTACT_NUMBER")
    private String contactNumber;

    @Column(name = "DESCRIPTION")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
