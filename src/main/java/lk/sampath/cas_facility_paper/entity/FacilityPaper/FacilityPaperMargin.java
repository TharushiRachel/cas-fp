package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_MARGIN_CASV3")
public class FacilityPaperMargin {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_MARGIN_CASV3")
    @SequenceGenerator(name = "SEQ_FP_MARGIN_CASV3", sequenceName = "SEQ_FP_MARGIN_CASV3", allocationSize = 1)
    @Column(name = "MARGIN_ID")
    private Long marginId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Column(name = "EXIS_CASH_MARGIN")
    private BigDecimal exisCashMargin;

    @Column(name = "OUT_CASH_MARGIN")
    private BigDecimal outCashMargin;

    @Column(name = "PRO_CASH_MARGIN")
    private BigDecimal proCashMargin;

    @Column(name = "GRP_EXIS_CASH_MARGIN")
    private BigDecimal grpExisCashMargin;

    @Column(name = "GRP_OUT_CASH_MARGIN")
    private BigDecimal grpOutCashMargin;

    @Column(name = "GRP_PRO_CASH_MARGIN")
    private BigDecimal grpProCashMargin;
}
