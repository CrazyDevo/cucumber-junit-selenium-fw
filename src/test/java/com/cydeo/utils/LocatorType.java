package com.cydeo.utils;

public enum LocatorType {
    ID,
    NAME,
    XPATH,
    CSS,
    CLASS_NAME,
    TAG_NAME,
    LINK_TEXT,
    PARTIAL_LINK_TEXT;

    public static LocatorType fromString(String type) {
        return LocatorType.valueOf(type.toUpperCase());
    }
}