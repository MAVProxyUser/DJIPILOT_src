package org.apache.commons.net.ftp.parser;

import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import org.apache.commons.net.ftp.Configurable;
import org.apache.commons.net.ftp.FTPClientConfig;

public class FTPTimestampParserImpl implements Configurable, FTPTimestampParser {
    private static final int[] CALENDAR_UNITS;
    private SimpleDateFormat defaultDateFormat;
    private int defaultDateSmallestUnitIndex;
    private boolean lenientFutureDates;
    private SimpleDateFormat recentDateFormat;
    private int recentDateSmallestUnitIndex;

    static {
        FTPTimestampParserImpl.CALENDAR_UNITS = new int[]{14, 13, 12, 11, 5, 2, 1};
    }

    @Override  // org.apache.commons.net.ftp.Configurable
    public void configure(FTPClientConfig fTPClientConfig0) {
        DateFormatSymbols dateFormatSymbols0;
        String s = fTPClientConfig0.getServerLanguageCode();
        String s1 = fTPClientConfig0.getShortMonthNames();
        if(s1 == null) {
            dateFormatSymbols0 = s == null ? FTPClientConfig.lookupDateFormatSymbols("en") : FTPClientConfig.lookupDateFormatSymbols(s);
        }
        else {
            dateFormatSymbols0 = FTPClientConfig.getDateFormatSymbols(s1);
        }
        this.setRecentDateFormat(fTPClientConfig0.getRecentDateFormatStr(), dateFormatSymbols0);
        String s2 = fTPClientConfig0.getDefaultDateFormatStr();
        if(s2 != null) {
            this.setDefaultDateFormat(s2, dateFormatSymbols0);
            this.setServerTimeZone(fTPClientConfig0.getServerTimeZoneId());
            this.lenientFutureDates = fTPClientConfig0.isLenientFutureDates();
            return;
        }
        throw new IllegalArgumentException("defaultFormatString cannot be null");
    }

    public SimpleDateFormat getDefaultDateFormat() {
    }

    public String getDefaultDateFormatString() {
    }

    private static int getEntry(SimpleDateFormat simpleDateFormat0) {
    }

    public SimpleDateFormat getRecentDateFormat() {
    }

    public String getRecentDateFormatString() {
        return this.recentDateFormat.toPattern();
    }

    public TimeZone getServerTimeZone() {
    }

    public String[] getShortMonths() {
    }

    private static int indexOf(int v) {
        for(int v1 = 0; true; ++v1) {
            int[] arr_v = FTPTimestampParserImpl.CALENDAR_UNITS;
            if(v1 >= arr_v.length) {
                return 0;
            }
            if(v == arr_v[v1]) {
                return v1;
            }
        }
        return 0;
    }

    boolean isLenientFutureDates() {
    }

    @Override  // org.apache.commons.net.ftp.parser.FTPTimestampParser
    public Calendar parseTimestamp(String s) throws ParseException {
    }

    public Calendar parseTimestamp(String s, Calendar calendar0) throws ParseException {
    }

    private void setDefaultDateFormat(String s, DateFormatSymbols dateFormatSymbols0) {
    }

    void setLenientFutureDates(boolean z) {
    }

    private static void setPrecision(int v, Calendar calendar0) {
    }

    private void setRecentDateFormat(String s, DateFormatSymbols dateFormatSymbols0) {
    }

    private void setServerTimeZone(String s) {
    }
}

