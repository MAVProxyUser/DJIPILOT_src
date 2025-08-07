package com.google.firebase.crashlytics.internal.settings;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class SettingsCacheBehavior extends Enum {
    private static final SettingsCacheBehavior[] $VALUES;
    public static final enum SettingsCacheBehavior IGNORE_CACHE_EXPIRATION;
    public static final enum SettingsCacheBehavior SKIP_CACHE_LOOKUP;
    public static final enum SettingsCacheBehavior USE_CACHE;

    static {
    }

    private SettingsCacheBehavior(String s, int v) {
    }

    public static SettingsCacheBehavior valueOf(String s) {
        return (SettingsCacheBehavior)Enum.valueOf(SettingsCacheBehavior.class, s);
    }

    public static SettingsCacheBehavior[] values() {
    }
}

