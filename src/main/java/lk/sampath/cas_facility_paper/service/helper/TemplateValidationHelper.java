package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.entity.master.UpcTemplate;
import lk.sampath.cas_facility_paper.entity.master.WorkFlowTemplate;
import lk.sampath.cas_facility_paper.enums.MasterDataApproveStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.repository.master.UpcTemplateRepository;
import lk.sampath.cas_facility_paper.repository.master.WorkFlowTemplateRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class TemplateValidationHelper {

    public static final String DEFAULT_WORKFLOW_TEMPLATE_CODE = "DEFAULT_001";

    private final UpcTemplateRepository upcTemplateRepository;
    private final WorkFlowTemplateRepository workFlowTemplateRepository;

    public TemplateValidationHelper(UpcTemplateRepository upcTemplateRepository,
                                    WorkFlowTemplateRepository workFlowTemplateRepository) {
        this.upcTemplateRepository = upcTemplateRepository;
        this.workFlowTemplateRepository = workFlowTemplateRepository;
    }

    public void validateUpcTemplate(Integer upcTemplateId) {
        if (upcTemplateId == null) {
            return;
        }
        UpcTemplate upcTemplate = upcTemplateRepository.findById(upcTemplateId)
                .orElseThrow(() -> new ApiRequestException("UPC template not found"));
        if (upcTemplate.getApproveStatus() != MasterDataApproveStatus.APPROVED) {
            log.error("ERROR: Cannot apply not approved UPC template, {}", upcTemplateId);
            throw new ApiRequestException("Cannot apply a template that is not approved");
        }
    }

    public WorkFlowTemplate validateWorkflowTemplate(Integer workflowTemplateId) {
        if (workflowTemplateId == null) {
            return null;
        }
        WorkFlowTemplate workFlowTemplate = workFlowTemplateRepository.findById(workflowTemplateId)
                .orElseThrow(() -> new ApiRequestException("Workflow template not found"));
        if (workFlowTemplate.getApproveStatus() != MasterDataApproveStatus.APPROVED) {
            log.error("ERROR: Cannot apply not approved workflow template, {}", workflowTemplateId);
            throw new ApiRequestException("Cannot apply a template that is not approved");
        }
        return workFlowTemplate;
    }

    public WorkFlowTemplate getDefaultApprovedWorkflowTemplate() {
        return workFlowTemplateRepository.findByCodeAndStatusAndApproveStatus(
                DEFAULT_WORKFLOW_TEMPLATE_CODE,
                Status.ACT,
                MasterDataApproveStatus.APPROVED
        ).orElseThrow(() -> new ApiRequestException("Default facility workflow template is not defined"));
    }
}
