package com.mapzen.android.lost.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.IntentSender.SendIntentException;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class SettingsDialogDisplayer implements Parcelable, DialogDisplayer {
    public static final Parcelable.Creator CREATOR;
    private static final String isJ;

    static {
        SettingsDialogDisplayer.CREATOR = new Parcelable.Creator() {
            public SettingsDialogDisplayer[] CB(int v) {
                return new SettingsDialogDisplayer[v];
            }

            public SettingsDialogDisplayer Illllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public SettingsDialogDisplayer() {
    }

    protected SettingsDialogDisplayer(Parcel parcel0) {
    }

    @Override  // com.mapzen.android.lost.internal.DialogDisplayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, int v, PendingIntent pendingIntent0) {

        class com.mapzen.android.lost.internal.SettingsDialogDisplayer.2 implements DialogInterface.OnClickListener {
            final PendingIntent isK;
            final SettingsDialogDisplayer isL;
            final Activity val$activity;
            final int val$requestCode;

            com.mapzen.android.lost.internal.SettingsDialogDisplayer.2(SettingsDialogDisplayer settingsDialogDisplayer0, Activity activity0, PendingIntent pendingIntent0, int v) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                try {
                    IntentSender intentSender0 = this.isK.getIntentSender();
                    this.val$activity.startIntentSenderForResult(intentSender0, this.val$requestCode, null, 0, 0, 0);
                }
                catch(IntentSender.SendIntentException intentSender$SendIntentException0) {
                    intentSender$SendIntentException0.printStackTrace();
                }
            }
        }

    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

