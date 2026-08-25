package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum ApplicationFormStatus {
    DRAFT("Draft"),
    IN_PROGRESS("In Progress"),
    DECLINED("Declined"),
    RETURNED("Returned"),
    PAPER_CREATED("Paper created"),
    FORWARDED("Forwarded"),
    FORWARDED_TO_USER_GROUP("Forwarded"),
    RETURNED_TO_USER_GROUP("Returned"),
    FACILITY_PAPER("Facility Paper");

    private final String description;

    ApplicationFormStatus(String description) {
        this.description = description;
    }
}
