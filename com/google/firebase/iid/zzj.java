package com.google.firebase.iid;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.RemoteException;

public class zzj implements Parcelable {
    public static final class zza extends ClassLoader {
        @Override
        protected final Class loadClass(String s, boolean z) throws ClassNotFoundException {
        }
    }

    public static final Parcelable.Creator CREATOR;
    private Messenger zza;
    private zzx zzb;

    static {
    }

    public zzj(IBinder iBinder0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    private final IBinder zza() {
    }

    public final void zza(Message message0) throws RemoteException {
    }
}

