package lk.sampath.cas_facility_paper.entity.facilitypaper.facility;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.entity.common.UserTrackableEntity;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Table(name = "T_FACILITY_VITAL_INFO")
@Data
@EqualsAndHashCode(callSuper = false)
public class FacilityVitalInfoData extends UserTrackableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_FACILITY_VITAL_INFO")
    @SequenceGenerator(name = "SEQ_T_FACILITY_VITAL_INFO", sequenceName = "SEQ_T_FACILITY_VITAL_INFO", allocationSize = 1)
    @Column(name = "FACILITY_VITAL_INFO_ID")
    private Integer facilityVitalInfoDataID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FACILITY_ID")
    @ToString.Exclude
    private Facility facility;

    @Column(name = "CFT_VITAL_INFO_ID")
    private Integer cftVitalInfoID;

    @Column(name = "VITAL_INFO_NAME")
    private String vitalInfoName;

    @Column(name = "VITAL_INFO_DATA")
    private String vitalInfoData;

    @Enumerated(EnumType.STRING)
    @Column(name = "MANDATORY")
    private YesNo mandatory;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
