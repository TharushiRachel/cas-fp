package lk.sampath.cas_facility_paper.entity.master;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.InterestRatingSubCategory;
import lk.sampath.cas_facility_paper.enums.MasterDataApproveStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_CFT_INTEREST_RATE")
@Data
public class CftInterestRate {

    @Id
    @Column(name = "CFT_INTEREST_RATE_ID")
    private Integer cftInterestRateID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDIT_FACILITY_TEMPLATE_ID")
    @ToString.Exclude
    private CreditFacilityTemplate creditFacilityTemplate;

    @Column(name = "RATE_NAME")
    private String rateName;

    @Column(name = "RATE_CODE")
    private String rateCode;

    @Column(name = "VALUE")
    private Double value;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_DEFAULT")
    private YesNo isDefault;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_EDITABLE")
    private YesNo isEditable;

    @Enumerated(EnumType.STRING)
    @Column(name = "INTEREST_RATING_SUB_CATEGORY")
    private InterestRatingSubCategory interestRatingSubCategory;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @Enumerated(EnumType.STRING)
    @Column(name = "APPROVE_STATUS")
    private MasterDataApproveStatus approveStatus;
}
