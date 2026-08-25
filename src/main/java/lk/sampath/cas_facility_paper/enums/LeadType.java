package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum LeadType {
    INTERNAL("Internal"),
    EXTERNAL("External");

    private final String value;

    LeadType(String value) {
        this.value = value;
    }

}
