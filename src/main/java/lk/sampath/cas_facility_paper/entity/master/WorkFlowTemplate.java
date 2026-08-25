package lk.sampath.cas_facility_paper.entity.master;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.MasterDataApproveStatus;
import lk.sampath.cas_facility_paper.enums.Status;
import lombok.Data;

@Entity
@Table(name = "T_WORK_FLOW_TEMPLATE")
@Data
public class WorkFlowTemplate {

    @Id
    @Column(name = "WORK_FLOW_TEMPLATE_ID")
    private Integer workFlowTemplateID;

    @Column(name = "WORK_FLOW_TEMPLATE_NAME")
    private String workFlowTemplateName;

    @Column(name = "CODE")
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private Status status;

    @Enumerated(EnumType.STRING)
    @Column(name = "APPROVE_STATUS")
    private MasterDataApproveStatus approveStatus;
}
