package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class MessageBundle extends TextBundle {
    public static final String TITLE_ENTRY;

    public MessageBundle(String s, String s1) throws NullPointerException {
    }

    public MessageBundle(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
    }

    public MessageBundle(String s, String s1, String s2, Object[] arr_object) throws NullPointerException, UnsupportedEncodingException {
        super(s, s1, s2, arr_object);
    }

    public MessageBundle(String s, String s1, Object[] arr_object) throws NullPointerException {
    }

    public String getTitle(Locale locale0) throws MissingEntryException {
    }

    public String getTitle(Locale locale0, TimeZone timeZone0) throws MissingEntryException {
    }
}

