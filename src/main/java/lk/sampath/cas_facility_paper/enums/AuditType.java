package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum AuditType {
    FACILITY_PAPER("Facility Paper");

    private final String description;

    AuditType(String description) {
        this.description = description;
    }
}
