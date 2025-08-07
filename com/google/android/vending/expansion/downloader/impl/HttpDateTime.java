package com.google.android.vending.expansion.downloader.impl;

import java.util.regex.Pattern;

public final class HttpDateTime {
    static class TimeOfDay {
        int hour;
        int minute;
        int second;

        TimeOfDay(int v, int v1, int v2) {
        }
    }

    private static final Pattern HTTP_DATE_ANSIC_PATTERN;
    private static final String HTTP_DATE_ANSIC_REGEXP;
    private static final Pattern HTTP_DATE_RFC_PATTERN;
    private static final String HTTP_DATE_RFC_REGEXP;

    static {
    }

    private static int getDate(String s) {
    }

    private static int getMonth(String s) {
        switch(Character.toLowerCase(s.charAt(0)) + Character.toLowerCase(s.charAt(1)) + Character.toLowerCase(s.charAt(2)) - 291) {
            case 9: {
                return 11;
            }
            case 10: {
                return 1;
            }
            case 22: {
                return 0;
            }
            case 26: {
                return 7;
            }
            case 29: {
                return 2;
            }
            case 0x20: {
                return 3;
            }
            case 35: {
                return 9;
            }
            case 36: {
                return 4;
            }
            case 37: {
                return 8;
            }
            case 40: {
                return 6;
            }
            case 42: {
                return 5;
            }
            case 0x30: {
                return 10;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
    }

    private static TimeOfDay getTime(String s) {
    }

    private static int getYear(String s) {
        switch(s.length()) {
            case 2: {
                int v = (s.charAt(0) - 0x30) * 10 + (s.charAt(1) - 0x30);
                return v < 70 ? v + 2000 : v + 1900;
            }
            case 3: {
                return (s.charAt(0) - 0x30) * 100 + (s.charAt(1) - 0x30) * 10 + (s.charAt(2) - 0x30) + 1900;
            }
            case 4: {
                return (s.charAt(0) - 0x30) * 1000 + (s.charAt(1) - 0x30) * 100 + (s.charAt(2) - 0x30) * 10 + (s.charAt(3) - 0x30);
            }
            default: {
                return 1970;
            }
        }
    }

    public static long parse(String s) throws IllegalArgumentException {
    }
}

