package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperGroupExposure;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FacilityPaperGroupExposureDTO {

    private Long groupExposureId;
    private Integer facilityPaperId;
    private YesNo addTotalExpToGroupExp;
    private BigDecimal grpTotalDirectExposureExis;
    private BigDecimal grpTotalDirectExposurePre;
    private BigDecimal grpTotalDirectExposureNew;
    private BigDecimal grpTotalIndirExposureExis;
    private BigDecimal grpTotalIndirExposurePre;
    private BigDecimal grpTotalIndirExposureNew;
    private BigDecimal grpTotalExposureExis;
    private BigDecimal grpTotalExposurePre;
    private BigDecimal grpTotalExposureNew;
    private BigDecimal grpNetTotalExposureExis;
    private BigDecimal grpNetTotalExposurePre;
    private BigDecimal grpNetTotalExposureNew;

    public FacilityPaperGroupExposureDTO() {
    }

    @JsonIgnore
    public FacilityPaperGroupExposureDTO(FacilityPaperGroupExposure entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.groupExposureId = entity.getGroupExposureId();
        this.facilityPaperId = facilityPaperId;
        this.addTotalExpToGroupExp = entity.getAddTotalExpToGroupExp();
        this.grpTotalDirectExposureExis = entity.getGrpTotalDirectExposureExis();
        this.grpTotalDirectExposurePre = entity.getGrpTotalDirectExposurePre();
        this.grpTotalDirectExposureNew = entity.getGrpTotalDirectExposureNew();
        this.grpTotalIndirExposureExis = entity.getGrpTotalIndirExposureExis();
        this.grpTotalIndirExposurePre = entity.getGrpTotalIndirExposurePre();
        this.grpTotalIndirExposureNew = entity.getGrpTotalIndirExposureNew();
        this.grpTotalExposureExis = entity.getGrpTotalExposureExis();
        this.grpTotalExposurePre = entity.getGrpTotalExposurePre();
        this.grpTotalExposureNew = entity.getGrpTotalExposureNew();
        this.grpNetTotalExposureExis = entity.getGrpNetTotalExposureExis();
        this.grpNetTotalExposurePre = entity.getGrpNetTotalExposurePre();
        this.grpNetTotalExposureNew = entity.getGrpNetTotalExposureNew();
    }
}
