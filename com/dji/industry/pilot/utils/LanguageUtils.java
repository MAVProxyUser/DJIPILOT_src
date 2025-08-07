package com.dji.industry.pilot.utils;

import java.util.Locale;

public class LanguageUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Language extends Enum {
        public static final enum Language CN;
        public static final enum Language DE;
        public static final enum Language EN;
        public static final enum Language FR;
        public static final enum Language JA;
        public static final enum Language KO;
        public static final enum Language TW;
        private static final Language[] gEA;
        private final int mValue;

        static {
        }

        private Language(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static Language find(int v) {
            Language languageUtils$Language0 = Language.EN;
            for(int v1 = 0; v1 < Language.values().length; ++v1) {
                if(Language.values()[v1]._equals(v)) {
                    return Language.values()[v1];
                }
            }
            return languageUtils$Language0;
        }

        public int value() {
        }

        public static Language valueOf(String s) {
        }

        public static Language[] values() {
        }
    }

    public static Language bNU() {
    }

    public static Locale bNa() {
    }
}

