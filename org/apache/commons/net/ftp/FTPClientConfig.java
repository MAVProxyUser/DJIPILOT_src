package org.apache.commons.net.ftp;

import java.text.DateFormatSymbols;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;

public class FTPClientConfig {
    private static final Map LANGUAGE_CODE_MAP;
    public static final String SYST_AS400;
    public static final String SYST_L8;
    public static final String SYST_MACOS_PETER;
    public static final String SYST_MVS;
    public static final String SYST_NETWARE;
    public static final String SYST_NT;
    public static final String SYST_OS2;
    public static final String SYST_OS400;
    public static final String SYST_UNIX;
    public static final String SYST_UNIX_TRIM_LEADING;
    public static final String SYST_VMS;
    private String defaultDateFormatStr;
    private boolean lenientFutureDates;
    private String recentDateFormatStr;
    private boolean saveUnparseableEntries;
    private String serverLanguageCode;
    private final String serverSystemKey;
    private String serverTimeZoneId;
    private String shortMonthNames;

    static {
    }

    public FTPClientConfig() {
    }

    public FTPClientConfig(String s) {
    }

    public FTPClientConfig(String s, String s1, String s2) {
        this(s);
        this.defaultDateFormatStr = s1;
        this.recentDateFormatStr = s2;
    }

    public FTPClientConfig(String s, String s1, String s2, String s3, String s4, String s5) {
    }

    public FTPClientConfig(String s, String s1, String s2, String s3, String s4, String s5, boolean z, boolean z1) {
    }

    FTPClientConfig(String s, FTPClientConfig fTPClientConfig0) {
        this.defaultDateFormatStr = null;
        this.recentDateFormatStr = null;
        this.lenientFutureDates = true;
        this.serverLanguageCode = null;
        this.shortMonthNames = null;
        this.serverTimeZoneId = null;
        this.saveUnparseableEntries = false;
        this.serverSystemKey = s;
        this.defaultDateFormatStr = fTPClientConfig0.defaultDateFormatStr;
        this.lenientFutureDates = fTPClientConfig0.lenientFutureDates;
        this.recentDateFormatStr = fTPClientConfig0.recentDateFormatStr;
        this.saveUnparseableEntries = fTPClientConfig0.saveUnparseableEntries;
        this.serverLanguageCode = fTPClientConfig0.serverLanguageCode;
        this.serverTimeZoneId = fTPClientConfig0.serverTimeZoneId;
        this.shortMonthNames = fTPClientConfig0.shortMonthNames;
    }

    public FTPClientConfig(FTPClientConfig fTPClientConfig0) {
    }

    public static DateFormatSymbols getDateFormatSymbols(String s) {
        String[] arr_s = FTPClientConfig.splitShortMonthString(s);
        DateFormatSymbols dateFormatSymbols0 = new DateFormatSymbols(Locale.US);
        dateFormatSymbols0.setShortMonths(arr_s);
        return dateFormatSymbols0;
    }

    public String getDefaultDateFormatStr() {
    }

    public String getRecentDateFormatStr() {
    }

    public String getServerLanguageCode() {
    }

    public String getServerSystemKey() {
        return this.serverSystemKey;
    }

    public String getServerTimeZoneId() {
        return this.serverTimeZoneId;
    }

    public String getShortMonthNames() {
    }

    public static Collection getSupportedLanguageCodes() {
    }

    public boolean getUnparseableEntries() {
    }

    public boolean isLenientFutureDates() {
    }

    public static DateFormatSymbols lookupDateFormatSymbols(String s) {
    }

    public void setDefaultDateFormatStr(String s) {
        this.defaultDateFormatStr = s;
    }

    public void setLenientFutureDates(boolean z) {
    }

    public void setRecentDateFormatStr(String s) {
    }

    public void setServerLanguageCode(String s) {
    }

    public void setServerTimeZoneId(String s) {
    }

    public void setShortMonthNames(String s) {
    }

    public void setUnparseableEntries(boolean z) {
    }

    private static String[] splitShortMonthString(String s) {
    }
}

