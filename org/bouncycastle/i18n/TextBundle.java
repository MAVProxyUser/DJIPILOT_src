package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class TextBundle extends LocalizedMessage {
    public static final String TEXT_ENTRY;

    public TextBundle(String s, String s1) throws NullPointerException {
        super(s, s1);
    }

    public TextBundle(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
    }

    public TextBundle(String s, String s1, String s2, Object[] arr_object) throws NullPointerException, UnsupportedEncodingException {
    }

    public TextBundle(String s, String s1, Object[] arr_object) throws NullPointerException {
        super(s, s1, arr_object);
    }

    public String getText(Locale locale0) throws MissingEntryException {
    }

    public String getText(Locale locale0, TimeZone timeZone0) throws MissingEntryException {
    }
}

