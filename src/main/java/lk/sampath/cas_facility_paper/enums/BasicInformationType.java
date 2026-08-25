package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum BasicInformationType {

    PERSONAL("Personal"),
    BUSINESS("Business"),
    CORPORATE("Corporate");

    private final String type;

    BasicInformationType(String type) {
        this.type = type;
    }

}
