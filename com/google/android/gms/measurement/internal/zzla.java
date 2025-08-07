package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzn;
import java.io.ByteArrayInputStream;
import java.net.URL;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

public final class zzla extends zzhk {
    private static final String[] zza;
    private SecureRandom zzb;
    private final AtomicLong zzc;
    private int zzd;
    private Integer zze;

    static {
    }

    zzla(zzgq zzgq0) {
        super(zzgq0);
        this.zze = null;
        this.zzc = new AtomicLong(0L);
    }

    @Override  // com.google.android.gms.measurement.internal.zzhk
    protected final void f_() {
    }

    private final int zza(String s, String s1, String s2, Object object0, Bundle bundle0, List list0, boolean z, boolean z1) {
    }

    public static long zza(long v, long v1) {
    }

    public static long zza(zzam zzam0) {
    }

    static long zza(byte[] arr_b) {
    }

    public static Bundle zza(List list0) {
    }

    private final Object zza(int v, Object object0, boolean z, boolean z1) {
    }

    public static String zza(String s, int v, boolean z) {
    }

    private static void zza(Bundle bundle0, int v, String s, String s1, Object object0) {
    }

    private final void zza(String s, String s1, String s2, Bundle bundle0, List list0, boolean z) {
    }

    static boolean zza(Context context0, boolean z) {
    }

    static boolean zza(Intent intent0) {
    }

    static boolean zza(Bundle bundle0, int v) {
    }

    static boolean zza(Boolean boolean0, Boolean boolean1) {
    }

    static boolean zza(String s) {
    }

    private final boolean zza(String s, String s1, int v, Object object0) {
        int v1;
        if((object0 instanceof Parcelable[])) {
            v1 = ((Parcelable[])object0).length;
            goto label_5;
        }
        else if((object0 instanceof ArrayList)) {
            v1 = ((ArrayList)object0).size();
        label_5:
            if(v1 > v) {
                this.zzr().zzk().zza("Parameter array is too long; discarded. Value kind, name, array length", s, s1, Integer.valueOf(v1));
                return false;
            }
        }
        return true;
    }

    static boolean zza(String s, String s1, String s2, String s3) {
    }

    private static boolean zza(String s, String[] arr_s) {
        Preconditions.checkNotNull(arr_s);
        for(int v = 0; v < arr_s.length; ++v) {
            if(zzla.zzc(s, arr_s[v])) {
                return true;
            }
        }
        return false;
    }

    static boolean zza(List list0, List list1) {
    }

    static byte[] zza(Parcelable parcelable0) {
    }

    static Bundle[] zza(Object object0) {
    }

    public final int zza(int v) {
    }

    final long zza(Context context0, String s) {
        this.zzd();
        Preconditions.checkNotNull(context0);
        Preconditions.checkNotEmpty(s);
        PackageManager packageManager0 = context0.getPackageManager();
        MessageDigest messageDigest0 = zzla.zzi();
        if(messageDigest0 == null) {
            this.zzr().zzf().zza("Could not get MD5 instance");
            return -1L;
        }
        if(packageManager0 != null) {
            try {
                if(!this.zzc(context0, s)) {
                    PackageInfo packageInfo0 = Wrappers.packageManager(context0).getPackageInfo("com.dji.industry.pilot", 0x40);
                    if(packageInfo0.signatures != null && packageInfo0.signatures.length > 0) {
                        return zzla.zza(messageDigest0.digest(packageInfo0.signatures[0].toByteArray()));
                    }
                    this.zzr().zzi().zza("Could not get signatures");
                    return -1L;
                }
            }
            catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                this.zzr().zzf().zza("Package name not found", packageManager$NameNotFoundException0);
                return 0L;
            }
        }
        return 0L;
    }

    final Bundle zza(Uri uri0) {
    }

    final Bundle zza(Bundle bundle0) {
    }

    final Bundle zza(String s, String s1, Bundle bundle0, List list0, boolean z, boolean z1) {
    }

    final zzan zza(String s, String s1, Bundle bundle0, String s2, long v, boolean z, boolean z1) {
    }

    final Object zza(String s, Object object0) {
    }

    public final URL zza(long v, String s, String s1, long v1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
        super.zza();
    }

    public final void zza(int v, String s, String s1, int v1) {
    }

    final void zza(Bundle bundle0, long v) {
    }

    final void zza(Bundle bundle0, String s, Object object0) {
    }

    public final void zza(zzn zzn0, int v) {
    }

    public final void zza(zzn zzn0, long v) {
        Bundle bundle0 = new Bundle();
        bundle0.putLong("r", v);
        try {
            zzn0.zza(bundle0);
        }
        catch(RemoteException remoteException0) {
            this.zzx.zzr().zzi().zza("Error returning long value to wrapper", remoteException0);
        }
    }

    public final void zza(zzn zzn0, Bundle bundle0) {
    }

    public final void zza(zzn zzn0, String s) {
    }

    public final void zza(zzn zzn0, ArrayList arrayList0) {
    }

    public final void zza(zzn zzn0, boolean z) {
        Bundle bundle0 = new Bundle();
        bundle0.putBoolean("r", z);
        try {
            zzn0.zza(bundle0);
        }
        catch(RemoteException remoteException0) {
            this.zzx.zzr().zzi().zza("Error returning boolean value to wrapper", remoteException0);
        }
    }

    public final void zza(zzn zzn0, byte[] arr_b) {
    }

    final void zza(String s, int v, String s1, String s2, int v1) {
        Bundle bundle0 = new Bundle();
        zzla.zza(bundle0, v);
        if(!TextUtils.isEmpty(s1) && !TextUtils.isEmpty(s2)) {
            bundle0.putString(s1, s2);
        }
        switch(v) {
            case 2: 
            case 6: 
            case 7: {
                bundle0.putLong("_el", ((long)v1));
                this.zzx.zzh().zza("auto", "_err", bundle0);
                return;
            }
            default: {
                this.zzx.zzh().zza("auto", "_err", bundle0);
                return;
            }
        }
    }

    final boolean zza(String s, double f) {
    }

    final boolean zza(String s, int v, String s1) {
    }

    final boolean zza(String s, String s1) {
        if(s1 == null) {
            this.zzr().zzh().zza("Name is required and can\'t be null. Type", s);
            return false;
        }
        if(s1.length() == 0) {
            this.zzr().zzh().zza("Name is required and can\'t be empty. Type", s);
            return false;
        }
        int v = s1.codePointAt(0);
        if(!Character.isLetter(v)) {
            this.zzr().zzh().zza("Name must start with a letter. Type, name", s, s1);
            return false;
        }
        int v1 = s1.length();
        for(int v2 = Character.charCount(v); v2 < v1; v2 += Character.charCount(v3)) {
            int v3 = s1.codePointAt(v2);
            if(v3 != 0x5F && !Character.isLetterOrDigit(v3)) {
                this.zzr().zzh().zza("Name must consist of letters, digits or _ (underscores). Type, name", s, s1);
                return false;
            }
        }
        return true;
    }

    final boolean zza(String s, String s1, String s2) {
    }

    final boolean zza(String s, String[] arr_s, String s1) {
    }

    public static Bundle zzb(Bundle bundle0) {
        if(bundle0 == null) {
            return new Bundle();
        }
        Bundle bundle1 = new Bundle(bundle0);
        Iterator iterator0 = bundle1.keySet().iterator();
    label_4:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            String s = (String)object0;
            Object object1 = bundle1.get(s);
            if((object1 instanceof Bundle)) {
                bundle1.putBundle(s, new Bundle(((Bundle)object1)));
                continue;
            }
            int v = 0;
            if((object1 instanceof Parcelable[])) {
                while(true) {
                    if(v >= ((Parcelable[])object1).length) {
                        continue label_4;
                    }
                    if((((Parcelable[])object1)[v] instanceof Bundle)) {
                        ((Parcelable[])object1)[v] = new Bundle(((Bundle)((Parcelable[])object1)[v]));
                    }
                    ++v;
                }
            }
            if(!(object1 instanceof List)) {
                continue;
            }
            while(true) {
                if(v >= ((List)object1).size()) {
                    continue label_4;
                }
                Object object2 = ((List)object1).get(v);
                if((object2 instanceof Bundle)) {
                    ((List)object1).set(v, new Bundle(((Bundle)object2)));
                }
                ++v;
            }
        }
        return bundle1;
    }

    public static ArrayList zzb(List list0) {
        if(list0 == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(Object object0: list0) {
            zzv zzv0 = (zzv)object0;
            Bundle bundle0 = new Bundle();
            bundle0.putString("app_id", zzv0.zza);
            bundle0.putString("origin", zzv0.zzb);
            bundle0.putLong("creation_timestamp", zzv0.zzd);
            bundle0.putString("name", zzv0.zzc.zza);
            zzhm.zza(bundle0, zzv0.zzc.zza());
            bundle0.putBoolean("active", zzv0.zze);
            if(zzv0.zzf != null) {
                bundle0.putString("trigger_event_name", zzv0.zzf);
            }
            if(zzv0.zzg != null) {
                bundle0.putString("timed_out_event_name", zzv0.zzg.zza);
                if(zzv0.zzg.zzb != null) {
                    bundle0.putBundle("timed_out_event_params", zzv0.zzg.zzb.zzb());
                }
            }
            bundle0.putLong("trigger_timeout", zzv0.zzh);
            if(zzv0.zzi != null) {
                bundle0.putString("triggered_event_name", zzv0.zzi.zza);
                if(zzv0.zzi.zzb != null) {
                    bundle0.putBundle("triggered_event_params", zzv0.zzi.zzb.zzb());
                }
            }
            bundle0.putLong("triggered_timestamp", zzv0.zzc.zzb);
            bundle0.putLong("time_to_live", zzv0.zzj);
            if(zzv0.zzk != null) {
                bundle0.putString("expired_event_name", zzv0.zzk.zza);
                if(zzv0.zzk.zzb != null) {
                    bundle0.putBundle("expired_event_params", zzv0.zzk.zzb.zzb());
                }
            }
            arrayList0.add(bundle0);
        }
        return arrayList0;
    }

    private static boolean zzb(Context context0, String s) {
        try {
            PackageManager packageManager0 = context0.getPackageManager();
            if(packageManager0 == null) {
                return false;
            }
            ServiceInfo serviceInfo0 = packageManager0.getServiceInfo(new ComponentName(context0, s), 0);
            if(serviceInfo0 != null) {
                return serviceInfo0.enabled;
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return false;
    }

    private static boolean zzb(Object object0) {
    }

    private final boolean zzb(String s, String s1, int v, Object object0) {
        if(object0 == null) {
            return true;
        }
        if(!(object0 instanceof Long) && !(object0 instanceof Float) && !(object0 instanceof Integer) && !(object0 instanceof Byte) && !(object0 instanceof Short) && !(object0 instanceof Boolean) && !(object0 instanceof Double)) {
            if(!(object0 instanceof String) && !(object0 instanceof Character) && !(object0 instanceof CharSequence)) {
                return false;
            }
            String s2 = String.valueOf(object0);
            if(s2.codePointCount(0, s2.length()) > v) {
                this.zzr().zzk().zza("Value is too long; discarded. Value kind, name, value length", s, s1, Integer.valueOf(s2.length()));
                return false;
            }
        }
        return true;
    }

    final int zzb(String s) {
    }

    final int zzb(String s, Object object0) {
        return ("_ldl".equals(s) ? this.zzb("user property referrer", s, this.zzj(s), object0) : this.zzb("user property", s, this.zzj(s), object0)) ? 0 : 7;
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
    }

    final boolean zzb(String s, String s1) {
        if(s1 == null) {
            this.zzr().zzh().zza("Name is required and can\'t be null. Type", s);
            return false;
        }
        if(s1.length() == 0) {
            this.zzr().zzh().zza("Name is required and can\'t be empty. Type", s);
            return false;
        }
        int v = s1.codePointAt(0);
        if(!Character.isLetter(v) && v != 0x5F) {
            this.zzr().zzh().zza("Name must start with a letter or _ (underscore). Type, name", s, s1);
            return false;
        }
        int v1 = s1.length();
        for(int v2 = Character.charCount(v); v2 < v1; v2 += Character.charCount(v3)) {
            int v3 = s1.codePointAt(v2);
            if(v3 != 0x5F && !Character.isLetterOrDigit(v3)) {
                this.zzr().zzh().zza("Name must consist of letters, digits or _ (underscores). Type, name", s, s1);
                return false;
            }
        }
        return true;
    }

    private final boolean zzc(Context context0, String s) {
        X500Principal x500Principal0 = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo0 = Wrappers.packageManager(context0).getPackageInfo(s, 0x40);
            if(packageInfo0 != null && packageInfo0.signatures != null && packageInfo0.signatures.length > 0) {
                Signature signature0 = packageInfo0.signatures[0];
                return ((X509Certificate)CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signature0.toByteArray()))).getSubjectX500Principal().equals(x500Principal0);
            }
            return true;
        }
        catch(CertificateException certificateException0) {
            this.zzr().zzf().zza("Error obtaining certificate", certificateException0);
            return true;
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
        }
        this.zzr().zzf().zza("Package name not found", packageManager$NameNotFoundException0);
        return true;
    }

    static boolean zzc(String s, String s1) {
        if(s == null && s1 == null) {
            return true;
        }
        return s == null ? false : s.equals(s1);
    }

    final int zzc(String s) {
    }

    final Object zzc(String s, Object object0) {
        return "_ldl".equals(s) ? this.zza(this.zzj(s), object0, true, false) : this.zza(this.zzj(s), object0, false, false);
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
    }

    final boolean zzd(String s) {
    }

    static boolean zze(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhk
    protected final boolean zze() {
    }

    final boolean zzf(String s) {
    }

    private final int zzg(String s) {
    }

    public final long zzg() {
    }

    private final int zzh(String s) {
    }

    final SecureRandom zzh() {
    }

    static MessageDigest zzi() {
    }

    private static boolean zzi(String s) {
    }

    private final int zzj(String s) {
    }

    public final int zzj() {
    }

    final String zzk() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final Clock zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final Context zzn() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzgj zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfj zzr() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzw zzu() {
    }

    public final boolean zzv() {
    }
}

