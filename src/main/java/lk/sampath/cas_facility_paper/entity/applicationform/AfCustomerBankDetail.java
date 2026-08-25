package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_CUSTOMER_BANK_DETAILS")
@Data
public class AfCustomerBankDetail {

    @Id
    @Column(name = "AF_CUSTOMER_BANK_DETAILS_ID")
    private Integer afCustomerBankDetailsID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_CUSTOMER_ID")
    @ToString.Exclude
    private AfCustomer afCustomer;

    @Column(name = "BANK_ACCOUNT_NUMBER")
    private String bankAccountNumber;

    @Column(name = "BANK_ACCOUNT_TYPE")
    private String bankAccountType;

    @Column(name = "BRANCH_CODE")
    private String branchCode;

    @Column(name = "ACCOUNT_CLS_FLAG")
    private String accountCLSFlag;

    @Column(name = "ACCOUNT_SINCE")
    private String accSince;

    @Column(name = "SCHM_CODE")
    private String schmCode;

    @Column(name = "SCHM_TYPE")
    private String schmType;

    @Column(name = "ACCOUNT_CURRENCY_CODE")
    private String accountCurrencyCode;

    @Column(name = "ACCOUNT_STATUS")
    private String accountStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
