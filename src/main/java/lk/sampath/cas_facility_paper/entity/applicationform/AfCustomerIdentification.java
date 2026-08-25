package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.CustomerIdentificationType;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_CUSTOMER_IDENTIFICATION")
@Data
public class AfCustomerIdentification {

    @Id
    @Column(name = "AF_IDENTIFICATION_ID")
    private Integer afIdentificationID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_CUSTOMER_ID")
    @ToString.Exclude
    private AfCustomer afCustomer;

    @Enumerated(EnumType.STRING)
    @Column(name = "IDENTIFICATION_TYPE")
    private CustomerIdentificationType identificationType;

    @Column(name = "IDENTIFICATION_NUMBER")
    private String identificationNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
