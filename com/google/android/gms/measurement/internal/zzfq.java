package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.common.util.Clock;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.SSLSocketFactory;

public final class zzfq extends zzkp {
    private final SSLSocketFactory zzb;

    public zzfq(zzks zzks0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzn e_() {
    }

    static byte[] zza(zzfq zzfq0, HttpURLConnection httpURLConnection0) throws IOException {
    }

    private static byte[] zza(HttpURLConnection httpURLConnection0) throws IOException {
        byte[] arr_b1;
        InputStream inputStream0 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            inputStream0 = httpURLConnection0.getInputStream();
            byte[] arr_b = new byte[0x400];
            while(true) {
                int v = inputStream0.read(arr_b);
                if(v <= 0) {
                    break;
                }
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            arr_b1 = byteArrayOutputStream0.toByteArray();
        }
        catch(Throwable throwable0) {
            if(inputStream0 != null) {
                inputStream0.close();
            }
            throw throwable0;
        }
        if(inputStream0 != null) {
            inputStream0.close();
        }
        return arr_b1;
    }

    protected final HttpURLConnection zza(URL uRL0) throws IOException {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
        super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.zzkp
    protected final boolean zze() {
    }

    public final boolean zzf() {
        this.zzak();
        ConnectivityManager connectivityManager0 = (ConnectivityManager)this.zzn().getSystemService("connectivity");
        try {
            NetworkInfo networkInfo0 = connectivityManager0.getActiveNetworkInfo();
            return networkInfo0 != null && (networkInfo0.isConnected());
        }
        catch(SecurityException unused_ex) {
            return false;
        }
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzkw zzg() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzac zzi() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzgk zzj() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzfj zzr() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
    }
}

