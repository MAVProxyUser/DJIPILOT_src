package com.google.zxing.client.result;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;

public final class CalendarParsedResult extends ParsedResult {
    private static final Pattern DATE_TIME;
    private static final Pattern RFC2445_DURATION;
    private static final long[] RFC2445_DURATION_FIELD_UNITS;
    private final String[] attendees;
    private final String description;
    private final long end;
    private final boolean endAllDay;
    private final double latitude;
    private final String location;
    private final double longitude;
    private final String organizer;
    private final long start;
    private final boolean startAllDay;
    private final String summary;

    static {
    }

    public CalendarParsedResult(String s, String s1, String s2, String s3, String s4, String s5, String[] arr_s, String s6, double f, double f1) {
    }

    private static String format(boolean z, long v) {
    }

    public String[] getAttendees() {
        return this.attendees;
    }

    public String getDescription() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public Date getEnd() {
    }

    public long getEndTimestamp() {
        return this.end;
    }

    public double getLatitude() {
    }

    public String getLocation() {
        return this.location;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getOrganizer() {
        return this.organizer;
    }

    public Date getStart() {
    }

    public long getStartTimestamp() {
    }

    public String getSummary() {
    }

    public boolean isEndAllDay() {
    }

    public boolean isStartAllDay() {
        return this.startAllDay;
    }

    private static long parseDate(String s) throws ParseException {
    }

    private static long parseDateTimeString(String s) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd\'T\'HHmmss", Locale.ENGLISH).parse(s).getTime();
    }

    private static long parseDurationMS(CharSequence charSequence0) {
    }
}

