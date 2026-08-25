package lk.sampath.cas_facility_paper.repository.FacilityPaper;

import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacilityPaperRepository extends JpaRepository<FacilityPaper, Integer> {
}
