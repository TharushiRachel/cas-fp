package lk.sampath.cas_facility_paper.entity.master;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "T_CREDIT_FACILITY_TEMPLATE")
@Data
public class CreditFacilityTemplate {

    @Id
    @Column(name = "CREDIT_FACILITY_TEMPLATE_ID")
    private Integer creditFacilityTemplateID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDIT_FACILITY_TYPE_ID")
    @ToString.Exclude
    private CreditFacilityType creditFacilityType;

    @Column(name = "CREDIT_FACILITY_NAME")
    private String creditFacilityName;

    @Column(name = "MAXIMUM_FACILITY_AMOUNT")
    private BigDecimal maxFacilityAmount;

    @Column(name = "MINIMUM_FACILITY_AMOUNT")
    private BigDecimal minFacilityAmount;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "creditFacilityTemplate")
    @ToString.Exclude
    private Set<CftVitalInfo> cftVitalInfos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "creditFacilityTemplate")
    @ToString.Exclude
    private Set<CftInterestRate> cftInterestRates = new HashSet<>();
}
