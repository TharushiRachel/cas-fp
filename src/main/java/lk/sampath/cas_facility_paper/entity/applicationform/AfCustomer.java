package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "T_AF_CUSTOMER")
@Data
public class AfCustomer {

    @Id
    @Column(name = "AF_CUSTOMER_ID")
    private Integer afCustomerID;

    @Column(name = "CUSTOMER_ID")
    private Integer customerID;

    @Column(name = "CUSTOMER_FINANCIAL_ID")
    private String customerFinancialID;

    @Column(name = "CUSTOMER_NAME")
    private String customerName;

    @Column(name = "EMAIL_ADDRESS")
    private String emailAddress;

    @Column(name = "SECONDARY_EMAIL_ADDRESS")
    private String secondaryEmailAddress;

    @Column(name = "DATE_OF_BIRTH")
    private LocalDateTime dateOfBirth;

    @Column(name = "CIVIL_STATUS")
    private String civilStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afCustomer")
    @ToString.Exclude
    private Set<AfCustomerAddress> afCustomerAddresses = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afCustomer")
    @ToString.Exclude
    private Set<AfCustomerTelephone> afCustomerTelephones = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afCustomer")
    @ToString.Exclude
    private Set<AfCustomerIdentification> afCustomerIdentifications = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "afCustomer")
    @ToString.Exclude
    private Set<AfCustomerBankDetail> afCustomerBankDetails = new HashSet<>();
}
