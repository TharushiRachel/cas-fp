package lk.sampath.cas_facility_paper.entity.facilitypaper.facility;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.common.UserTrackableEntity;
import lk.sampath.cas_facility_paper.enums.InterestRatingSubCategory;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "T_FACILITY_INTEREST_RATE")
@Data
@EqualsAndHashCode(callSuper = false)
public class FacilityInterestRate extends UserTrackableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FACILITY_INTEREST_RATE")
    @SequenceGenerator(name = "SEQ_T_FACILITY_INTEREST_RATE", sequenceName = "SEQ_T_FACILITY_INTEREST_RATE", allocationSize = 1)
    @Column(name = "FACILITY_INTEREST_RATE_ID")
    private Integer facilityInterestRateID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_ID")
    @ToString.Exclude
    private Facility facility;

    @Column(name = "CFT_INTEREST_RATE_ID")
    private Integer cftInterestRateID;

    @Column(name = "RATE_NAME")
    private String rateName;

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
    @Column(name = "INTEREST_RATING_SUB_CATEGORY")
    private InterestRatingSubCategory interestRatingSubCategory;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_EDITABLE")
    private YesNo isEditable;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
