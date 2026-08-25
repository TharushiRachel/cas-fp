package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum WebAuditSubCategory {
    FACILITY_PAPER_ADD("Add Facility Paper"),
    FACILITY_PAPER_EDIT("Edit Facility Paper"),
    REPLICATE_FACILITY_PAPER("Replicate Facility Paper");

    private final String description;

    WebAuditSubCategory(String description) {
        this.description = description;
    }
}
