package lk.sampath.cas_facility_paper.repository.FacilityPaper;

import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperGroupExposure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FacilityPaperGroupExposureRepository extends JpaRepository<FacilityPaperGroupExposure, Long> {

	Optional<FacilityPaperGroupExposure> findByFacilityPaper_FacilityPaperID(Integer facilityPaperID);

	void deleteByFacilityPaper_FacilityPaperID(Integer facilityPaperID);
}
