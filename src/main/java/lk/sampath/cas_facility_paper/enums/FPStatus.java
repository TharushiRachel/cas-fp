package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum FPStatus {

    DRAFT("Draft"),
    IN_PROGRESS("In Progress"),
    PENDING("Pending"),
    REJECTED("Rejected"),
    APPROVED("Approved"),
    REMOVED("Removed"),
    CANCEL("Returned"),
    RECOMMENDED("Recommended"),
    COMMENTED("Commented"),
    SUBMITTED("Submitted"),
    DECLINED("Declined");

    private final String status;

    FPStatus(String status) {
        this.status = status;
    }

}
