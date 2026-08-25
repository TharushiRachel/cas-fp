package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_GROUP_EXPOSURE_CASV3")
public class FacilityPaperGroupExposure {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_GROUP_EXP_CASV3")
    @SequenceGenerator(name = "SEQ_FP_GROUP_EXP_CASV3", sequenceName = "SEQ_FP_GROUP_EXP_CASV3", allocationSize = 1)
    @Column(name = "GROUP_EXPOSURE_ID")
    private Long groupExposureId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Enumerated(EnumType.STRING)
    @Column(name = "ADD_TOTAL_EXP_TO_GROUP_EXP")
    private YesNo addTotalExpToGroupExp;

    @Column(name = "GRP_TOTAL_DIRECT_EXPOSURE_EXIS")
    private BigDecimal grpTotalDirectExposureExis;

    @Column(name = "GRP_TOTAL_DIRECT_EXPOSURE_PRE")
    private BigDecimal grpTotalDirectExposurePre;

    @Column(name = "GRP_TOTAL_DIRECT_EXPOSURE_NEW")
    private BigDecimal grpTotalDirectExposureNew;

    @Column(name = "GRP_TOTAL_INDIR_EXPOSURE_EXIS")
    private BigDecimal grpTotalIndirExposureExis;

    @Column(name = "GRP_TOTAL_INDIR_EXPOSURE_PRE")
    private BigDecimal grpTotalIndirExposurePre;

    @Column(name = "GRP_TOTAL_INDIR_EXPOSURE_NEW")
    private BigDecimal grpTotalIndirExposureNew;

    @Column(name = "GRP_TOTAL_EXPOSURE_EXIS")
    private BigDecimal grpTotalExposureExis;

    @Column(name = "GRP_TOTAL_EXPOSURE_PRE")
    private BigDecimal grpTotalExposurePre;

    @Column(name = "GRP_TOTAL_EXPOSURE_NEW")
    private BigDecimal grpTotalExposureNew;

    @Column(name = "GRP_NET_TOTAL_EXPOSURE_EXIS")
    private BigDecimal grpNetTotalExposureExis;

    @Column(name = "GRP_NET_TOTAL_EXPOSURE_PRE")
    private BigDecimal grpNetTotalExposurePre;

    @Column(name = "GRP_NET_TOTAL_EXPOSURE_NEW")
    private BigDecimal grpNetTotalExposureNew;
}
