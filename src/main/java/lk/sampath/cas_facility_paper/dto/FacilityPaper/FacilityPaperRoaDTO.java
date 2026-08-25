package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperRoa;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FacilityPaperRoaDTO {

    private Long roaId;
    private Integer facilityPaperId;
    private BigDecimal roaPercentageExisting;
    private BigDecimal roaPercentageProposed;

    public FacilityPaperRoaDTO() {
    }

    @JsonIgnore
    public FacilityPaperRoaDTO(FacilityPaperRoa entity, Integer facilityPaperId) {
        if (entity == null) {
            return;
        }
        this.roaId = entity.getRoaId();
        this.facilityPaperId = facilityPaperId;
        this.roaPercentageExisting = entity.getRoaPercentageExisting();
        this.roaPercentageProposed = entity.getRoaPercentageProposed();
    }
}
