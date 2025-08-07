package com.dji.industry.pilot.utils;

import java.util.Locale;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SupportLanguages extends Enum {
    public static final enum SupportLanguages LANGUAGES_DEUTSCH;
    public static final enum SupportLanguages LANGUAGES_ENGLISH;
    public static final enum SupportLanguages LANGUAGES_FRENCH;
    public static final enum SupportLanguages LANGUAGES_JAPANESE;
    public static final enum SupportLanguages LANGUAGES_KOREAN;
    public static final enum SupportLanguages LANGUAGES_RUSSIAN;
    public static final enum SupportLanguages LANGUAGES_SIMPLIFIED_CHINESE;
    public static final enum SupportLanguages LANGUAGES_SPANISH;
    public static final enum SupportLanguages LANGUAGES_SYSTEM;
    public static final enum SupportLanguages LANGUAGES_TURKISH;
    private static final SupportLanguages[] gFc;
    private final Locale locale;
    private final int strRes;

    static {
    }

    private SupportLanguages(String s, int v, int v1, Locale locale0) {
    }

    public final Locale get() {
    }

    public final int getStrRes() {
    }

    public static SupportLanguages valueOf(String s) {
    }

    public static SupportLanguages[] values() {
    }
}

