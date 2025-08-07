package com.google.firebase.crashlytics.internal.common;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserMetadata {
    static final int MAX_ATTRIBUTES;
    static final int MAX_ATTRIBUTE_SIZE;
    private final ConcurrentHashMap attributes;
    private String userId;

    public Map getCustomKeys() {
    }

    public String getUserId() {
    }

    private static String sanitizeAttribute(String s) {
    }

    public void setCustomKey(String s, String s1) {
    }

    public void setUserId(String s) {
    }
}

