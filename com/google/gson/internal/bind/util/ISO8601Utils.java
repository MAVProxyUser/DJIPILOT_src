package com.google.gson.internal.bind.util;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class ISO8601Utils {
    private static final TimeZone TIMEZONE_UTC;
    private static final String UTC_ID;

    static {
    }

    private static boolean checkOffset(String s, int v, char c) {
    }

    public static String format(Date date0) {
    }

    public static String format(Date date0, boolean z) {
    }

    public static String format(Date date0, boolean z, TimeZone timeZone0) {
    }

    private static int indexOfNonDigit(String s, int v) {
    }

    private static void padInt(StringBuilder stringBuilder0, int v, int v1) {
        String s = Integer.toString(v);
        for(int v2 = v1 - s.length(); v2 > 0; --v2) {
            stringBuilder0.append('0');
        }
        stringBuilder0.append(s);
    }

    public static Date parse(String s, ParsePosition parsePosition0) throws ParseException {
        int v17;
        TimeZone timeZone0;
        int v15;
        int v14;
        int v9;
        int v8;
        int v7;
        try {
            int v = parsePosition0.getIndex();
            int v1 = v + 4;
            int v2 = ISO8601Utils.parseInt(s, v, v1);
            if(ISO8601Utils.checkOffset(s, v1, '-')) {
                ++v1;
            }
            int v3 = v1 + 2;
            int v4 = ISO8601Utils.parseInt(s, v1, v3);
            if(ISO8601Utils.checkOffset(s, v3, '-')) {
                ++v3;
            }
            int v5 = ISO8601Utils.parseInt(s, v3, v3 + 2);
            boolean z = ISO8601Utils.checkOffset(s, v3 + 2, 'T');
            if(!z && s.length() <= v3 + 2) {
                GregorianCalendar gregorianCalendar0 = new GregorianCalendar(v2, v4 - 1, v5);
                parsePosition0.setIndex(v3 + 2);
                return gregorianCalendar0.getTime();
            }
            if(z) {
                int v6 = v3 + 5;
                v7 = ISO8601Utils.parseInt(s, v3 + 3, v6);
                if(ISO8601Utils.checkOffset(s, v6, ':')) {
                    ++v6;
                }
                v8 = v6 + 2;
                v9 = ISO8601Utils.parseInt(s, v6, v8);
                if(ISO8601Utils.checkOffset(s, v8, ':')) {
                    ++v8;
                }
                if(s.length() <= v8) {
                    goto label_49;
                }
                switch(s.charAt(v8)) {
                    case 43: 
                    case 45: 
                    case 90: {
                        goto label_49;
                    }
                }
                int v10 = ISO8601Utils.parseInt(s, v8, v8 + 2);
                if(v10 > 59 && v10 < 0x3F) {
                    v10 = 59;
                }
                if(ISO8601Utils.checkOffset(s, v8 + 2, '.')) {
                    int v11 = ISO8601Utils.indexOfNonDigit(s, v8 + 4);
                    int v12 = Math.min(v11, v8 + 6);
                    int v13 = ISO8601Utils.parseInt(s, v8 + 3, v12);
                    switch(v12 - (v8 + 3)) {
                        case 1: {
                            v13 *= 100;
                            break;
                        }
                        case 2: {
                            v13 *= 10;
                        }
                    }
                    v14 = v13;
                    v15 = v10;
                    v8 = v11;
                    goto label_51;
                }
                v15 = v10;
                v8 += 2;
                goto label_50;
            }
            else {
                v8 = v3 + 2;
                v7 = 0;
                v9 = 0;
            label_49:
                v15 = 0;
            label_50:
                v14 = 0;
            }
        label_51:
            if(s.length() > v8) {
                int v16 = s.charAt(v8);
                if(v16 == 90) {
                    timeZone0 = ISO8601Utils.TIMEZONE_UTC;
                    v17 = v8 + 1;
                }
                else {
                    switch(v16) {
                        case 43: 
                        case 45: {
                            goto label_59;
                        }
                    }
                    throw new IndexOutOfBoundsException("Invalid time zone indicator \'" + ((char)v16) + "\'");
                label_59:
                    String s1 = s.substring(v8);
                    s1 = s1.length() >= 5 ? s.substring(v8) : s1 + "00";
                    v17 = v8 + s1.length();
                    if(!"+0000".equals(s1) && !"+00:00".equals(s1)) {
                        TimeZone timeZone1 = TimeZone.getTimeZone(("GMT" + s1));
                        String s2 = timeZone1.getID();
                        if(!s2.equals("GMT" + s1) && !s2.replace(":", "").equals("GMT" + s1)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + ("GMT" + s1) + " given, resolves to " + timeZone1.getID());
                        }
                        timeZone0 = timeZone1;
                        goto label_70;
                    }
                    timeZone0 = ISO8601Utils.TIMEZONE_UTC;
                }
            label_70:
                GregorianCalendar gregorianCalendar1 = new GregorianCalendar(timeZone0);
                gregorianCalendar1.setLenient(false);
                gregorianCalendar1.set(1, v2);
                gregorianCalendar1.set(2, v4 - 1);
                gregorianCalendar1.set(5, v5);
                gregorianCalendar1.set(11, v7);
                gregorianCalendar1.set(12, v9);
                gregorianCalendar1.set(13, v15);
                gregorianCalendar1.set(14, v14);
                parsePosition0.setIndex(v17);
                return gregorianCalendar1.getTime();
            }
            throw new IllegalArgumentException("No time zone indicator");
        }
        catch(IllegalArgumentException | NumberFormatException | IndexOutOfBoundsException indexOutOfBoundsException0) {
            String s3 = indexOutOfBoundsException0.getMessage();
            ParseException parseException0 = new ParseException("Failed to parse date [" + (s == null ? null : '\"' + s + '\"') + "]: " + (s3 != null && !s3.isEmpty() ? indexOutOfBoundsException0.getMessage() : "(" + indexOutOfBoundsException0.getClass().getName() + ")"), parsePosition0.getIndex());
            parseException0.initCause(indexOutOfBoundsException0);
            throw parseException0;
        }
    }

    private static int parseInt(String s, int v, int v1) throws NumberFormatException {
    }
}

