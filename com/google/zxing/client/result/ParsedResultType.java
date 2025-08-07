package com.google.zxing.client.result;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ParsedResultType extends Enum {
    private static final ParsedResultType[] $VALUES;
    public static final enum ParsedResultType ADDRESSBOOK;
    public static final enum ParsedResultType CALENDAR;
    public static final enum ParsedResultType EMAIL_ADDRESS;
    public static final enum ParsedResultType GEO;
    public static final enum ParsedResultType ISBN;
    public static final enum ParsedResultType PRODUCT;
    public static final enum ParsedResultType SMS;
    public static final enum ParsedResultType TEL;
    public static final enum ParsedResultType TEXT;
    public static final enum ParsedResultType URI;
    public static final enum ParsedResultType VIN;
    public static final enum ParsedResultType WIFI;

    static {
        ParsedResultType.ADDRESSBOOK = new ParsedResultType("ADDRESSBOOK", 0);
        ParsedResultType.EMAIL_ADDRESS = new ParsedResultType("EMAIL_ADDRESS", 1);
        ParsedResultType.PRODUCT = new ParsedResultType("PRODUCT", 2);
        ParsedResultType.URI = new ParsedResultType("URI", 3);
        ParsedResultType.TEXT = new ParsedResultType("TEXT", 4);
        ParsedResultType.GEO = new ParsedResultType("GEO", 5);
        ParsedResultType.TEL = new ParsedResultType("TEL", 6);
        ParsedResultType.SMS = new ParsedResultType("SMS", 7);
        ParsedResultType.CALENDAR = new ParsedResultType("CALENDAR", 8);
        ParsedResultType.WIFI = new ParsedResultType("WIFI", 9);
        ParsedResultType.ISBN = new ParsedResultType("ISBN", 10);
        ParsedResultType.VIN = new ParsedResultType("VIN", 11);
        ParsedResultType.$VALUES = new ParsedResultType[]{ParsedResultType.ADDRESSBOOK, ParsedResultType.EMAIL_ADDRESS, ParsedResultType.PRODUCT, ParsedResultType.URI, ParsedResultType.TEXT, ParsedResultType.GEO, ParsedResultType.TEL, ParsedResultType.SMS, ParsedResultType.CALENDAR, ParsedResultType.WIFI, ParsedResultType.ISBN, ParsedResultType.VIN};
    }

    private ParsedResultType(String s, int v) {
    }

    public static ParsedResultType valueOf(String s) {
    }

    public static ParsedResultType[] values() {
    }
}

