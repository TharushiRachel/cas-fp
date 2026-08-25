package lk.sampath.cas_facility_paper.repository.master;

import lk.sampath.cas_facility_paper.entity.master.UpcTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UpcTemplateRepository extends JpaRepository<UpcTemplate, Integer> {
}
