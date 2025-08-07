package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int version;
    private final int zzdg;
    private int zzdh;
    IBinder zzdi;
    Scope[] zzdj;
    Bundle zzdk;
    Account zzdl;
    Feature[] zzdm;
    Feature[] zzdn;
    private boolean zzdo;
    String zzy;

    static {
        GetServiceRequest.CREATOR = new zzd();
    }

    public GetServiceRequest(int v) {
    }

    GetServiceRequest(int v, int v1, int v2, String s, IBinder iBinder0, Scope[] arr_scope, Bundle bundle0, Account account0, Feature[] arr_feature, Feature[] arr_feature1, boolean z) {
        this.version = v;
        this.zzdg = v1;
        this.zzdh = v2;
        this.zzy = "com.google.android.gms".equals(s) ? "com.google.android.gms" : s;
        if(v < 2) {
            this.zzdl = iBinder0 == null ? null : AccountAccessor.getAccountBinderSafe(Stub.asInterface(iBinder0));
        }
        else {
            this.zzdi = iBinder0;
            this.zzdl = account0;
        }
        this.zzdj = arr_scope;
        this.zzdk = bundle0;
        this.zzdm = arr_feature;
        this.zzdn = arr_feature1;
        this.zzdo = z;
    }

    public Bundle getExtraArgs() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

