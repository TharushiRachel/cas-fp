package lk.sampath.cas_facility_paper.service.helper;

import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperAssignmentDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperExposureDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperGroupExposureDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperMarginDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperReviewDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperRoaDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperSettingsDTO;
import lk.sampath.cas_facility_paper.dto.FacilityPaper.FacilityPaperStatusDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperAssignment;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperExposure;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperGroupExposure;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperMargin;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperReview;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperRoa;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperSettings;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaperStatus;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperAssignmentRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperExposureRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperGroupExposureRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperMarginRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperReviewRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperRoaRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperSettingsRepository;
import lk.sampath.cas_facility_paper.repository.FacilityPaper.FacilityPaperStatusRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class FacilityPaperDraftHelper {

    private final FacilityPaperAssignmentRepository facilityPaperAssignmentRepository;
    private final FacilityPaperExposureRepository facilityPaperExposureRepository;
    private final FacilityPaperGroupExposureRepository facilityPaperGroupExposureRepository;
    private final FacilityPaperMarginRepository facilityPaperMarginRepository;
    private final FacilityPaperRoaRepository facilityPaperRoaRepository;
    private final FacilityPaperSettingsRepository facilityPaperSettingsRepository;
    private final FacilityPaperReviewRepository facilityPaperReviewRepository;
    private final FacilityPaperStatusRepository facilityPaperStatusRepository;

    public FacilityPaperDraftHelper(
            FacilityPaperAssignmentRepository facilityPaperAssignmentRepository,
            FacilityPaperExposureRepository facilityPaperExposureRepository,
            FacilityPaperGroupExposureRepository facilityPaperGroupExposureRepository,
            FacilityPaperMarginRepository facilityPaperMarginRepository,
            FacilityPaperRoaRepository facilityPaperRoaRepository,
            FacilityPaperSettingsRepository facilityPaperSettingsRepository,
            FacilityPaperReviewRepository facilityPaperReviewRepository,
            FacilityPaperStatusRepository facilityPaperStatusRepository) {
        this.facilityPaperAssignmentRepository = facilityPaperAssignmentRepository;
        this.facilityPaperExposureRepository = facilityPaperExposureRepository;
        this.facilityPaperGroupExposureRepository = facilityPaperGroupExposureRepository;
        this.facilityPaperMarginRepository = facilityPaperMarginRepository;
        this.facilityPaperRoaRepository = facilityPaperRoaRepository;
        this.facilityPaperSettingsRepository = facilityPaperSettingsRepository;
        this.facilityPaperReviewRepository = facilityPaperReviewRepository;
        this.facilityPaperStatusRepository = facilityPaperStatusRepository;
    }

    public void saveChildren(FacilityPaper facilityPaper, FacilityPaperDTO facilityPaperDTO) {

        log.info("START : saveChildren - FacilityPaperChildHelper | FacilityPaperID : {}, FacilityPaperDTO : {}", facilityPaper.getFacilityPaperID(), facilityPaperDTO);
        if (facilityPaperDTO == null) {
            return;
        }

        saveAssignment(facilityPaper, facilityPaperDTO.getAssignment());
        saveExposure(facilityPaper, facilityPaperDTO.getExposure());
        saveGroupExposure(facilityPaper, facilityPaperDTO.getGroupExposure());
        saveMargin(facilityPaper, facilityPaperDTO.getMargin());
        saveRoa(facilityPaper, facilityPaperDTO.getRoa());
        saveSettings(facilityPaper, facilityPaperDTO.getSettings());
        saveReview(facilityPaper, facilityPaperDTO.getReview());
        saveStatus(facilityPaper, facilityPaperDTO.getStatus());

        log.info("END : saveChildren - FacilityPaperChildHelper | FacilityPaperID : {}, FacilityPaperDTO : {}", facilityPaper.getFacilityPaperID(), facilityPaperDTO);
    }


    private void saveAssignment(FacilityPaper facilityPaper, FacilityPaperAssignmentDTO dto) {

        log.info("START : saveAssignment - FacilityPaperChildHelper | FacilityPaperID : {}, AssignmentDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperAssignment entity = facilityPaperAssignmentRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperAssignment());

        entity.setFacilityPaper(facilityPaper);
        entity.setCurrentAssignUser(dto.getCurrentAssignUser());
        entity.setCurrentAssignUserID(dto.getCurrentAssignUserId());
        entity.setCurrentAssignAdUserId(dto.getCurrentAssignAdUserId());
        entity.setAssignUserDisplayName(dto.getAssignUserDisplayName());
        entity.setAssignUserUpmId(dto.getAssignUserUpmId());
        entity.setAssignUserUpmGroupCode(dto.getAssignUserUpmGroupCode());
        entity.setAssignDepartmentCode(dto.getAssignDepartmentCode());
        entity.setCurrentAssignUserDivCode(dto.getCurrentAssignUserDivCode());
        entity.setCreatedUserBranchCode(dto.getCreatedUserBranchCode());
        entity.setCreatedUserDisplayName(dto.getCreatedUserDisplayName());

        FacilityPaperAssignment saved = facilityPaperAssignmentRepository.save(entity);
        dto.setAssignmentId(saved.getAssignmentId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());

        log.info("END : saveAssignment - FacilityPaperChildHelper | FacilityPaperID : {}, AssignmentDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveExposure(FacilityPaper facilityPaper, FacilityPaperExposureDTO dto) {

        log.info("START : saveExposure - FacilityPaperChildHelper | FacilityPaperID : {}, ExposureDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperExposure entity = facilityPaperExposureRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperExposure());

        entity.setFacilityPaper(facilityPaper);
        entity.setTotalDirectExposureExisting(dto.getTotalDirectExposureExisting());
        entity.setTotalDirectExposurePrevious(dto.getTotalDirectExposurePrevious());
        entity.setTotalDirectExposureNew(dto.getTotalDirectExposureNew());
        entity.setTotalIndirectExposureExisting(dto.getTotalIndirectExposureExisting());
        entity.setTotalIndirectExposurePrevious(dto.getTotalIndirectExposurePrevious());
        entity.setTotalIndirectExposureNew(dto.getTotalIndirectExposureNew());
        entity.setTotalExposureExisting(dto.getTotalExposureExisting());
        entity.setTotalExposurePrevious(dto.getTotalExposurePrevious());
        entity.setTotalExposureNew(dto.getTotalExposureNew());
        entity.setNetTotalExposureExisting(dto.getNetTotalExposureExisting());
        entity.setNetTotalExposurePrevious(dto.getNetTotalExposurePrevious());
        entity.setNetTotalExposureNew(dto.getNetTotalExposureNew());
        entity.setOutstandingDate(dto.getOutstandingDate());

        FacilityPaperExposure saved = facilityPaperExposureRepository.save(entity);
        dto.setExposureId(saved.getExposureId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());

        log.info("END : saveExposure - FacilityPaperChildHelper | FacilityPaperID : {}, ExposureDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveGroupExposure(FacilityPaper facilityPaper, FacilityPaperGroupExposureDTO dto) {
        log.info("START : saveGroupExposure - FacilityPaperChildHelper | FacilityPaperID : {}, GroupExposureDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperGroupExposure entity = facilityPaperGroupExposureRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperGroupExposure());

        entity.setFacilityPaper(facilityPaper);
        entity.setAddTotalExpToGroupExp(dto.getAddTotalExpToGroupExp());
        entity.setGrpTotalDirectExposureExis(dto.getGrpTotalDirectExposureExis());
        entity.setGrpTotalDirectExposurePre(dto.getGrpTotalDirectExposurePre());
        entity.setGrpTotalDirectExposureNew(dto.getGrpTotalDirectExposureNew());
        entity.setGrpTotalIndirExposureExis(dto.getGrpTotalIndirExposureExis());
        entity.setGrpTotalIndirExposurePre(dto.getGrpTotalIndirExposurePre());
        entity.setGrpTotalIndirExposureNew(dto.getGrpTotalIndirExposureNew());
        entity.setGrpTotalExposureExis(dto.getGrpTotalExposureExis());
        entity.setGrpTotalExposurePre(dto.getGrpTotalExposurePre());
        entity.setGrpTotalExposureNew(dto.getGrpTotalExposureNew());
        entity.setGrpNetTotalExposureExis(dto.getGrpNetTotalExposureExis());
        entity.setGrpNetTotalExposurePre(dto.getGrpNetTotalExposurePre());
        entity.setGrpNetTotalExposureNew(dto.getGrpNetTotalExposureNew());

        FacilityPaperGroupExposure saved = facilityPaperGroupExposureRepository.save(entity);
        dto.setGroupExposureId(saved.getGroupExposureId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());

        log.info("END : saveGroupExposure - FacilityPaperChildHelper | FacilityPaperID : {}, GroupExposureDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveMargin(FacilityPaper facilityPaper, FacilityPaperMarginDTO dto) {
        log.info("START : saveMargin - FacilityPaperChildHelper | FacilityPaperID : {}, MarginDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperMargin entity = facilityPaperMarginRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperMargin());

        entity.setFacilityPaper(facilityPaper);
        entity.setExisCashMargin(dto.getExisCashMargin());
        entity.setOutCashMargin(dto.getOutCashMargin());
        entity.setProCashMargin(dto.getProCashMargin());
        entity.setGrpExisCashMargin(dto.getGrpExisCashMargin());
        entity.setGrpOutCashMargin(dto.getGrpOutCashMargin());
        entity.setGrpProCashMargin(dto.getGrpProCashMargin());

        FacilityPaperMargin saved = facilityPaperMarginRepository.save(entity);
        dto.setMarginId(saved.getMarginId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());
        log.info("END : saveMargin - FacilityPaperChildHelper | FacilityPaperID : {}, MarginDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveRoa(FacilityPaper facilityPaper, FacilityPaperRoaDTO dto) {
        log.info("START : saveRoa - FacilityPaperChildHelper | FacilityPaperID : {}, RoaDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperRoa entity = facilityPaperRoaRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperRoa());

        entity.setFacilityPaper(facilityPaper);
        entity.setRoaPercentageExisting(dto.getRoaPercentageExisting());
        entity.setRoaPercentageProposed(dto.getRoaPercentageProposed());

        FacilityPaperRoa saved = facilityPaperRoaRepository.save(entity);
        dto.setRoaId(saved.getRoaId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());
        log.info("END : saveRoa - FacilityPaperChildHelper | FacilityPaperID : {}, RoaDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveSettings(FacilityPaper facilityPaper, FacilityPaperSettingsDTO dto) {
        log.info("START : saveSettings - FacilityPaperChildHelper | FacilityPaperID : {}, SettingsDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperSettings entity = facilityPaperSettingsRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperSettings());

        entity.setFacilityPaper(facilityPaper);
        entity.setIsCooperate(dto.getIsCooperate());
        entity.setIsCommittee(dto.getIsCommittee());
        entity.setIsFinancialYear(dto.getIsFinancialYear());
        entity.setIsBccCreated(dto.getIsBccCreated());
        entity.setBccCreatedUserDisplayName(dto.getBccCreatedUserDisplayName());
        entity.setIsEsgPaper(dto.getIsEsgPaper());
        entity.setIsEsgApproved(dto.getIsEsgApproved());
        entity.setApprovedEsgScore(dto.getApprovedEsgScore());

        FacilityPaperSettings saved = facilityPaperSettingsRepository.save(entity);
        dto.setSettingId(saved.getSettingId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());
        log.info("END : saveSettings - FacilityPaperChildHelper | FacilityPaperID : {}, SettingsDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveReview(FacilityPaper facilityPaper, FacilityPaperReviewDTO dto) {
        log.info("START : saveReview - FacilityPaperChildHelper | FacilityPaperID : {}, ReviewDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperReview entity = facilityPaperReviewRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperReview());

        entity.setFacilityPaper(facilityPaper);
        entity.setReviewUserId(dto.getReviewUserId());
        entity.setReviewUserName(dto.getReviewUserName());
        entity.setReviewUserDisplayName(dto.getReviewUserDisplayName());
        entity.setPaperReviewStatus(dto.getPaperReviewStatus());

        log.info("Saving FacilityPaperReview entity: {}", entity);
        FacilityPaperReview saved = facilityPaperReviewRepository.save(entity);
        dto.setReviewId(saved.getReviewId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());
        log.info("END : saveReview - FacilityPaperChildHelper | FacilityPaperID : {}, ReviewDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    private void saveStatus(FacilityPaper facilityPaper, FacilityPaperStatusDTO dto) {
        log.info("START : saveStatus - FacilityPaperChildHelper | FacilityPaperID : {}, StatusDTO : {}", facilityPaper.getFacilityPaperID(), dto);
        if (dto == null) {
            return;
        }
        FacilityPaperStatus entity = facilityPaperStatusRepository
                .findByFacilityPaper_FacilityPaperID(facilityPaper.getFacilityPaperID())
                .orElse(new FacilityPaperStatus());

        entity.setFacilityPaper(facilityPaper);
        entity.setCurrentFacilityPaperStatus(dto.getCurrentFacilityPaperStatus());
        entity.setCurrentAuthorityLevel(dto.getCurrentAuthorityLevel());
        entity.setFpApprovingAuthorityLevel(dto.getFpApprovingAuthorityLevel());
        entity.setCurrentCycle(dto.getCurrentCycle());
        entity.setInProgressDate(dto.getInProgressDate());
        entity.setApprovedDate(dto.getApprovedDate());
        entity.setCanceledDate(dto.getCanceledDate());
        entity.setRejectedDate(dto.getRejectedDate());

        FacilityPaperStatus saved = facilityPaperStatusRepository.save(entity);
        dto.setStatusId(saved.getStatusId());
        dto.setFacilityPaperId(facilityPaper.getFacilityPaperID());
        dto.setCurrentFacilityPaperStatus(saved.getCurrentFacilityPaperStatus());
        log.info("END : saveStatus - FacilityPaperChildHelper | FacilityPaperID : {}, StatusDTO : {}", facilityPaper.getFacilityPaperID(), dto);
    }

    /** Casting to child dto start
    private FacilityPaperAssignmentDTO toAssignmentDTO(FacilityPaper saved) {
        return facilityPaperAssignmentRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> entity != null ? new FacilityPaperAssignmentDTO(entity, saved.getFacilityPaperID()) : null)
                .orElse(null);
    }

    private FacilityPaperExposureDTO toExposureDTO(FacilityPaper saved) {
        return facilityPaperExposureRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperExposureDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }

    private FacilityPaperGroupExposureDTO toGroupExposureDTO(FacilityPaper saved) {
        return facilityPaperGroupExposureRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperGroupExposureDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }

    private FacilityPaperMarginDTO toMarginDTO(FacilityPaper saved) {
        return facilityPaperMarginRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperMarginDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }

    private FacilityPaperRoaDTO toRoaDTO(FacilityPaper saved) {
        return facilityPaperRoaRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperRoaDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }

    private FacilityPaperSettingsDTO toSettingsDTO(FacilityPaper saved) {
        return facilityPaperSettingsRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperSettingsDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }

    private FacilityPaperReviewDTO toReviewDTO(FacilityPaper saved) {
        return facilityPaperReviewRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperReviewDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }

    private FacilityPaperStatusDTO toStatusDTO(FacilityPaper saved) {
        return facilityPaperStatusRepository.findByFacilityPaper_FacilityPaperID(saved.getFacilityPaperID())
                .map(entity -> new FacilityPaperStatusDTO(entity, saved.getFacilityPaperID()))
                .orElse(null);
    }
     ***/
}
