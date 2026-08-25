package lk.sampath.cas_facility_paper.repository.master;

import lk.sampath.cas_facility_paper.entity.master.WorkFlowTemplate;
import lk.sampath.cas_facility_paper.enums.MasterDataApproveStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WorkFlowTemplateRepository extends JpaRepository<WorkFlowTemplate, Integer> {

    Optional<WorkFlowTemplate> findByCodeAndStatusAndApproveStatus(String code, Status status, MasterDataApproveStatus approveStatus);
}
