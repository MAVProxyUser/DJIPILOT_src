package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender.SendIntentException;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class ConnectionResult extends AbstractSafeParcelable {
    public static final int API_UNAVAILABLE;
    public static final int CANCELED;
    public static final Parcelable.Creator CREATOR;
    public static final int DEVELOPER_ERROR;
    public static final int DRIVE_EXTERNAL_STORAGE_REQUIRED;
    public static final int INTERNAL_ERROR;
    public static final int INTERRUPTED;
    public static final int INVALID_ACCOUNT;
    public static final int LICENSE_CHECK_FAILED;
    public static final int NETWORK_ERROR;
    public static final int RESOLUTION_REQUIRED;
    public static final int RESTRICTED_PROFILE;
    public static final ConnectionResult RESULT_SUCCESS;
    public static final int SERVICE_DISABLED;
    public static final int SERVICE_INVALID;
    public static final int SERVICE_MISSING;
    public static final int SERVICE_MISSING_PERMISSION;
    public static final int SERVICE_UPDATING;
    public static final int SERVICE_VERSION_UPDATE_REQUIRED;
    public static final int SIGN_IN_FAILED;
    public static final int SIGN_IN_REQUIRED;
    public static final int SUCCESS;
    public static final int TIMEOUT;
    public static final int UNKNOWN;
    private final int zzg;
    private final int zzh;
    private final PendingIntent zzi;
    private final String zzj;

    static {
    }

    public ConnectionResult(int v) {
    }

    ConnectionResult(int v, int v1, PendingIntent pendingIntent0, String s) {
    }

    public ConnectionResult(int v, PendingIntent pendingIntent0) {
    }

    public ConnectionResult(int v, PendingIntent pendingIntent0, String s) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final int getErrorCode() {
        return this.zzh;
    }

    public final String getErrorMessage() {
    }

    public final PendingIntent getResolution() {
    }

    public final boolean hasResolution() {
    }

    @Override
    public final int hashCode() {
    }

    public final boolean isSuccess() {
    }

    public final void startResolutionForResult(Activity activity0, int v) throws IntentSender.SendIntentException {
    }

    @Override
    public final String toString() {
        return Objects.toStringHelper(this).add("statusCode", ConnectionResult.zza(this.zzh)).add("resolution", this.zzi).add("message", this.zzj).toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    static String zza(int v) {
    }
}

