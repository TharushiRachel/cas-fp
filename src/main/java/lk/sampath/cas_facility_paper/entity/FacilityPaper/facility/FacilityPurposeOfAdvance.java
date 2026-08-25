package lk.sampath.cas_facility_paper.entity.facilitypaper.facility;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.common.UserTrackableEntity;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "T_FACILITY_PURPOSE_OF_ADVANCE")
@Data
@EqualsAndHashCode(callSuper = false)
public class FacilityPurposeOfAdvance extends UserTrackableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_F_PURPOSE_OF_ADVANCE")
    @SequenceGenerator(name = "SEQ_T_F_PURPOSE_OF_ADVANCE", sequenceName = "SEQ_T_F_PURPOSE_OF_ADVANCE", allocationSize = 1)
    @Column(name = "FACILITY_PURPOSE_OF_ADVANCE_ID")
    private Integer facilityPurposeOfAdvanceID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_ID")
    @ToString.Exclude
    private Facility facility;

    @Column(name = "PURPOSE_OF_ADVANCE")
    private String purposeOfAdvance;

    @Column(name = "REF_CODE")
    private String referenceCode;

    @Column(name = "REF_DESC")
    private String referenceDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
