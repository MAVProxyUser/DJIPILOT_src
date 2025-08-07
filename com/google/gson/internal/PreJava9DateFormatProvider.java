package com.google.gson.internal;

import java.text.DateFormat;

public class PreJava9DateFormatProvider {
    private static String getDateFormatPattern(int v) {
    }

    private static String getDatePartOfDateTimePattern(int v) {
        switch(v) {
            case 0: {
                return "EEEE, MMMM d, yyyy";
            }
            case 1: {
                return "MMMM d, yyyy";
            }
            case 2: {
                return "MMM d, yyyy";
            }
            case 3: {
                return "M/d/yy";
            }
            default: {
                throw new IllegalArgumentException("Unknown DateFormat style: " + v);
            }
        }
    }

    private static String getTimePartOfDateTimePattern(int v) {
    }

    public static DateFormat getUSDateFormat(int v) {
    }

    public static DateFormat getUSDateTimeFormat(int v, int v1) {
    }
}

