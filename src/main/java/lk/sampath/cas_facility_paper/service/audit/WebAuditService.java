package lk.sampath.cas_facility_paper.service.audit;

import com.fasterxml.jackson.databind.ObjectMapper;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.entity.audit.WebAudit;
import lk.sampath.cas_facility_paper.enums.AuditType;
import lk.sampath.cas_facility_paper.enums.WebAuditMainCategory;
import lk.sampath.cas_facility_paper.enums.WebAuditSubCategory;
import lk.sampath.cas_facility_paper.repository.audit.WebAuditRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@Log4j2
public class WebAuditService {

    private final WebAuditRepository webAuditRepository;
    private final ObjectMapper objectMapper;

    public WebAuditService(WebAuditRepository webAuditRepository, ObjectMapper objectMapper) {
        this.webAuditRepository = webAuditRepository;
        this.objectMapper = objectMapper;
    }

    @Async
    public void saveFacilityPaperAudit(FacilityPaperDTO facilityPaperDTO, Integer previousFacilityPaperId,
                                       String userName, Long userId, WebAuditSubCategory subCategory) {
        try {
            WebAudit webAudit = new WebAudit();
            webAudit.setUserID(userId);
            webAudit.setUserName(userName);
            webAudit.setAuditType(AuditType.FACILITY_PAPER);
            webAudit.setAuditTypeID(facilityPaperDTO.getFacilityPaperId());
            webAudit.setWebAuditMainCategory(WebAuditMainCategory.FACILITY_PAPER);
            webAudit.setWebAuditSubCategory(subCategory);
            webAudit.setAuditedDateTime(LocalDateTime.now());
            webAudit.setUpdateContent(toJson(buildContent(facilityPaperDTO)));
            if (previousFacilityPaperId != null) {
                Map<String, Object> previous = new LinkedHashMap<>();
                previous.put("facilityPaperID", previousFacilityPaperId);
                webAudit.setPreviousContent(toJson(previous));
            }
            webAuditRepository.save(webAudit);
            log.info("Web audit saved for facility paper {}", facilityPaperDTO.getFacilityPaperId());
        } catch (Exception e) {
            log.error("ERROR: Failed to save web audit for facility paper {}", facilityPaperDTO.getFacilityPaperId(), e);
        }
    }

    private Map<String, Object> buildContent(FacilityPaperDTO dto) {
        Map<String, Object> content = new LinkedHashMap<>();
        content.put("facilityPaperID", dto.getFacilityPaperId());
        content.put("fpRefNumber", dto.getFpRefNumber());
        content.put("branchCode", dto.getBranchCode());
        content.put("upcTemplateID", dto.getUpcTemplateId());
        content.put("workflowTemplateID", dto.getWorkflowTemplateId());
        content.put("leadRefNumber", dto.getLeadRefNumber());
        return content;
    }

    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (Exception e) {
            return String.valueOf(value);
        }
    }
}
