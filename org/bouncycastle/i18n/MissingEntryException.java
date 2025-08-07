package org.bouncycastle.i18n;

import java.util.Locale;

public class MissingEntryException extends RuntimeException {
    private String debugMsg;
    protected final String key;
    protected final ClassLoader loader;
    protected final Locale locale;
    protected final String resource;

    public MissingEntryException(String s, String s1, String s2, Locale locale0, ClassLoader classLoader0) {
    }

    public MissingEntryException(String s, Throwable throwable0, String s1, String s2, Locale locale0, ClassLoader classLoader0) {
    }

    public ClassLoader getClassLoader() {
        return this.loader;
    }

    public String getDebugMsg() {
    }

    public String getKey() {
    }

    public Locale getLocale() {
    }

    public String getResource() {
        return this.resource;
    }
}

