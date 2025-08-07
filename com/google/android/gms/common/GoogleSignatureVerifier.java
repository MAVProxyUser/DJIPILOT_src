package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;

public class GoogleSignatureVerifier {
    private final Context mContext;
    private static GoogleSignatureVerifier zzam;
    private volatile String zzan;

    private GoogleSignatureVerifier(Context context0) {
    }

    public static GoogleSignatureVerifier getInstance(Context context0) {
        Preconditions.checkNotNull(context0);
        Class class0 = GoogleSignatureVerifier.class;
        synchronized(class0) {
            if(GoogleSignatureVerifier.zzam == null) {
                zzc.zza(context0);
                GoogleSignatureVerifier.zzam = new GoogleSignatureVerifier(context0);
            }
            return GoogleSignatureVerifier.zzam;
        }
    }

    public boolean isGooglePublicSignedPackage(PackageInfo packageInfo0) {
    }

    public boolean isPackageGoogleSigned(String s) {
    }

    public boolean isUidGoogleSigned(int v) {
    }

    private static zze zza(PackageInfo packageInfo0, zze[] arr_zze) {
    }

    private final zzm zza(String s, int v) {
    }

    public static boolean zza(PackageInfo packageInfo0, boolean z) {
    }

    private final zzm zzc(String s) {
        zzm zzm0;
        PackageInfo packageInfo0;
        if(s == null) {
            return zzm.zzb("null pkg");
        }
        if(s.equals(this.zzan)) {
            return zzm.zze();
        }
        try {
            packageInfo0 = Wrappers.packageManager(this.mContext).getPackageInfo(s, 0x40);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            String s1 = String.valueOf(s);
            return s1.length() == 0 ? zzm.zzb(new String("no pkg ")) : zzm.zzb(("no pkg " + s1));
        }
        boolean z = GooglePlayServicesUtilLight.honorsDebugCertificates(this.mContext);
        if(packageInfo0 == null) {
            zzm0 = zzm.zzb("null pkg");
        }
        else if(packageInfo0.signatures.length == 1) {
            zzf zzf0 = new zzf(packageInfo0.signatures[0].toByteArray());
            String s2 = packageInfo0.packageName;
            zzm zzm1 = zzc.zza(s2, zzf0, z, false);
            zzm0 = !zzm1.zzad || packageInfo0.applicationInfo == null || (packageInfo0.applicationInfo.flags & 2) == 0 || !zzc.zza(s2, zzf0, false, true).zzad ? zzm1 : zzm.zzb("debuggable release cert app rejected");
        }
        else {
            zzm0 = zzm.zzb("single cert required");
        }
        if(zzm0.zzad) {
            this.zzan = s;
        }
        return zzm0;
    }
}

