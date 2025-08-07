package com.mapzen.android.lost.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender.SendIntentException;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapzen.android.lost.internal.DialogDisplayer;

public class Status implements Parcelable, Result {
    public static final int CANCELLED;
    public static final Parcelable.Creator CREATOR;
    public static final int INTERNAL_ERROR;
    public static final int INTERRUPTED;
    public static final int RESOLUTION_REQUIRED;
    public static final int SETTINGS_CHANGE_UNAVAILABLE;
    public static final int SUCCESS;
    public static final int TIMEOUT;
    private final PendingIntent ird;
    private final DialogDisplayer ire;
    private final int statusCode;
    private final String statusMessage;

    static {
        Status.CREATOR = new Parcelable.Creator() {
            public Status[] Cw(int v) {
            }

            public Status Illllllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public Status(int v) {
    }

    public Status(int v, DialogDisplayer dialogDisplayer0) {
    }

    public Status(int v, DialogDisplayer dialogDisplayer0, PendingIntent pendingIntent0) {
    }

    protected Status(Parcel parcel0) {
    }

    @Override  // com.mapzen.android.lost.api.Result
    public Status cBT() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public PendingIntent getResolution() {
        return this.ird;
    }

    public int getStatusCode() {
    }

    public String getStatusMessage() {
    }

    public boolean hasResolution() {
    }

    public boolean isCanceled() {
    }

    public boolean isInterrupted() {
    }

    public boolean isSuccess() {
    }

    public void startResolutionForResult(Activity activity0, int v) throws IntentSender.SendIntentException {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

