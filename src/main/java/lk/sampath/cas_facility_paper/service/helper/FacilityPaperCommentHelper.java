package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperAssignmentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperCommentDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperComment;
import lk.sampath.cas_facility_paper.enums.FPStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lk.sampath.cas_facility_paper.exception.ApiRequestException;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperCommentRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@Log4j2
public class FacilityPaperCommentHelper {

    private final FacilityPaperCommentRepository commentRepository;
    private final FacilityPaperRepository facilityPaperRepository;

    public FacilityPaperCommentHelper(FacilityPaperCommentRepository commentRepository,
                                      FacilityPaperRepository facilityPaperRepository) {
        this.commentRepository = commentRepository;
        this.facilityPaperRepository = facilityPaperRepository;
    }

    public void saveComments(FacilityPaper facilityPaper, List<FacilityPaperCommentDTO> commentDTOs, String createdBy) {
        if (commentDTOs == null || commentDTOs.isEmpty()) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        for (FacilityPaperCommentDTO dto : commentDTOs) {
            saveComment(facilityPaper, dto, createdBy, now, null);
        }
    }

    public void saveDraftComment(FacilityPaper facilityPaper, FacilityPaperAssignmentDTO assignment,
                                 String comment, String actionMessage, String createdBy) {
        FacilityPaperCommentDTO dto = new FacilityPaperCommentDTO();
        dto.setComment(comment);
        dto.setActionMessage(actionMessage);
        dto.setCurrentFacilityPaperStatus(FPStatus.DRAFT);
        dto.setIsPublic(YesNo.Y);
        dto.setIsUsersOnly(YesNo.N);
        dto.setIsDivisionOnly(YesNo.N);
        dto.setStatus(Status.ACT);
        if (assignment != null) {
            dto.setCreatedUserId(assignment.getCurrentAssignUserId());
            dto.setCreatedUser(assignment.getCurrentAssignUser());
            dto.setCreatedUserDisplayName(assignment.getAssignUserDisplayName());
            dto.setCreatedUserDivCode(assignment.getCurrentAssignUserDivCode());
            dto.setCreatedUserUpmCode(assignment.getAssignUserUpmGroupCode());
            dto.setAssignedUserId(assignment.getCurrentAssignUserId());
            dto.setAssignedUser(assignment.getCurrentAssignUser());
            dto.setAssignedUserDisplayName(assignment.getAssignUserDisplayName());
            dto.setAssignedUserDivCode(assignment.getCurrentAssignUserDivCode());
        }
        saveComment(facilityPaper, dto, createdBy, LocalDateTime.now(), actionMessage);
    }

    public FacilityPaperCommentDTO addEditComment(FacilityPaperCommentDTO commentDTO, String createdBy) {
        if (commentDTO == null || commentDTO.getFacilityPaperId() == null) {
            throw new ApiRequestException("Facility paper ID is required to save a comment");
        }
        FacilityPaper facilityPaper = facilityPaperRepository.findById(commentDTO.getFacilityPaperId())
                .orElseThrow(() -> new ApiRequestException(
                        "Facility paper not found with id: " + commentDTO.getFacilityPaperId()));
        FacilityPaperComment saved = saveComment(facilityPaper, commentDTO, createdBy, LocalDateTime.now(),
                commentDTO.getActionMessage());
        log.info("Facility paper comment saved {} for paper {}", saved.getFpCommentID(), facilityPaper.getFacilityPaperID());
        return new FacilityPaperCommentDTO(saved);
    }

    public List<FacilityPaperCommentDTO> loadComments(Integer facilityPaperId) {
        List<FacilityPaperCommentDTO> comments = new ArrayList<>();
        if (facilityPaperId == null) {
            return comments;
        }
        for (FacilityPaperComment comment : commentRepository
                .findByFacilityPaper_FacilityPaperIDOrderByFpCommentIDAsc(facilityPaperId)) {
            comments.add(new FacilityPaperCommentDTO(comment));
        }
        return comments;
    }

    private FacilityPaperComment saveComment(FacilityPaper facilityPaper, FacilityPaperCommentDTO dto,
                                             String createdBy, LocalDateTime now, String defaultActionMessage) {
        boolean isNewComment = dto.getFpCommentId() == null;
        FacilityPaperComment comment;
        if (isNewComment) {
            comment = new FacilityPaperComment();
            comment.setCreatedBy(createdBy);
            comment.setCreatedDate(now);
            comment.setStatus(dto.getStatus() != null ? dto.getStatus() : Status.ACT);
        } else {
            comment = commentRepository.findById(dto.getFpCommentId())
                    .orElseThrow(() -> new ApiRequestException("Facility paper comment not found"));
            comment.setModifiedBy(createdBy);
            comment.setModifiedDate(now);
            if (dto.getStatus() != null) {
                comment.setStatus(dto.getStatus());
            }
        }
        comment.setFacilityPaper(facilityPaper);
        comment.setComment(dto.getComment());
        comment.setCreatedUserID(dto.getCreatedUserId());
        comment.setCreatedUser(dto.getCreatedUser());
        comment.setCreatedUserDisplayName(dto.getCreatedUserDisplayName());
        comment.setCreatedUserDivCode(dto.getCreatedUserDivCode());
        comment.setCreatedUserUpmCode(dto.getCreatedUserUpmCode());
        comment.setAssignedUserID(dto.getAssignedUserId());
        comment.setAssignedUser(dto.getAssignedUser());
        comment.setAssignedUserDisplayName(dto.getAssignedUserDisplayName());
        comment.setAssignedUserDivCode(dto.getAssignedUserDivCode());
        comment.setActionMessage(dto.getActionMessage() != null ? dto.getActionMessage() : defaultActionMessage);
        comment.setIsPublic(dto.getIsPublic() != null ? dto.getIsPublic() : YesNo.Y);
        comment.setIsUsersOnly(dto.getIsUsersOnly() != null ? dto.getIsUsersOnly() : YesNo.N);
        comment.setIsDivisionOnly(dto.getIsDivisionOnly() != null ? dto.getIsDivisionOnly() : YesNo.N);
        comment.setCurrentFacilityPaperStatus(dto.getCurrentFacilityPaperStatus() != null
                ? dto.getCurrentFacilityPaperStatus() : FPStatus.DRAFT);
        return commentRepository.save(comment);
    }
}
