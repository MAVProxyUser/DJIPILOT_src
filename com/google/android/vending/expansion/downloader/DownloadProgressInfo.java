package com.google.android.vending.expansion.downloader;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class DownloadProgressInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public float mCurrentSpeed;
    public long mOverallProgress;
    public long mOverallTotal;
    public long mTimeRemaining;

    static {
    }

    public DownloadProgressInfo(long v, long v1, long v2, float f) {
    }

    public DownloadProgressInfo(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.google.android.vending.expansion.downloader.DownloadProgressInfo.1 implements Parcelable.Creator {
        public DownloadProgressInfo createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public DownloadProgressInfo[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

}

