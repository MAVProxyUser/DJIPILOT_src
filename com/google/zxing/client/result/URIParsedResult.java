package com.google.zxing.client.result;

import java.util.regex.Pattern;

public final class URIParsedResult extends ParsedResult {
    private static final Pattern USER_IN_HOST;
    private final String title;
    private final String uri;

    static {
    }

    public URIParsedResult(String s, String s1) {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder stringBuilder0 = new StringBuilder(30);
        URIParsedResult.maybeAppend(this.title, stringBuilder0);
        URIParsedResult.maybeAppend(this.uri, stringBuilder0);
        return stringBuilder0.toString();
    }

    public String getTitle() {
    }

    public String getURI() {
    }

    private static boolean isColonFollowedByPortNumber(String s, int v) {
    }

    public boolean isPossiblyMaliciousURI() {
        return URIParsedResult.USER_IN_HOST.matcher(this.uri).find();
    }

    private static String massageURI(String s) {
    }
}

