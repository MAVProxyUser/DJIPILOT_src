package com.amazonaws.regions;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Regions extends Enum {
    private static final Regions[] $VALUES;
    public static final enum Regions AP_EAST_1;
    public static final enum Regions AP_NORTHEAST_1;
    public static final enum Regions AP_NORTHEAST_2;
    public static final enum Regions AP_SOUTHEAST_1;
    public static final enum Regions AP_SOUTHEAST_2;
    public static final enum Regions AP_SOUTH_1;
    public static final enum Regions CA_CENTRAL_1;
    public static final enum Regions CN_NORTHWEST_1;
    public static final enum Regions CN_NORTH_1;
    public static final Regions DEFAULT_REGION;
    public static final enum Regions EU_CENTRAL_1;
    public static final enum Regions EU_NORTH_1;
    public static final enum Regions EU_WEST_1;
    public static final enum Regions EU_WEST_2;
    public static final enum Regions EU_WEST_3;
    public static final enum Regions GovCloud;
    public static final enum Regions ME_SOUTH_1;
    public static final enum Regions SA_EAST_1;
    public static final enum Regions US_EAST_1;
    public static final enum Regions US_EAST_2;
    public static final enum Regions US_GOV_EAST_1;
    public static final enum Regions US_WEST_1;
    public static final enum Regions US_WEST_2;
    private final String name;

    static {
    }

    private Regions(String s, int v, String s1) {
    }

    public static Regions fromName(String s) {
    }

    public String getName() {
    }

    public static Regions valueOf(String s) {
        return (Regions)Enum.valueOf(Regions.class, s);
    }

    public static Regions[] values() {
    }
}

