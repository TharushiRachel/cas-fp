package lk.sampath.cas_facility_paper.repository.FacilityPaper;

import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacilityPaperCommentRepository extends JpaRepository<FacilityPaperComment, Integer> {

    List<FacilityPaperComment> findByFacilityPaper_FacilityPaperIDOrderByFpCommentIDAsc(Integer facilityPaperID);
}
