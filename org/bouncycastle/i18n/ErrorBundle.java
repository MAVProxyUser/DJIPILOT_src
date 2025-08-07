package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class ErrorBundle extends MessageBundle {
    public static final String DETAIL_ENTRY;
    public static final String SUMMARY_ENTRY;

    public ErrorBundle(String s, String s1) throws NullPointerException {
    }

    public ErrorBundle(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
    }

    public ErrorBundle(String s, String s1, String s2, Object[] arr_object) throws NullPointerException, UnsupportedEncodingException {
    }

    public ErrorBundle(String s, String s1, Object[] arr_object) throws NullPointerException {
    }

    public String getDetail(Locale locale0) throws MissingEntryException {
    }

    public String getDetail(Locale locale0, TimeZone timeZone0) throws MissingEntryException {
    }

    public String getSummary(Locale locale0) throws MissingEntryException {
    }

    public String getSummary(Locale locale0, TimeZone timeZone0) throws MissingEntryException {
        return this.getEntry("summary", locale0, timeZone0);
    }
}

