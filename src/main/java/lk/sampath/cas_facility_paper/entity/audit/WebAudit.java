package lk.sampath.cas_facility_paper.entity.audit;

import jakarta.persistence.*;
import lk.sampath.cas_facility_paper.enums.AuditType;
import lk.sampath.cas_facility_paper.enums.WebAuditMainCategory;
import lk.sampath.cas_facility_paper.enums.WebAuditSubCategory;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "T_WEB_AUDIT")
@Data
public class WebAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_T_WEB_AUDIT")
    @SequenceGenerator(name = "SEQ_T_WEB_AUDIT", sequenceName = "SEQ_T_WEB_AUDIT", allocationSize = 1)
    @Column(name = "WEB_AUDIT_ID")
    private Integer webAuditID;

    @Enumerated(EnumType.STRING)
    @Column(name = "AUDIT_TYPE")
    private AuditType auditType;

    @Column(name = "AUDIT_TYPE_ID")
    private Integer auditTypeID;

    @Enumerated(EnumType.STRING)
    @Column(name = "AUDIT_MAIN_CATEGORY")
    private WebAuditMainCategory webAuditMainCategory;

    @Enumerated(EnumType.STRING)
    @Column(name = "AUDIT_SUB_CATEGORY")
    private WebAuditSubCategory webAuditSubCategory;

    @Column(name = "PREVIOUS_CONTENT")
    private String previousContent;

    @Column(name = "UPDATED_CONTENT")
    private String updateContent;

    @Column(name = "AUDITED_DATE_TIME")
    private LocalDateTime auditedDateTime;

    @Column(name = "USER_ID")
    private Long userID;

    @Column(name = "USER_NAME")
    private String userName;
}
