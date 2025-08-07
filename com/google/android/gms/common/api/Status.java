package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender.SendIntentException;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {
    public static final Parcelable.Creator CREATOR;
    public static final Status RESULT_CANCELED;
    public static final Status RESULT_DEAD_CLIENT;
    public static final Status RESULT_INTERNAL_ERROR;
    public static final Status RESULT_INTERRUPTED;
    public static final Status RESULT_SUCCESS;
    public static final Status RESULT_TIMEOUT;
    private static final Status zzar;
    private final int zzg;
    private final int zzh;
    private final PendingIntent zzi;
    private final String zzj;

    static {
    }

    public Status(int v) {
    }

    Status(int v, int v1, String s, PendingIntent pendingIntent0) {
    }

    public Status(int v, String s) {
    }

    public Status(int v, String s, PendingIntent pendingIntent0) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final PendingIntent getResolution() {
    }

    @Override  // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this;
    }

    public final int getStatusCode() {
    }

    public final String getStatusMessage() {
    }

    public final boolean hasResolution() {
    }

    @Override
    public final int hashCode() {
    }

    public final boolean isCanceled() {
    }

    public final boolean isInterrupted() {
    }

    public final boolean isSuccess() {
    }

    public final void startResolutionForResult(Activity activity0, int v) throws IntentSender.SendIntentException {
    }

    @Override
    public final String toString() {
        return Objects.toStringHelper(this).add("statusCode", this.zzg()).add("resolution", this.zzi).toString();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    public final String zzg() {
    }
}

