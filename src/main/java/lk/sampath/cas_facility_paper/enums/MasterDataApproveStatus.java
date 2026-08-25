package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum MasterDataApproveStatus {
    DRAFT("Draft"),
    PENDING("Pending"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
    PENDING_RMV("Remove Pending");

    private final String description;

    MasterDataApproveStatus(String description) {
        this.description = description;
    }
}
