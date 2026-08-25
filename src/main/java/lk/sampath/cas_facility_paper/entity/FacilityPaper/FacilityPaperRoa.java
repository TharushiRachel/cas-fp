package lk.sampath.cas_facility_paper.entity.FacilityPaper;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "T_FACILITY_PAPER_ROA_CASV3")
public class FacilityPaperRoa {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_FP_ROA_CASV3")
    @SequenceGenerator(name = "SEQ_FP_ROA_CASV3", sequenceName = "SEQ_FP_ROA_CASV3", allocationSize = 1)
    @Column(name = "ROA_ID")
    private Long roaId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_PAPER_ID")
    private FacilityPaper facilityPaper;

    @Column(name = "ROA_PERCENTAGE_EXISTING")
    private BigDecimal roaPercentageExisting;

    @Column(name = "ROA_PERCENTAGE_PROPOSED")
    private BigDecimal roaPercentageProposed;
}
