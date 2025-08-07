package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;

public class zzk extends GmsClient {
    private final String zzca;
    protected final zzbj zzcb;

    public zzk(Context context0, Looper looper0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0, String s, ClientSettings clientSettings0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public IInterface createServiceInterface(IBinder iBinder0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public Bundle getGetServiceRequestExtraArgs() {
    }

    @Override  // com.google.android.gms.common.internal.GmsClient
    public int getMinApkVersion() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public String getStartServiceAction() {
    }

    static void zza(zzk zzk0) {
    }
}

