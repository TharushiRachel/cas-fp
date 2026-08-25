package lk.sampath.cas_facility_paper.repository.FacilityPaper;

import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperExposure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FacilityPaperExposureRepository extends JpaRepository<FacilityPaperExposure, Long> {

	Optional<FacilityPaperExposure> findByFacilityPaper_FacilityPaperID(Integer facilityPaperID);

	void deleteByFacilityPaper_FacilityPaperID(Integer facilityPaperID);
}
