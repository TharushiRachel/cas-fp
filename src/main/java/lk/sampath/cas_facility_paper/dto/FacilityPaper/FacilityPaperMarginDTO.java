package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperMargin;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FacilityPaperMarginDTO {

    private Long marginId;
    private Integer facilityPaperId;
    private BigDecimal exisCashMargin;
    private BigDecimal outCashMargin;
    private BigDecimal proCashMargin;
    private BigDecimal grpExisCashMargin;
    private BigDecimal grpOutCashMargin;
    private BigDecimal grpProCashMargin;

    public FacilityPaperMarginDTO() {
    }

    @JsonIgnore
    public FacilityPaperMarginDTO(FacilityPaperMargin entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.marginId = entity.getMarginId();
        this.facilityPaperId = facilityPaperId;
        this.exisCashMargin = entity.getExisCashMargin();
        this.outCashMargin = entity.getOutCashMargin();
        this.proCashMargin = entity.getProCashMargin();
        this.grpExisCashMargin = entity.getGrpExisCashMargin();
        this.grpOutCashMargin = entity.getGrpOutCashMargin();
        this.grpProCashMargin = entity.getGrpProCashMargin();
    }
}
