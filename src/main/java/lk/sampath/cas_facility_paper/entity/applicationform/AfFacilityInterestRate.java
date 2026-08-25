package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_FACILITY_INTEREST_RATE")
@Data
public class AfFacilityInterestRate {

    @Id
    @Column(name = "FACILITY_INTEREST_RATE_ID")
    private Integer facilityInterestRateID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_FACILITY_ID")
    @ToString.Exclude
    private AfFacility afFacility;

    @Column(name = "CFT_INTEREST_RATE_ID")
    private Integer cftInterestRateID;

    @Column(name = "RATE_CODE")
    private String rateCode;

    @Column(name = "USER_COMMENT")
    private String userComment;

    @Column(name = "VALUE")
    private Double value;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_DEFAULT")
    private YesNo isDefault;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
