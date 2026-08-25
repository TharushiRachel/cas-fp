package lk.sampath.cas_facility_paper.dto.FacilityPaper;

import lk.sampath.cas_facility_paper.dto.customer.CasCustomerDTO;
import lk.sampath.cas_facility_paper.dto.facility.FacilityDTO;
import lk.sampath.cas_facility_paper.entity.FacilityPaper.FacilityPaper;
import lk.sampath.cas_facility_paper.enums.BasicInformationType;
import lk.sampath.cas_facility_paper.enums.LeadType;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class FacilityPaperDTO {

    private Integer facilityPaperId;
    private String fpRefNumber;
    private String facilityPaperNumber;
    private Integer upcTemplateId;
    private Integer workflowTemplateId;
    private Integer leadId;
    private String leadRefNumber;
    private LeadType leadType;
    private Integer applicationFormId;
    private BasicInformationType applicationFormType;
    private String applicationFormRefNumber;
    private String branchCode;
    private Long version;
    private String dasCaseId;
    private String bankAccountId;

    private List<CasCustomerDTO> casCustomerDTOList = new ArrayList<>();
    private List<FacilityDTO> facilityDTOList = new ArrayList<>();
    private List<FacilityPaperCommentDTO> fpCommentDTOList = new ArrayList<>();

    private FacilityPaperAssignmentDTO assignment;
    private FacilityPaperExposureDTO exposure;
    private FacilityPaperGroupExposureDTO groupExposure;
    private FacilityPaperMarginDTO margin;
    private FacilityPaperRoaDTO roa;
    private FacilityPaperSettingsDTO settings;
    private FacilityPaperReviewDTO review;
    private FacilityPaperStatusDTO status;

    public FacilityPaperDTO() {
    }

    public FacilityPaperDTO(FacilityPaper entity) {
        this.facilityPaperId = entity.getFacilityPaperID();
        this.fpRefNumber = entity.getFpRefNumber();
        this.facilityPaperNumber = entity.getFacilityPaperNumber();
        this.upcTemplateId = entity.getUpcTemplateID();
        this.workflowTemplateId = entity.getWorkFlowTemplateID();
        this.leadId = entity.getLeadID();
        this.leadRefNumber = entity.getLeadRefNumber();
        this.leadType = entity.getLeadType();
        this.applicationFormId = entity.getApplicationFormID();
        this.applicationFormType = entity.getApplicationFormType();
        this.applicationFormRefNumber = entity.getApplicationFormRefNumber();
        this.branchCode = entity.getBranchCode();
        this.version = entity.getVersion();
        this.dasCaseId = entity.getDasCaseID();
        this.bankAccountId = entity.getBankAccountID();

        this.assignment = new FacilityPaperAssignmentDTO(entity.getAssignment(), facilityPaperId);
        this.exposure = new FacilityPaperExposureDTO(entity.getExposure(), facilityPaperId);
        this.groupExposure = new FacilityPaperGroupExposureDTO(entity.getGroupExposure(), facilityPaperId);
        this.margin = new FacilityPaperMarginDTO(entity.getMargin(), facilityPaperId);
        this.roa = new FacilityPaperRoaDTO(entity.getRoa(), facilityPaperId);
        this.settings = new FacilityPaperSettingsDTO(entity.getSettings(), facilityPaperId);
        this.review = new FacilityPaperReviewDTO(entity.getReview(), facilityPaperId);
        this.status = new FacilityPaperStatusDTO(entity.getStatus(), facilityPaperId);
    }
}
