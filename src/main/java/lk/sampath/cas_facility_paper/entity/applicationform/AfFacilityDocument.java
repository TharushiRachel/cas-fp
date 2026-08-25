package lk.sampath.cas_facility_paper.entity.applicationform;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.Status;
import lk.sampath.cas_facility_paper.enums.YesNo;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "T_AF_FACILITY_DOCUMENT")
@Data
public class AfFacilityDocument {

    @Id
    @Column(name = "AF_FACILITY_DOCUMENT_ID")
    private Integer afFacilityDocumentID;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AF_FACILITY_ID")
    @ToString.Exclude
    private AfFacility afFacility;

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
