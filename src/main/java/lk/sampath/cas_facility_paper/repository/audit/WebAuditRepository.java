package lk.sampath.cas_facility_paper.repository.audit;

import lk.sampath.cas_facility_paper.entity.audit.WebAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WebAuditRepository extends JpaRepository<WebAudit, Integer> {
}
