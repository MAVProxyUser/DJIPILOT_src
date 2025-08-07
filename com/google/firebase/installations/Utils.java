package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import java.util.concurrent.TimeUnit;

class Utils {
    public static final long AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;

    static {
        Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS = TimeUnit.HOURS.toSeconds(1L);
    }

    public long currentTimeInSecs() {
        return TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
    }

    public boolean isAuthTokenExpired(PersistedInstallationEntry persistedInstallationEntry0) {
        return TextUtils.isEmpty(persistedInstallationEntry0.getAuthToken()) ? true : persistedInstallationEntry0.getTokenCreationEpochInSecs() + persistedInstallationEntry0.getExpiresInSecs() < this.currentTimeInSecs() + Utils.AUTH_TOKEN_EXPIRATION_BUFFER_IN_SECS;
    }
}

