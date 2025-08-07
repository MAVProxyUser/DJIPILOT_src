package org.apache.commons.net.imap;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class IMAPCommand extends Enum {
    private static final IMAPCommand[] $VALUES;
    public static final enum IMAPCommand APPEND;
    public static final enum IMAPCommand AUTHENTICATE;
    public static final enum IMAPCommand CAPABILITY;
    public static final enum IMAPCommand CHECK;
    public static final enum IMAPCommand CLOSE;
    public static final enum IMAPCommand COPY;
    public static final enum IMAPCommand CREATE;
    public static final enum IMAPCommand DELETE;
    public static final enum IMAPCommand EXAMINE;
    public static final enum IMAPCommand EXPUNGE;
    public static final enum IMAPCommand FETCH;
    public static final enum IMAPCommand LIST;
    public static final enum IMAPCommand LOGIN;
    public static final enum IMAPCommand LOGOUT;
    public static final enum IMAPCommand LSUB;
    public static final enum IMAPCommand NOOP;
    public static final enum IMAPCommand RENAME;
    public static final enum IMAPCommand SEARCH;
    public static final enum IMAPCommand SELECT;
    public static final enum IMAPCommand STARTTLS;
    public static final enum IMAPCommand STATUS;
    public static final enum IMAPCommand STORE;
    public static final enum IMAPCommand SUBSCRIBE;
    public static final enum IMAPCommand UID;
    public static final enum IMAPCommand UNSUBSCRIBE;
    public static final enum IMAPCommand XOAUTH;
    private final String imapCommand;
    private final int maxParamCount;
    private final int minParamCount;

    static {
    }

    private IMAPCommand(String s, int v) {
        this(s, v, null);
    }

    private IMAPCommand(String s, int v, int v1) {
    }

    private IMAPCommand(String s, int v, int v1, int v2) {
    }

    private IMAPCommand(String s, int v, String s1) {
        this(s, v, s1, 0);
    }

    private IMAPCommand(String s, int v, String s1, int v1) {
        this(s, v, s1, v1, v1);
    }

    private IMAPCommand(String s, int v, String s1, int v1, int v2) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static final String getCommand(IMAPCommand iMAPCommand0) {
    }

    public String getIMAPCommand() {
    }

    public static IMAPCommand valueOf(String s) {
    }

    public static IMAPCommand[] values() {
    }
}

