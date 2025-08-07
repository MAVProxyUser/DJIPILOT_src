package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import java.util.regex.Pattern;

public class IdManager implements InstallIdProvider {
    public static final String DEFAULT_VERSION_NAME;
    private static final String FORWARD_SLASH_REGEX;
    private static final Pattern ID_PATTERN;
    static final String PREFKEY_ADVERTISING_ID;
    static final String PREFKEY_FIREBASE_IID;
    static final String PREFKEY_INSTALLATION_UUID;
    static final String PREFKEY_LEGACY_INSTALLATION_UUID;
    private final Context appContext;
    private final String appIdentifier;
    private String crashlyticsInstallId;
    private final FirebaseInstanceIdInternal firebaseInstallId;
    private final InstallerPackageNameProvider installerPackageNameProvider;

    static {
    }

    public IdManager(Context context0, String s, FirebaseInstanceIdInternal firebaseInstanceIdInternal0) {
    }

    private String createAndStoreIid(String s, SharedPreferences sharedPreferences0) {
    }

    private static String formatId(String s) {
    }

    public String getAppIdentifier() {
    }

    @Override  // com.google.firebase.crashlytics.internal.common.InstallIdProvider
    public String getCrashlyticsInstallId() {
    }

    public String getInstallerPackageName() {
    }

    public String getModelName() {
    }

    public String getOsBuildVersionString() {
    }

    public String getOsDisplayVersionString() {
    }

    private void migrateLegacyId(String s, String s1, SharedPreferences sharedPreferences0, SharedPreferences sharedPreferences1) {
    }

    private String removeForwardSlashesIn(String s) {
    }
}

