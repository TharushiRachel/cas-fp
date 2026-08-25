package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperExposure;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FacilityPaperExposureDTO {

    private Long exposureId;
    private Integer facilityPaperId;
    private BigDecimal totalDirectExposureExisting;
    private BigDecimal totalDirectExposurePrevious;
    private BigDecimal totalDirectExposureNew;
    private BigDecimal totalIndirectExposureExisting;
    private BigDecimal totalIndirectExposurePrevious;
    private BigDecimal totalIndirectExposureNew;
    private BigDecimal totalExposureExisting;
    private BigDecimal totalExposurePrevious;
    private BigDecimal totalExposureNew;
    private BigDecimal netTotalExposureExisting;
    private BigDecimal netTotalExposurePrevious;
    private BigDecimal netTotalExposureNew;
    private LocalDateTime outstandingDate;

    public FacilityPaperExposureDTO() {
    }

    @JsonIgnore
    public FacilityPaperExposureDTO(FacilityPaperExposure entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.exposureId = entity.getExposureId();
        this.facilityPaperId = facilityPaperId;
        this.totalDirectExposureExisting = entity.getTotalDirectExposureExisting();
        this.totalDirectExposurePrevious = entity.getTotalDirectExposurePrevious();
        this.totalDirectExposureNew = entity.getTotalDirectExposureNew();
        this.totalIndirectExposureExisting = entity.getTotalIndirectExposureExisting();
        this.totalIndirectExposurePrevious = entity.getTotalIndirectExposurePrevious();
        this.totalIndirectExposureNew = entity.getTotalIndirectExposureNew();
        this.totalExposureExisting = entity.getTotalExposureExisting();
        this.totalExposurePrevious = entity.getTotalExposurePrevious();
        this.totalExposureNew = entity.getTotalExposureNew();
        this.netTotalExposureExisting = entity.getNetTotalExposureExisting();
        this.netTotalExposurePrevious = entity.getNetTotalExposurePrevious();
        this.netTotalExposureNew = entity.getNetTotalExposureNew();
        this.outstandingDate = entity.getOutstandingDate();
    }
}
