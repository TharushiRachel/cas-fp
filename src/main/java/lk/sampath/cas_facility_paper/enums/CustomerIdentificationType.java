package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum CustomerIdentificationType {
    OLD_NIC("Old National Identity Card"),
    NEW_NIC("New National Identity Card"),
    NIC("National Identity Card"),
    BRC("Business Registration Certificate"),
    PP("Pass Port"),
    DL("Driving License"),
    OTHER("Other");

    private final String description;

    CustomerIdentificationType(String description) {
        this.description = description;
    }
}
