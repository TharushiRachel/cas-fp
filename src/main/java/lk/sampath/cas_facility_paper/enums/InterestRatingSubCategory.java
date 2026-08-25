package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum InterestRatingSubCategory {
    EFFECTIVE("EFFECTIVE"),
    REDUCING("REDUCING"),
    FLAT("FLAT"),
    OTHER("OTHER");

    private final String description;

    InterestRatingSubCategory(String description) {
        this.description = description;
    }
}
