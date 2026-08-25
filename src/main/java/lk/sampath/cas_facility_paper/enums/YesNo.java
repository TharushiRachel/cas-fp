package lk.sampath.cas_facility_paper.enums;

import lombok.Getter;

@Getter
public enum YesNo {
    Y("Yes", true, 1),
    N("No", false, 0);

    private final String label;
    private final boolean value;
    private final int intValue;

    YesNo(String label, boolean value, int intValue) {
        this.label = label;
        this.value = value;
        this.intValue = intValue;
    }

    public static YesNo valueOf(Boolean boolVal) {
        if (boolVal == null) {
            return null;
        }
        return boolVal ? Y : N;
    }

}
