package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.ApplicationFormStatus;
import lk.sampath.cas_facility_paper.enums.BasicInformationType;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "T_AF_APPLICATION_FORM")
@Data
public class ApplicationForm {

    @Id
    @Column(name = "APPLICATION_FORM_ID")
    private Integer applicationFormID;

    @Column(name = "AF_REF_NUMBER")
    private String afRefNumber;

    @Column(name = "BRANCH_CODE")
    private String branchCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "FORM_TYPE")
    private BasicInformationType formType;

    @Column(name = "LEAD_ID")
    private Integer leadID;

    @Enumerated(EnumType.STRING)
    @Column(name = "CURRENT_APP_FORM_STATUS")
    private ApplicationFormStatus currentApplicationFormStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ESG_PAPER")
    private YesNo isESGPaper;

    @Enumerated(EnumType.STRING)
    @Column(name = "IS_ESG_APPROVED")
    private YesNo isESGApproved;

    @Column(name = "APPROVED_ESG_SCORE")
    private String approvedESGScore;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "applicationForm")
    @ToString.Exclude
    private Set<AfBasicInformation> basicInformationSet = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "applicationForm")
    @ToString.Exclude
    private Set<AfFacility> afFacilities = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "applicationForm", cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<AfStatusHistory> afStatusHistorySet = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "applicationForm", cascade = CascadeType.ALL)
    @ToString.Exclude
    private Set<AfComment> afCommentSet = new HashSet<>();

    public List<AfBasicInformation> getOrderedBasicInformation() {
        if (basicInformationSet == null) {
            this.basicInformationSet = new HashSet<>();
        }
        List<AfBasicInformation> ordered = new ArrayList<>(basicInformationSet);
        ordered.sort(Comparator.comparing(AfBasicInformation::getBasicInformationID, Comparator.nullsLast(Integer::compareTo)));
        return ordered;
    }

    public List<AfFacility> getParentAfFacilitiesFirst() {
        if (afFacilities == null) {
            this.afFacilities = new HashSet<>();
        }
        List<AfFacility> ordered = new ArrayList<>(afFacilities);
        ordered.sort(Comparator.comparing(AfFacility::getFacilityID, Comparator.nullsLast(Integer::compareTo)));
        return ordered;
    }

    public void addAfComment(AfComment afComment) {
        if (afCommentSet == null) {
            this.afCommentSet = new HashSet<>();
        }
        afComment.setApplicationForm(this);
        this.afCommentSet.add(afComment);
    }

    public void addAfStatusHistory(AfStatusHistory afStatusHistory) {
        if (afStatusHistorySet == null) {
            this.afStatusHistorySet = new HashSet<>();
        }
        afStatusHistory.setApplicationForm(this);
        this.afStatusHistorySet.add(afStatusHistory);
    }

    public List<AfBasicInformation> getActiveBasicInformation() {
        return getOrderedBasicInformation().stream()
                .filter(info -> info.getStatus() == Status.ACT)
                .toList();
    }
}
