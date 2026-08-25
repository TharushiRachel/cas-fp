package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_FACILITY_VITAL_INFO")
@Data
public class AfFacilityVitalInfoData {

    @Id
    @Column(name = "FACILITY_VITAL_INFO_ID")
    private Integer facilityVitalInfoDataID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_FACILITY_ID")
    @ToString.Exclude
    private AfFacility afFacility;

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
