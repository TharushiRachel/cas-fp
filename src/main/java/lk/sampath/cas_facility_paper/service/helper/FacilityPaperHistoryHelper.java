package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperAssignmentDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperStatusHistory;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperStatusHistoryRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Log4j2
public class FacilityPaperHistoryHelper {

    private final FacilityPaperStatusHistoryRepository statusHistoryRepository;

    public FacilityPaperHistoryHelper(FacilityPaperStatusHistoryRepository statusHistoryRepository) {
        this.statusHistoryRepository = statusHistoryRepository;
    }

    public void saveDraftHistory(FacilityPaper facilityPaper, FacilityPaperAssignmentDTO assignment, String actionMessage) {
        FacilityPaperStatusHistory history = new FacilityPaperStatusHistory();
        history.setFacilityPaper(facilityPaper);
        history.setFacilityPaperStatus(FPStatus.DRAFT);
        history.setUpdateDate(LocalDateTime.now());
        history.setWorkflowOrder("0");
        history.setIsPublic(YesNo.Y);
        history.setIsUsersOnly(YesNo.N);
        history.setIsDivisionOnly(YesNo.N);
        history.setAssignDepartmentCode(null);
        history.setActionMessage(actionMessage);
        if (assignment != null) {
            history.setUpdateBy(assignment.getAssignUserDisplayName());
            history.setUpdatedUser(assignment.getCurrentAssignUser());
            history.setAssignUserID(assignment.getCurrentAssignUserId());
            history.setAssignUser(assignment.getCurrentAssignUser());
            history.setAssignUserDisplayName(assignment.getAssignUserDisplayName());
            history.setAssignUserUpmID(assignment.getAssignUserUpmId());
            history.setAssignUserUpmGroupCode(assignment.getAssignUserUpmGroupCode());
            history.setAssignUserDivCode(assignment.getCurrentAssignUserDivCode());
        }
        statusHistoryRepository.save(history);
        log.info("Draft status history saved for paper {}", facilityPaper.getFacilityPaperID());
    }
}
