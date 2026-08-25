package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum PaperReviewStatus {

    ACTION_REQUIRED("Action Required"),
    SAVED("Saved"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
    REPLIED("Replied");

    private final String type;

    PaperReviewStatus(String type) {
        this.type = type;
    }

}
