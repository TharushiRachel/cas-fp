package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_EXPOSURE_CASV3")
public class FacilityPaperExposure {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_EXPOSURE_CASV3")
    @SequenceGenerator(name = "SEQ_FP_EXPOSURE_CASV3", sequenceName = "SEQ_FP_EXPOSURE_CASV3", allocationSize = 1)
    @Column(name ="EXPOSURE_ID")
    private Long exposureId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Column(name = "TOTAL_DIRECT_EXPOSURE_EXIS")
    private BigDecimal totalDirectExposureExisting;

    @Column(name = "TOTAL_DIRECT_EXPOSURE_PRE")
    private BigDecimal totalDirectExposurePrevious;

    @Column(name = "TOTAL_DIRECT_EXPOSURE_NEW")
    private BigDecimal totalDirectExposureNew;

    @Column(name = "TOTAL_INDIRECT_EXPOSURE_EXIS")
    private BigDecimal totalIndirectExposureExisting;

    @Column(name = "TOTAL_INDIRECT_EXPOSURE_PRE")
    private BigDecimal totalIndirectExposurePrevious;

    @Column(name = "TOTAL_INDIRECT_EXPOSURE_NEW")
    private BigDecimal totalIndirectExposureNew;

    @Column(name = "TOTAL_EXPOSURE_EXIS")
    private BigDecimal totalExposureExisting;

    @Column(name = "TOTAL_EXPOSURE_PREVIOUS")
    private BigDecimal totalExposurePrevious;

    @Column(name = "TOTAL_EXPOSURE_NEW")
    private BigDecimal totalExposureNew;

    @Column(name = "NET_TOTAL_EXPOSURE_EXIS")
    private BigDecimal netTotalExposureExisting;

    @Column(name = "NET_TOTAL_EXPOSURE_PRE")
    private BigDecimal netTotalExposurePrevious;

    @Column(name = "NET_TOTAL_EXPOSURE_NEW")
    private BigDecimal netTotalExposureNew;

    @Column(name = "OUTSTANDING_DATE")
    private LocalDateTime outstandingDate;
}
