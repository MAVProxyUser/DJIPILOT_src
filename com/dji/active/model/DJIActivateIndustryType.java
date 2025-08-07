package com.dji.active.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIActivateIndustryType extends Enum {
    private static final DJIActivateIndustryType[] $VALUES;
    public static final enum DJIActivateIndustryType ENERGY_OIL_GAS;
    public static final enum DJIActivateIndustryType ENERGY_OTHER;
    public static final enum DJIActivateIndustryType ENERGY_POWER_LINE_INSPECTION;
    public static final enum DJIActivateIndustryType ENERGY_SOLAR_POWER;
    public static final enum DJIActivateIndustryType ENERGY_WIND_TURBINES;
    public static final enum DJIActivateIndustryType OTHER_AIRCRAFT_SERVICE_PROVIDER;
    public static final enum DJIActivateIndustryType OTHER_ECOSYSTEM;
    public static final enum DJIActivateIndustryType OTHER_EDUCATION;
    public static final enum DJIActivateIndustryType OTHER_MINING;
    public static final enum DJIActivateIndustryType OTHER_OTHER;
    public static final enum DJIActivateIndustryType OTHER_PLANT_PROTECTION;
    public static final enum DJIActivateIndustryType SAFETY_FIREFIGHTING;
    public static final enum DJIActivateIndustryType SAFETY_LAW_ENFORCEMENT;
    public static final enum DJIActivateIndustryType SAFETY_OTHER;
    public static final enum DJIActivateIndustryType SAFETY_RESCUE_SERVICES;
    public static final enum DJIActivateIndustryType SURVEYING_BASIC_MAPPING;
    public static final enum DJIActivateIndustryType SURVEYING_BUILDING_WORKS;
    public static final enum DJIActivateIndustryType SURVEYING_NATURAL_RESOURCES;
    public static final enum DJIActivateIndustryType SURVEYING_OTHER;
    public static final enum DJIActivateIndustryType SURVEYING_SPATIAL_PLANNING;
    public static final enum DJIActivateIndustryType UNKNOWN;
    private int mValue;

    static {
    }

    private DJIActivateIndustryType(String s, int v, int v1) {
    }

    public static int findSubTypePosition(int v) {
    }

    public static DJIActivateIndustryType[] getEnergyArray() {
    }

    public static DJIActivateIndustryType[] getOtherArray() {
    }

    public static DJIActivateIndustryType[] getPublicSafetyArray() {
        return new DJIActivateIndustryType[]{DJIActivateIndustryType.SAFETY_LAW_ENFORCEMENT, DJIActivateIndustryType.SAFETY_FIREFIGHTING, DJIActivateIndustryType.SAFETY_RESCUE_SERVICES, DJIActivateIndustryType.SAFETY_OTHER};
    }

    public static DJIActivateIndustryType[] getSurveyingArray() {
    }

    public int getValue() {
        return this.mValue;
    }

    public static boolean isEnergyType(int v) {
    }

    public static boolean isOtherType(int v) {
    }

    public static boolean isPublicSafetyType(int v) {
    }

    public static boolean isSubOtherType(int v) {
        return v == DJIActivateIndustryType.SAFETY_OTHER.getValue() || v == DJIActivateIndustryType.ENERGY_OTHER.getValue() || v == DJIActivateIndustryType.SURVEYING_OTHER.getValue() || v == DJIActivateIndustryType.OTHER_OTHER.getValue();
    }

    public static boolean isSurveyingType(int v) {
    }

    private static int subTypePosition(int v, int v1) {
    }

    public static DJIActivateIndustryType valueOf(String s) {
        return (DJIActivateIndustryType)Enum.valueOf(DJIActivateIndustryType.class, s);
    }

    public static DJIActivateIndustryType[] values() {
    }
}

