package lk.sampath.cas_facility_paper.entity.master;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.MasterDataApproveStatus;
import lombok.Data;

@Entity
@Table(name = "T_UPC_TEMPLATE")
@Data
public class UpcTemplate {

    @Id
    @Column(name = "UPC_TEMPLATE_ID")
    private Integer upcTemplateID;

    @Column(name = "TEMPLATE_NAME")
    private String templateName;

    @Enumerated(EnumType.STRING)
    @Column(name = "APPROVE_STATUS")
    private MasterDataApproveStatus approveStatus;
}
