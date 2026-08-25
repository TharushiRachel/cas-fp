package lk.sampath.cas_facility_paper.entity.facilitypaper.facility;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.common.UserTrackableEntity;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "T_FACILITY_DOCUMENT")
@Data
@EqualsAndHashCode(callSuper = false)
public class FacilityDocument extends UserTrackableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FACILITY_DOCUMENT")
    @SequenceGenerator(name = "SEQ_T_FACILITY_DOCUMENT", sequenceName = "SEQ_T_FACILITY_DOCUMENT", allocationSize = 1)
    @Column(name = "FACILITY_DOCUMENT_ID")
    private Integer facilityDocumentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_ID")
    @ToString.Exclude
    private Facility facility;

    @Column(name = "CFT_SUPPORTING_DOC_ID")
    private Integer cftSupportDocID;

    @Enumerated(EnumType.STRING)
    @Column(name = "MANDATORY")
    private YesNo mandatory;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;

    @Column(name = "REMARK")
    private String remark;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
