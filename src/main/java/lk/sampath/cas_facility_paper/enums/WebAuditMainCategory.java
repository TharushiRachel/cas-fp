package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum WebAuditMainCategory {
    FACILITY_PAPER("Facility Paper");

    private final String description;

    WebAuditMainCategory(String description) {
        this.description = description;
    }
}
