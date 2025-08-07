package com.dji.industry.pilot.view;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.appcompat.app.AlertDialog;

public class AppSettingsDialog implements DialogInterface.OnClickListener, Parcelable {
    public static class Builder {
        private String gGs;
        private int gGv;
        private Object gGw;
        private DialogInterface.OnClickListener gGx;
        private String gGy;
        private String gGz;
        private Context mContext;
        private String mTitle;

        public Builder(Activity activity0) {
        }

        public Builder(Activity activity0, String s) {
        }

        public Builder(Fragment fragment0) {
        }

        public Builder(Fragment fragment0, String s) {
        }

        public Builder(androidx.fragment.app.Fragment fragment0) {
        }

        @Deprecated
        public Builder(androidx.fragment.app.Fragment fragment0, String s) {
            this.gGv = -1;
            this.gGw = fragment0;
            this.mContext = fragment0.getContext();
            this.gGs = s;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        }

        public AppSettingsDialog bPd() {
        }

        public Builder mc(String s) {
        }

        public Builder md(String s) {
            this.gGs = s;
            return this;
        }

        public Builder me(String s) {
        }

        public Builder mf(String s) {
        }

        public Builder xu(int v) {
        }

        public Builder xv(int v) {
        }

        public Builder xw(int v) {
        }

        public Builder xx(int v) {
        }

        public Builder xy(int v) {
        }
    }

    public static final Parcelable.Creator CREATOR;
    public static final int gGq;
    static final String gGr;
    private final String gGs;
    private final String gGt;
    private final String gGu;
    private final int gGv;
    private Object gGw;
    private DialogInterface.OnClickListener gGx;
    private Context mContext;
    private final String mTitle;

    static {
        AppSettingsDialog.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public AppSettingsDialog Kkkkkkkkk(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }

            public AppSettingsDialog[] xt(int v) {
            }
        };
    }

    private AppSettingsDialog(Parcel parcel0) {
    }

    AppSettingsDialog(Parcel parcel0, com.dji.industry.pilot.view.AppSettingsDialog.1 appSettingsDialog$10) {
        this(parcel0);
    }

    private AppSettingsDialog(Object object0, Context context0, String s, String s1, String s2, String s3, DialogInterface.OnClickListener dialogInterface$OnClickListener0, int v) {
        this.gGw = object0;
        this.mContext = context0;
        this.gGs = s;
        this.mTitle = s1;
        this.gGt = s2;
        this.gGu = s3;
        this.gGx = dialogInterface$OnClickListener0;
        this.gGv = v;
    }

    AppSettingsDialog(Object object0, Context context0, String s, String s1, String s2, String s3, DialogInterface.OnClickListener dialogInterface$OnClickListener0, int v, com.dji.industry.pilot.view.AppSettingsDialog.1 appSettingsDialog$10) {
        this(object0, context0, s, s1, s2, s3, dialogInterface$OnClickListener0, v);
    }

    private void Wwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    AlertDialog bPc() {
    }

    void cN(Object object0) {
        this.gGw = object0;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
    }

    void setContext(Context context0) {
    }

    public void show() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

