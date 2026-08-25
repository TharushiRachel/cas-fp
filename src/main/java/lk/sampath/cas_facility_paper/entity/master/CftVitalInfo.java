package lk.sampath.cas_facility_paper.entity.master;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_CFT_VITAL_INFO")
@Data
public class CftVitalInfo {

    @Id
    @Column(name = "CFT_VITAL_INFO_ID")
    private Integer cftVitalInfoID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CREDIT_FACILITY_TEMPLATE_ID")
    @ToString.Exclude
    private CreditFacilityTemplate creditFacilityTemplate;

    @Column(name = "VITAL_INFO_NAME")
    private String vitalInfoName;

    @Enumerated(EnumType.STRING)
    @Column(name = "MANDATORY")
    private YesNo mandatory;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;
}
