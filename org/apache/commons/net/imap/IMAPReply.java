package org.apache.commons.net.imap;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.net.MalformedServerReplyException;

public final class IMAPReply {
    public static final int BAD;
    public static final int CONT;
    private static final String IMAP_BAD;
    private static final String IMAP_CONTINUATION_PREFIX;
    private static final String IMAP_NO;
    private static final String IMAP_OK;
    private static final String IMAP_UNTAGGED_PREFIX;
    private static final Pattern LITERAL_PATTERN;
    public static final int NO;
    public static final int OK;
    public static final int PARTIAL;
    private static final Pattern TAGGED_PATTERN;
    private static final String TAGGED_RESPONSE;
    private static final Pattern UNTAGGED_PATTERN;
    private static final String UNTAGGED_RESPONSE;

    static {
        IMAPReply.TAGGED_PATTERN = Pattern.compile("^\\w+ (\\S+).*");
        IMAPReply.UNTAGGED_PATTERN = Pattern.compile("^\\* (\\S+).*");
        IMAPReply.LITERAL_PATTERN = Pattern.compile("\\{(\\d+)\\}$");
    }

    public static int getReplyCode(String s) throws IOException {
    }

    private static int getReplyCode(String s, Pattern pattern0) throws IOException {
        if(IMAPReply.isContinuation(s)) {
            return 3;
        }
        Matcher matcher0 = pattern0.matcher(s);
        if(matcher0.matches()) {
            String s1 = matcher0.group(1);
            if(s1.equals("OK")) {
                return 0;
            }
            if(s1.equals("BAD")) {
                return 2;
            }
            if(s1.equals("NO")) {
                return 1;
            }
        }
        throw new MalformedServerReplyException("Received unexpected IMAP protocol response from server: \'" + s + "\'.");
    }

    public static int getUntaggedReplyCode(String s) throws IOException {
    }

    public static boolean isContinuation(int v) {
    }

    public static boolean isContinuation(String s) {
    }

    public static boolean isSuccess(int v) {
        return v == 0;
    }

    public static boolean isUntagged(String s) {
        return s.startsWith("* ");
    }

    public static int literalCount(String s) {
    }
}

