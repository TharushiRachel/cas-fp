package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum CourtesyTitles {

    MR("Mr"),
    MRS("Mrs"),
    MS("Ms"),
    DR("Dr");

    private final String title;

    CourtesyTitles(String title) {
        this.title = title;
    }

}
