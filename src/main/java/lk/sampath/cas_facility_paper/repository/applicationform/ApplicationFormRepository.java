package lk.sampath.cas_facility_paper.repository.applicationform;

import lk.sampath.cas_facility_paper.entity.applicationform.ApplicationForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationFormRepository extends JpaRepository<ApplicationForm, Integer> {
}
