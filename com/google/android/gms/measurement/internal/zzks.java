package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzbo.zzb;
import com.google.android.gms.internal.measurement.zzbr.zzc;
import com.google.android.gms.internal.measurement.zzbr.zze;
import com.google.android.gms.internal.measurement.zzbr.zzg;
import com.google.android.gms.internal.measurement.zzbr.zzk;
import com.google.android.gms.internal.measurement.zzfd;
import com.google.android.gms.internal.measurement.zzkz;
import com.google.android.gms.internal.measurement.zzll;
import com.google.android.gms.internal.measurement.zzmv;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class zzks implements zzhj {
    final class zza implements zzae {
        zzg zza;
        List zzb;
        List zzc;
        private long zzd;
        private final zzks zze;

        private zza() {
        }

        zza(zzkr zzkr0) {
        }

        private static long zza(zzc zzbr$zzc0) {
        }

        @Override  // com.google.android.gms.measurement.internal.zzae
        public final void zza(zzg zzbr$zzg0) {
        }

        @Override  // com.google.android.gms.measurement.internal.zzae
        public final boolean zza(long v, zzc zzbr$zzc0) {
            Preconditions.checkNotNull(zzbr$zzc0);
            if(this.zzc == null) {
                this.zzc = new ArrayList();
            }
            if(this.zzb == null) {
                this.zzb = new ArrayList();
            }
            if(this.zzc.size() > 0 && zza.zza(((zzc)this.zzc.get(0))) != zza.zza(zzbr$zzc0)) {
                return false;
            }
            long v1 = this.zzd + ((long)zzbr$zzc0.zzbn());
            if(v1 >= ((long)Math.max(0, ((Integer)zzap.zzh.zza(null)).intValue()))) {
                return false;
            }
            this.zzd = v1;
            this.zzc.add(zzbr$zzc0);
            this.zzb.add(Long.valueOf(v));
            return this.zzc.size() < Math.max(1, ((Integer)zzap.zzi.zza(null)).intValue());
        }
    }

    private static volatile zzks zza;
    private zzgk zzb;
    private zzfq zzc;
    private zzac zzd;
    private zzft zze;
    private zzko zzf;
    private zzn zzg;
    private final zzkw zzh;
    private zzit zzi;
    private final zzgq zzj;
    private boolean zzk;
    private boolean zzl;
    private long zzm;
    private List zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private FileLock zzt;
    private FileChannel zzu;
    private List zzv;
    private List zzw;
    private long zzx;

    private zzks(zzkx zzkx0) {
    }

    private zzks(zzkx zzkx0, zzgq zzgq0) {
    }

    private final int zza(FileChannel fileChannel0) {
    }

    private final com.google.android.gms.measurement.internal.zzg zza(zzm zzm0, com.google.android.gms.measurement.internal.zzg zzg0, String s) {
        int v;
        if(zzg0 == null) {
            zzg0 = new com.google.android.gms.measurement.internal.zzg(this.zzj, zzm0.zza);
            zzg0.zza(this.zzj.zzi().zzk());
            zzg0.zze(s);
            v = 1;
        }
        else if(s.equals(zzg0.zzh())) {
            v = 0;
        }
        else {
            zzg0.zze(s);
            zzg0.zza(this.zzj.zzi().zzk());
            v = 1;
        }
        String s1 = zzg0.zze();
        if(!TextUtils.equals(zzm0.zzb, s1)) {
            zzg0.zzb(zzm0.zzb);
            v = 1;
        }
        String s2 = zzg0.zzf();
        if(!TextUtils.equals(zzm0.zzr, s2)) {
            zzg0.zzc(zzm0.zzr);
            v = 1;
        }
        if(zzll.zzb()) {
            String s3 = zzg0.zzc();
            if(this.zzj.zzb().zze(s3, zzap.zzch)) {
                String s4 = zzg0.zzg();
                if(!TextUtils.equals(zzm0.zzv, s4)) {
                    zzg0.zzd(zzm0.zzv);
                    v = 1;
                }
            }
        }
        if(!TextUtils.isEmpty(zzm0.zzk)) {
            String s5 = zzg0.zzi();
            if(!zzm0.zzk.equals(s5)) {
                zzg0.zzf(zzm0.zzk);
                v = 1;
            }
        }
        if(zzm0.zze != 0L) {
            long v1 = zzg0.zzo();
            if(zzm0.zze != v1) {
                zzg0.zzd(zzm0.zze);
                v = 1;
            }
        }
        if(!TextUtils.isEmpty(zzm0.zzc)) {
            String s6 = zzg0.zzl();
            if(!zzm0.zzc.equals(s6)) {
                zzg0.zzg(zzm0.zzc);
                v = 1;
            }
        }
        long v2 = zzg0.zzm();
        if(zzm0.zzj != v2) {
            zzg0.zzc(zzm0.zzj);
            v = 1;
        }
        if(zzm0.zzd != null) {
            String s7 = zzg0.zzn();
            if(!zzm0.zzd.equals(s7)) {
                zzg0.zzh(zzm0.zzd);
                v = 1;
            }
        }
        long v3 = zzg0.zzp();
        if(zzm0.zzf != v3) {
            zzg0.zze(zzm0.zzf);
            v = 1;
        }
        boolean z = zzg0.zzr();
        if(zzm0.zzh != z) {
            zzg0.zza(zzm0.zzh);
            v = 1;
        }
        if(!TextUtils.isEmpty(zzm0.zzg)) {
            String s8 = zzg0.zzac();
            if(!zzm0.zzg.equals(s8)) {
                zzg0.zzi(zzm0.zzg);
                v = 1;
            }
        }
        if(!this.zzj.zzb().zza(zzap.zzdh)) {
            long v4 = zzg0.zzae();
            if(zzm0.zzl != v4) {
                zzg0.zzp(zzm0.zzl);
                v = 1;
            }
        }
        boolean z1 = zzg0.zzaf();
        if(zzm0.zzo != z1) {
            zzg0.zzb(zzm0.zzo);
            v = 1;
        }
        boolean z2 = zzg0.zzag();
        if(zzm0.zzp != z2) {
            zzg0.zzc(zzm0.zzp);
            v = 1;
        }
        if(this.zzj.zzb().zze(zzm0.zza, zzap.zzbd)) {
            Boolean boolean0 = zzg0.zzah();
            if(zzm0.zzs != boolean0) {
                zzg0.zza(zzm0.zzs);
                v = 1;
            }
        }
        if(zzm0.zzt != 0L) {
            long v5 = zzg0.zzq();
            if(zzm0.zzt != v5) {
                zzg0.zzf(zzm0.zzt);
                v = 1;
            }
        }
        if(v != 0) {
            this.zze().zza(zzg0);
        }
        return zzg0;
    }

    public static zzks zza(Context context0) {
    }

    private final zzm zza(Context context0, String s, String s1, boolean z, boolean z1, boolean z2, long v, String s2, String s3) {
    }

    private final zzm zza(String s) {
        com.google.android.gms.measurement.internal.zzg zzg0 = this.zze().zzb(s);
        if(zzg0 != null && !TextUtils.isEmpty(zzg0.zzl())) {
            Boolean boolean0 = this.zzb(zzg0);
            if(boolean0 != null && !boolean0.booleanValue()) {
                this.zzj.zzr().zzf().zza("App version does not match; dropping. appId", zzfj.zza(s));
                return null;
            }
            String s1 = zzg0.zze();
            String s2 = zzg0.zzl();
            long v = zzg0.zzm();
            String s3 = zzg0.zzn();
            long v1 = zzg0.zzo();
            long v2 = zzg0.zzp();
            boolean z = zzg0.zzr();
            String s4 = zzg0.zzi();
            long v3 = zzg0.zzae();
            boolean z1 = zzg0.zzaf();
            boolean z2 = zzg0.zzag();
            String s5 = zzg0.zzf();
            Boolean boolean1 = zzg0.zzah();
            long v4 = zzg0.zzq();
            List list0 = zzg0.zzai();
            return !zzll.zzb() || !this.zzj.zzb().zze(s, zzap.zzch) ? new zzm(s, s1, s2, v, s3, v1, v2, null, z, false, s4, v3, 0L, 0, z1, z2, false, s5, boolean1, v4, list0, null) : new zzm(s, s1, s2, v, s3, v1, v2, null, z, false, s4, v3, 0L, 0, z1, z2, false, s5, boolean1, v4, list0, zzg0.zzg());
        }
        this.zzj.zzr().zzw().zza("No app data available; dropping", s);
        return null;
    }

    private static void zza(com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza0, int v, String s) {
        List list0 = zzbr$zzc$zza0.zza();
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            if("_err".equals(((zze)list0.get(v1)).zzb())) {
                return;
            }
        }
        zze zzbr$zze0 = (zze)(((zzfd)zze.zzk().zza("_err").zza(((long)v)).zzu()));
        zze zzbr$zze1 = (zze)(((zzfd)zze.zzk().zza("_ev").zzb(s).zzu()));
        zzbr$zzc$zza0.zza(zzbr$zze0).zza(zzbr$zze1);
    }

    private static void zza(com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza0, String s) {
    }

    private static void zza(com.google.android.gms.internal.measurement.zzbr.zzg.zza zzbr$zzg$zza0) {
    }

    private final void zza(com.google.android.gms.internal.measurement.zzbr.zzg.zza zzbr$zzg$zza0, long v, boolean z) {
    }

    private final void zza(com.google.android.gms.measurement.internal.zzg zzg0) {
        ArrayMap arrayMap1;
        this.zzw();
        if(zzll.zzb()) {
            String s = zzg0.zzc();
            if(!this.zzj.zzb().zze(s, zzap.zzch)) {
                goto label_7;
            }
            if(!TextUtils.isEmpty(zzg0.zze()) || !TextUtils.isEmpty(zzg0.zzg()) || !TextUtils.isEmpty(zzg0.zzf())) {
                goto label_10;
            }
            this.zza(zzg0.zzc(), 204, null, null, null);
            return;
        }
    label_7:
        if((TextUtils.isEmpty(zzg0.zze())) && (TextUtils.isEmpty(zzg0.zzf()))) {
            this.zza(zzg0.zzc(), 204, null, null, null);
            return;
        }
    label_10:
        String s1 = this.zzj.zzb().zza(zzg0);
        try {
            URL uRL0 = new URL(s1);
            this.zzj.zzr().zzx().zza("Fetching remote configuration", zzg0.zzc());
            zzb zzbo$zzb0 = this.zzc().zza(zzg0.zzc());
            String s2 = this.zzc().zzb(zzg0.zzc());
            if(zzbo$zzb0 != null && !TextUtils.isEmpty(s2)) {
                ArrayMap arrayMap0 = new ArrayMap();
                arrayMap0.put("If-Modified-Since", s2);
                arrayMap1 = arrayMap0;
            }
            else {
                arrayMap1 = null;
            }
            this.zzq = true;
            zzfq zzfq0 = this.zzd();
            String s3 = zzg0.zzc();
            zzkt zzkt0 = new zzkt(this);
            zzfq0.zzd();
            zzfq0.zzak();
            Preconditions.checkNotNull(uRL0);
            Preconditions.checkNotNull(zzkt0);
            zzfq0.zzq().zzb(new zzfu(zzfq0, s3, uRL0, null, arrayMap1, zzkt0));
        }
        catch(MalformedURLException unused_ex) {
            this.zzj.zzr().zzf().zza("Failed to parse config URL. Not fetching. appId", zzfj.zza(zzg0.zzc()), s1);
        }
    }

    static void zza(zzks zzks0, zzkx zzkx0) {
    }

    private final void zza(zzkx zzkx0) {
    }

    private final boolean zza(int v, FileChannel fileChannel0) {
    }

    private final boolean zza(com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza0, com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza1) {
        Preconditions.checkArgument(false);
        this.zzh();
        String s = null;
        String s1 = zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza0.zzu()))), "_sc") == null ? null : "";
        this.zzh();
        if(zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza1.zzu()))), "_pc") != null) {
            s = "";
        }
        if(s != null && (s.equals(s1))) {
            this.zzb(zzbr$zzc$zza0, zzbr$zzc$zza1);
            return true;
        }
        return false;
    }

    // This method was un-flattened
    private final boolean zza(String s, long v) {
        com.google.android.gms.internal.measurement.zzbr.zzg.zza zzbr$zzg$zza2;
        zza zzks$zza2;
        int v46;
        long v45;
        int v44;
        SecureRandom secureRandom1;
        com.google.android.gms.internal.measurement.zzbr.zzg.zza zzbr$zzg$zza1;
        zza zzks$zza1;
        zzaj zzaj2;
        long v41;
        int v40;
        int v36;
        int v33;
        long v31;
        int v29;
        int v16;
        long v14;
        int v13;
        int v20;
        int v12;
        long v11;
        int v10;
        boolean z8;
        boolean z7;
        com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza0;
        String[] arr_s2;
        String s5;
        zzg zzbr$zzg0;
        Throwable throwable3;
        String[] arr_s1;
        String s4;
        Cursor cursor2;
        Cursor cursor1;
        String s3;
        String s2;
        Cursor cursor0;
        String s1;
        String[] arr_s;
        SQLiteDatabase sQLiteDatabase0;
        long v1;
        zzac zzac0;
        zza zzks$zza0;
        this.zze().zzf();
        try {
            zzks$zza0 = new zza(this, null);
            zzac0 = this.zze();
            v1 = this.zzx;
            Preconditions.checkNotNull(zzks$zza0);
            zzac0.zzd();
            zzac0.zzak();
        }
        catch(Throwable throwable0) {
            this.zze().zzh();
            throw throwable0;
        }
        try {
            sQLiteDatabase0 = zzac0.c_();
            boolean z = TextUtils.isEmpty(null);
        }
        catch(SQLiteException sQLiteException0) {
            goto label_43;
        }
        catch(Throwable throwable1) {
            throwable3 = throwable1;
            cursor2 = null;
            goto label_134;
        }
        if(z) {
            int v2 = Long.compare(v1, -1L);
            if(v2 == 0) {
                try {
                    arr_s = new String[]{String.valueOf(v)};
                }
                catch(SQLiteException sQLiteException0) {
                    goto label_43;
                }
                catch(Throwable throwable1) {
                    throwable3 = throwable1;
                    cursor2 = null;
                    goto label_134;
                }
            }
            else {
                try {
                    arr_s = new String[]{String.valueOf(v1), String.valueOf(v)};
                }
                catch(Throwable throwable2) {
                    throwable3 = throwable2;
                    cursor2 = cursor0;
                    goto label_134;
                }
            }
            if(v2 == 0) {
                s1 = "";
            }
            else {
                try {
                    s1 = "rowid <= ? and ";
                }
                catch(Throwable throwable2) {
                    throwable3 = throwable2;
                    cursor2 = cursor0;
                    goto label_134;
                }
            }
            try {
                cursor0 = sQLiteDatabase0.rawQuery("select app_id, metadata_fingerprint from raw_events where " + s1 + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", arr_s);
            }
            catch(SQLiteException sQLiteException0) {
                goto label_43;
            }
            catch(Throwable throwable1) {
                throwable3 = throwable1;
                cursor2 = null;
                goto label_134;
            }
            try {
                boolean z1 = cursor0.moveToFirst();
            }
            catch(SQLiteException sQLiteException1) {
                cursor1 = cursor0;
                s2 = null;
                goto label_125;
            }
            catch(Throwable throwable2) {
                throwable3 = throwable2;
                cursor2 = cursor0;
                goto label_134;
            }
            if(z1) {
                goto label_25;
            }
            if(cursor0 != null) {
                try {
                    cursor0.close();
                }
                catch(Throwable throwable0) {
                    this.zze().zzh();
                    throw throwable0;
                }
                goto label_140;
                try {
                    try {
                    label_25:
                        s2 = cursor0.getString(0);
                    }
                    catch(SQLiteException sQLiteException1) {
                        cursor1 = cursor0;
                        s2 = null;
                        goto label_125;
                    }
                    try {
                        s3 = cursor0.getString(1);
                        cursor0.close();
                        cursor2 = cursor0;
                        s4 = s2;
                        goto label_69;
                    }
                    catch(SQLiteException sQLiteException1) {
                    }
                }
                catch(Throwable throwable2) {
                    throwable3 = throwable2;
                    cursor2 = cursor0;
                    goto label_134;
                }
                cursor1 = cursor0;
                goto label_125;
            }
        }
        else {
            int v3 = Long.compare(v1, -1L);
            if(v3 == 0) {
                arr_s1 = new String[]{0};
                cursor0 = sQLiteDatabase0.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (v3 == 0 ? "" : " and rowid <= ?") + " order by rowid limit 1;", arr_s1);
                goto label_51;
            }
            else {
                try {
                    arr_s1 = new String[]{null, String.valueOf(v1)};
                    cursor0 = sQLiteDatabase0.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (v3 == 0 ? "" : " and rowid <= ?") + " order by rowid limit 1;", arr_s1);
                    goto label_51;
                }
                catch(SQLiteException sQLiteException0) {
                    goto label_43;
                }
                catch(Throwable throwable1) {
                    throwable3 = throwable1;
                    cursor2 = null;
                    goto label_134;
                }
            }
            cursor0 = sQLiteDatabase0.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (v3 == 0 ? "" : " and rowid <= ?") + " order by rowid limit 1;", arr_s1);
            goto label_51;
        label_43:
            SQLiteException sQLiteException2 = sQLiteException0;
            cursor1 = null;
            s2 = null;
            goto label_127;
            try {
            label_51:
                boolean z2 = cursor0.moveToFirst();
            }
            catch(SQLiteException sQLiteException1) {
                cursor1 = cursor0;
                s2 = null;
                goto label_125;
            }
            catch(Throwable throwable2) {
                throwable3 = throwable2;
                cursor2 = cursor0;
                goto label_134;
            }
            if(z2) {
                goto label_56;
            }
            if(cursor0 != null) {
                try {
                    cursor0.close();
                }
                catch(Throwable throwable0) {
                    this.zze().zzh();
                    throw throwable0;
                }
                goto label_140;
                try {
                label_56:
                    s3 = cursor0.getString(0);
                    cursor0.close();
                    goto label_67;
                }
                catch(SQLiteException sQLiteException1) {
                }
                catch(Throwable throwable2) {
                    throwable3 = throwable2;
                    cursor2 = cursor0;
                    goto label_134;
                }
                cursor1 = cursor0;
                s2 = null;
                goto label_125;
            label_67:
                cursor2 = cursor0;
                s4 = null;
                try {
                label_69:
                    cursor2 = sQLiteDatabase0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{s4, s3}, null, null, "rowid", "2");
                    if(cursor2.moveToFirst()) {
                        goto label_75;
                    }
                    else {
                        zzac0.zzr().zzf().zza("Raw event metadata record is missing. appId", zzfj.zza(s4));
                        goto label_72;
                    }
                    goto label_140;
                }
                catch(SQLiteException sQLiteException1) {
                    cursor1 = cursor2;
                    goto label_123;
                }
                catch(Throwable throwable4) {
                    throwable3 = throwable4;
                    goto label_134;
                }
            label_72:
                if(cursor2 != null) {
                    try {
                        cursor2.close();
                    }
                    catch(Throwable throwable0) {
                        this.zze().zzh();
                        throw throwable0;
                    }
                    goto label_140;
                    try {
                    label_75:
                        byte[] arr_b = cursor2.getBlob(0);
                        try {
                            zzbr$zzg0 = (zzg)(((zzfd)((com.google.android.gms.internal.measurement.zzbr.zzg.zza)zzkw.zza(zzg.zzbf(), arr_b)).zzu()));
                            goto label_83;
                        }
                        catch(IOException iOException0) {
                        }
                        zzac0.zzr().zzf().zza("Data loss. Failed to merge raw event metadata. appId", zzfj.zza(s4), iOException0);
                    }
                    catch(SQLiteException sQLiteException1) {
                        cursor1 = cursor2;
                        goto label_123;
                    }
                    catch(Throwable throwable4) {
                        throwable3 = throwable4;
                        goto label_134;
                    }
                    if(cursor2 != null) {
                        try {
                            cursor2.close();
                        }
                        catch(Throwable throwable0) {
                            this.zze().zzh();
                            throw throwable0;
                        }
                        goto label_140;
                        try {
                        label_83:
                            if(cursor2.moveToNext()) {
                                zzac0.zzr().zzi().zza("Get multiple raw event metadata records, expected one. appId", zzfj.zza(s4));
                            }
                            cursor2.close();
                            zzks$zza0.zza(zzbr$zzg0);
                            if(v1 == -1L) {
                                s5 = "app_id = ? and metadata_fingerprint = ?";
                                arr_s2 = new String[]{s4, s3};
                            }
                            else {
                                s5 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                arr_s2 = new String[]{s4, s3, String.valueOf(v1)};
                            }
                            cursor1 = sQLiteDatabase0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, s5, arr_s2, null, null, "rowid", null);
                            goto label_101;
                        }
                        catch(SQLiteException sQLiteException1) {
                        }
                        catch(Throwable throwable4) {
                            throwable3 = throwable4;
                            goto label_134;
                        }
                        cursor1 = cursor2;
                        goto label_123;
                        try {
                        label_101:
                            if(cursor1.moveToFirst()) {
                                goto label_106;
                            }
                            else {
                                zzac0.zzr().zzi().zza("Raw event data disappeared while in transaction. appId", zzfj.zza(s4));
                                goto label_103;
                            }
                            goto label_140;
                        }
                        catch(SQLiteException sQLiteException1) {
                            goto label_123;
                        }
                        catch(Throwable throwable5) {
                            goto label_132;
                        }
                    label_103:
                        if(cursor1 != null) {
                            try {
                                cursor1.close();
                            }
                            catch(Throwable throwable0) {
                                this.zze().zzh();
                                throw throwable0;
                            }
                            goto label_140;
                            try {
                                do {
                                label_106:
                                    long v4 = cursor1.getLong(0);
                                    byte[] arr_b1 = cursor1.getBlob(3);
                                    try {
                                        zzbr$zzc$zza0 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza)zzkw.zza(zzc.zzj(), arr_b1);
                                    }
                                    catch(IOException iOException1) {
                                        zzac0.zzr().zzf().zza("Data loss. Failed to merge raw event. appId", zzfj.zza(s4), iOException1);
                                        goto label_119;
                                    }
                                    zzbr$zzc$zza0.zza(cursor1.getString(1)).zza(cursor1.getLong(2));
                                    boolean z3 = zzks$zza0.zza(v4, ((zzc)(((zzfd)zzbr$zzc$zza0.zzu()))));
                                    break;
                                }
                                while(true);
                            }
                            catch(SQLiteException sQLiteException1) {
                                goto label_123;
                            }
                            catch(Throwable throwable5) {
                                goto label_132;
                            }
                            if(z3) {
                                goto label_119;
                            }
                            if(cursor1 != null) {
                                try {
                                    cursor1.close();
                                }
                                catch(Throwable throwable0) {
                                    this.zze().zzh();
                                    throw throwable0;
                                }
                                goto label_140;
                                try {
                                label_119:
                                    boolean z4 = cursor1.moveToNext();
                                    goto label_137;
                                }
                                catch(SQLiteException sQLiteException1) {
                                }
                                catch(Throwable throwable5) {
                                    goto label_132;
                                }
                            label_123:
                                s2 = s4;
                            label_125:
                                sQLiteException2 = sQLiteException1;
                                try {
                                label_127:
                                    zzac0.zzr().zzf().zza("Data loss. Error selecting raw event. appId", zzfj.zza(s2), sQLiteException2);
                                }
                                catch(Throwable throwable5) {
                                    goto label_132;
                                }
                                if(cursor1 != null) {
                                    try {
                                        cursor1.close();
                                        goto label_140;
                                    label_132:
                                        throwable3 = throwable5;
                                        cursor2 = cursor1;
                                    label_134:
                                        if(cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw throwable3;
                                    label_137:
                                        if(z4) {
                                            goto label_106;
                                        }
                                        if(cursor1 != null) {
                                            cursor1.close();
                                        }
                                    label_140:
                                        if(zzks$zza0.zzc != null && !zzks$zza0.zzc.isEmpty()) {
                                            com.google.android.gms.internal.measurement.zzbr.zzg.zza zzbr$zzg$zza0 = ((com.google.android.gms.internal.measurement.zzbr.zzg.zza)zzks$zza0.zza.zzbm()).zzc();
                                            boolean z5 = this.zzj.zzb().zze(zzks$zza0.zza.zzx(), zzap.zzbc);
                                            int v5 = 0;
                                            long v6 = 0L;
                                            int v7 = -1;
                                            boolean z6 = false;
                                            int v8 = 0;
                                            int v9 = -1;
                                            com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza1 = null;
                                            com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza2 = null;
                                            while(true) {
                                                z7 = z6;
                                                if(v5 >= zzks$zza0.zzc.size()) {
                                                    break;
                                                }
                                                com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza3 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza)((zzc)zzks$zza0.zzc.get(v5)).zzbm();
                                                zzgk zzgk0 = this.zzc();
                                                String s6 = zzbr$zzc$zza3.zzd();
                                                if(zzgk0.zzb(zzks$zza0.zza.zzx(), s6)) {
                                                    this.zzj.zzr().zzi().zza("Dropping blacklisted raw event. appId", zzfj.zza(zzks$zza0.zza.zzx()), this.zzj.zzj().zza(zzbr$zzc$zza3.zzd()));
                                                    if(!this.zzc().zzg(zzks$zza0.zza.zzx()) && !this.zzc().zzh(zzks$zza0.zza.zzx()) && !"_err".equals(zzbr$zzc$zza3.zzd())) {
                                                        zzla zzla0 = this.zzj.zzi();
                                                        String s7 = zzbr$zzc$zza3.zzd();
                                                        zzla0.zza(zzks$zza0.zza.zzx(), 11, "_ev", s7, 0);
                                                    }
                                                    z8 = z5;
                                                    v10 = v5;
                                                    v11 = v6;
                                                    v12 = v8;
                                                }
                                                else {
                                                    zzgk zzgk1 = this.zzc();
                                                    String s8 = zzbr$zzc$zza3.zzd();
                                                    boolean z9 = zzgk1.zzc(zzks$zza0.zza.zzx(), s8);
                                                    if(z9) {
                                                        v13 = v5;
                                                        v14 = v6;
                                                    label_187:
                                                        int v17 = 0;
                                                        int v18 = 0;
                                                        int v19 = 0;
                                                        while(true) {
                                                            z8 = z5;
                                                            if(v17 >= zzbr$zzc$zza3.zzb()) {
                                                                break;
                                                            }
                                                            if("_c".equals(zzbr$zzc$zza3.zza(v17).zzb())) {
                                                                v20 = v9;
                                                                zzbr$zzc$zza3.zza(v17, ((zze)(((zzfd)((com.google.android.gms.internal.measurement.zzbr.zze.zza)zzbr$zzc$zza3.zza(v17).zzbm()).zza(1L).zzu()))));
                                                                v18 = 1;
                                                            }
                                                            else {
                                                                v20 = v9;
                                                                if("_r".equals(zzbr$zzc$zza3.zza(v17).zzb())) {
                                                                    zzbr$zzc$zza3.zza(v17, ((zze)(((zzfd)((com.google.android.gms.internal.measurement.zzbr.zze.zza)zzbr$zzc$zza3.zza(v17).zzbm()).zza(1L).zzu()))));
                                                                    v19 = 1;
                                                                }
                                                            }
                                                            ++v17;
                                                            z5 = z8;
                                                            v9 = v20;
                                                        }
                                                        v16 = v9;
                                                        if(v18 == 0 && (z9)) {
                                                            this.zzj.zzr().zzx().zza("Marking event as conversion", this.zzj.zzj().zza(zzbr$zzc$zza3.zzd()));
                                                            zzbr$zzc$zza3.zza(zze.zzk().zza("_c").zza(1L));
                                                        }
                                                        if(v19 == 0) {
                                                            this.zzj.zzr().zzx().zza("Marking event as real-time", this.zzj.zzj().zza(zzbr$zzc$zza3.zzd()));
                                                            zzbr$zzc$zza3.zza(zze.zzk().zza("_r").zza(1L));
                                                        }
                                                        if(this.zze().zza(this.zzx(), zzks$zza0.zza.zzx(), false, false, false, false, true).zze > ((long)this.zzj.zzb().zzb(zzks$zza0.zza.zzx()))) {
                                                            zzks.zza(zzbr$zzc$zza3, "_r");
                                                        }
                                                        else {
                                                            z7 = true;
                                                        }
                                                        if((zzla.zza(zzbr$zzc$zza3.zzd())) && (z9) && this.zze().zza(this.zzx(), zzks$zza0.zza.zzx(), false, false, true, false, false).zzc > ((long)this.zzj.zzb().zzb(zzks$zza0.zza.zzx(), zzap.zzm))) {
                                                            this.zzj.zzr().zzi().zza("Too many conversions. Not logging as conversion. appId", zzfj.zza(zzks$zza0.zza.zzx()));
                                                            int v22 = 0;
                                                            com.google.android.gms.internal.measurement.zzbr.zze.zza zzbr$zze$zza0 = null;
                                                            int v23 = -1;
                                                            for(int v21 = 0; v21 < zzbr$zzc$zza3.zzb(); ++v21) {
                                                                zze zzbr$zze0 = zzbr$zzc$zza3.zza(v21);
                                                                if("_c".equals(zzbr$zze0.zzb())) {
                                                                    zzbr$zze$zza0 = (com.google.android.gms.internal.measurement.zzbr.zze.zza)zzbr$zze0.zzbm();
                                                                    v23 = v21;
                                                                }
                                                                else if("_err".equals(zzbr$zze0.zzb())) {
                                                                    v22 = 1;
                                                                }
                                                            }
                                                            if(v22 != 0 && zzbr$zze$zza0 != null) {
                                                                zzbr$zzc$zza3.zzb(v23);
                                                            }
                                                            else if(zzbr$zze$zza0 == null) {
                                                                this.zzj.zzr().zzf().zza("Did not find conversion parameter. appId", zzfj.zza(zzks$zza0.zza.zzx()));
                                                            }
                                                            else {
                                                                zzbr$zzc$zza3.zza(v23, ((zze)(((zzfd)((com.google.android.gms.internal.measurement.zzbr.zze.zza)(((com.google.android.gms.internal.measurement.zzfd.zzb)zzbr$zze$zza0.clone()))).zza("_err").zza(10L).zzu()))));
                                                            }
                                                        }
                                                    }
                                                    else {
                                                        this.zzh();
                                                        String s9 = zzbr$zzc$zza3.zzd();
                                                        Preconditions.checkNotEmpty(s9);
                                                        v13 = v5;
                                                        v14 = v6;
                                                        switch(s9) {
                                                            case "_in": 
                                                            case "_ug": 
                                                            case "_ui": {
                                                                goto label_180;
                                                            }
                                                        }
                                                        int v15 = 0;
                                                        goto label_181;
                                                    label_180:
                                                        v15 = 1;
                                                    label_181:
                                                        if(v15 != 0) {
                                                            goto label_187;
                                                        }
                                                        z8 = z5;
                                                        v16 = v9;
                                                    }
                                                    if(z9) {
                                                        ArrayList arrayList0 = new ArrayList(zzbr$zzc$zza3.zza());
                                                        int v25 = -1;
                                                        int v26 = -1;
                                                        for(int v24 = 0; v24 < arrayList0.size(); ++v24) {
                                                            if("value".equals(((zze)arrayList0.get(v24)).zzb())) {
                                                                v25 = v24;
                                                            }
                                                            else if("currency".equals(((zze)arrayList0.get(v24)).zzb())) {
                                                                v26 = v24;
                                                            }
                                                        }
                                                        if(v25 != -1) {
                                                            if(!((zze)arrayList0.get(v25)).zze() && !((zze)arrayList0.get(v25)).zzg()) {
                                                                this.zzj.zzr().zzk().zza("Value must be specified with a numeric type.");
                                                                zzbr$zzc$zza3.zzb(v25);
                                                                zzks.zza(zzbr$zzc$zza3, "_c");
                                                                zzks.zza(zzbr$zzc$zza3, 18, "value");
                                                            }
                                                            else if(v26 == -1) {
                                                            label_268:
                                                                this.zzj.zzr().zzk().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                                                zzbr$zzc$zza3.zzb(v25);
                                                                zzks.zza(zzbr$zzc$zza3, "_c");
                                                                zzks.zza(zzbr$zzc$zza3, 19, "currency");
                                                            }
                                                            else {
                                                                String s10 = ((zze)arrayList0.get(v26)).zzd();
                                                                if(s10.length() != 3) {
                                                                    goto label_268;
                                                                }
                                                                int v27 = 0;
                                                                while(v27 < s10.length()) {
                                                                    int v28 = s10.codePointAt(v27);
                                                                    if(!Character.isLetter(v28)) {
                                                                        goto label_268;
                                                                    }
                                                                    v27 += Character.charCount(v28);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if(this.zzj.zzb().zze(zzks$zza0.zza.zzx(), zzap.zzbb)) {
                                                        if("_e".equals(zzbr$zzc$zza3.zzd())) {
                                                            this.zzh();
                                                            if(zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza3.zzu()))), "_fr") != null) {
                                                                goto label_325;
                                                            }
                                                            if(zzbr$zzc$zza2 != null && Math.abs(zzbr$zzc$zza2.zzf() - zzbr$zzc$zza3.zzf()) <= 1000L) {
                                                                com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza4 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza)(((com.google.android.gms.internal.measurement.zzfd.zzb)zzbr$zzc$zza2.clone()));
                                                                if(!this.zza(zzbr$zzc$zza3, zzbr$zzc$zza4)) {
                                                                    zzbr$zzc$zza1 = zzbr$zzc$zza3;
                                                                    v29 = v8;
                                                                    goto label_326;
                                                                }
                                                                zzbr$zzg$zza0.zza(v7, zzbr$zzc$zza4);
                                                                v29 = v16;
                                                                zzbr$zzc$zza1 = null;
                                                                zzbr$zzc$zza2 = null;
                                                                goto label_326;
                                                            }
                                                            zzbr$zzc$zza1 = zzbr$zzc$zza3;
                                                            v29 = v8;
                                                            goto label_326;
                                                        }
                                                        if("_vs".equals(zzbr$zzc$zza3.zzd())) {
                                                            this.zzh();
                                                            if(zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza3.zzu()))), "_et") != null) {
                                                                goto label_325;
                                                            }
                                                            if(zzbr$zzc$zza1 != null && Math.abs(zzbr$zzc$zza1.zzf() - zzbr$zzc$zza3.zzf()) <= 1000L) {
                                                                com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza5 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza)(((com.google.android.gms.internal.measurement.zzfd.zzb)zzbr$zzc$zza1.clone()));
                                                                if(!this.zza(zzbr$zzc$zza5, zzbr$zzc$zza3)) {
                                                                    v29 = v16;
                                                                    zzbr$zzc$zza2 = zzbr$zzc$zza3;
                                                                    v7 = v8;
                                                                    goto label_326;
                                                                }
                                                                v29 = v16;
                                                                zzbr$zzg$zza0.zza(v29, zzbr$zzc$zza5);
                                                                zzbr$zzc$zza1 = null;
                                                                zzbr$zzc$zza2 = null;
                                                                goto label_326;
                                                            }
                                                            v29 = v16;
                                                            zzbr$zzc$zza2 = zzbr$zzc$zza3;
                                                            v7 = v8;
                                                            goto label_326;
                                                        }
                                                        v29 = v16;
                                                        if((this.zzj.zzb().zze(zzks$zza0.zza.zzx(), zzap.zzcl)) && ("_ab".equals(zzbr$zzc$zza3.zzd()))) {
                                                            this.zzh();
                                                            if(zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza3.zzu()))), "_et") == null && zzbr$zzc$zza1 != null && Math.abs(zzbr$zzc$zza1.zzf() - zzbr$zzc$zza3.zzf()) <= 4000L) {
                                                                com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza6 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza)(((com.google.android.gms.internal.measurement.zzfd.zzb)zzbr$zzc$zza1.clone()));
                                                                this.zzb(zzbr$zzc$zza6, zzbr$zzc$zza3);
                                                                Preconditions.checkArgument("_e".equals(zzbr$zzc$zza6.zzd()));
                                                                this.zzh();
                                                                zze zzbr$zze1 = zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza6.zzu()))), "_sn");
                                                                this.zzh();
                                                                zze zzbr$zze2 = zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza6.zzu()))), "_sc");
                                                                this.zzh();
                                                                zze zzbr$zze3 = zzkw.zza(((zzc)(((zzfd)zzbr$zzc$zza6.zzu()))), "_si");
                                                                String s11 = zzbr$zze1 == null ? "" : zzbr$zze1.zzd();
                                                                if(!TextUtils.isEmpty(s11)) {
                                                                    this.zzh().zza(zzbr$zzc$zza3, "_sn", s11);
                                                                }
                                                                String s12 = zzbr$zze2 == null ? "" : zzbr$zze2.zzd();
                                                                if(!TextUtils.isEmpty(s12)) {
                                                                    this.zzh().zza(zzbr$zzc$zza3, "_sc", s12);
                                                                }
                                                                if(zzbr$zze3 != null) {
                                                                    this.zzh().zza(zzbr$zzc$zza3, "_si", Long.valueOf(zzbr$zze3.zzf()));
                                                                }
                                                                zzbr$zzg$zza0.zza(v29, zzbr$zzc$zza6);
                                                                zzbr$zzc$zza1 = null;
                                                            }
                                                        }
                                                    }
                                                    else {
                                                    label_325:
                                                        v29 = v16;
                                                    }
                                                label_326:
                                                    if(!z8 && ("_e".equals(zzbr$zzc$zza3.zzd()))) {
                                                        if(zzbr$zzc$zza3.zzb() == 0) {
                                                            this.zzj.zzr().zzi().zza("Engagement event does not contain any parameters. appId", zzfj.zza(zzks$zza0.zza.zzx()));
                                                            goto label_336;
                                                        }
                                                        Long long0 = (Long)this.zzh().zzb(((zzc)(((zzfd)zzbr$zzc$zza3.zzu()))), "_et");
                                                        if(long0 == null) {
                                                            this.zzj.zzr().zzi().zza("Engagement event does not include duration. appId", zzfj.zza(zzks$zza0.zza.zzx()));
                                                            goto label_336;
                                                        }
                                                        v11 = v14 + ((long)long0);
                                                    }
                                                    else {
                                                    label_336:
                                                        v11 = v14;
                                                    }
                                                    v10 = v13;
                                                    zzks$zza0.zzc.set(v10, ((zzc)(((zzfd)zzbr$zzc$zza3.zzu()))));
                                                    v12 = v8 + 1;
                                                    zzbr$zzg$zza0.zza(zzbr$zzc$zza3);
                                                    v9 = v29;
                                                }
                                                v5 = v10 + 1;
                                                v6 = v11;
                                                z6 = z7;
                                                z5 = z8;
                                                v8 = v12;
                                            }
                                            if(z5) {
                                                int v30 = v8;
                                                v31 = v6;
                                                int v32 = 0;
                                                while(v32 < v30) {
                                                    zzc zzbr$zzc0 = zzbr$zzg$zza0.zzb(v32);
                                                    if("_e".equals(zzbr$zzc0.zzc())) {
                                                        this.zzh();
                                                        if(zzkw.zza(zzbr$zzc0, "_fr") == null) {
                                                            goto label_361;
                                                        }
                                                        zzbr$zzg$zza0.zzc(v32);
                                                        --v30;
                                                        --v32;
                                                    }
                                                    else {
                                                    label_361:
                                                        this.zzh();
                                                        zze zzbr$zze4 = zzkw.zza(zzbr$zzc0, "_et");
                                                        if(zzbr$zze4 != null) {
                                                            Long long1 = zzbr$zze4.zze() ? zzbr$zze4.zzf() : null;
                                                            if(long1 != null && ((long)long1) > 0L) {
                                                                v31 += (long)long1;
                                                            }
                                                        }
                                                    }
                                                    ++v32;
                                                }
                                            }
                                            else {
                                                v31 = v6;
                                            }
                                            this.zza(zzbr$zzg$zza0, v31, false);
                                            String s13 = zzbr$zzg$zza0.zzj();
                                            boolean z10 = this.zzj.zzb().zze(s13, zzap.zzbo);
                                            if(z10) {
                                                for(Object object0: zzbr$zzg$zza0.zza()) {
                                                    if(!"_s".equals(((zzc)object0).zzc())) {
                                                        continue;
                                                    }
                                                    v33 = 1;
                                                    goto label_381;
                                                }
                                                v33 = 0;
                                            label_381:
                                                if(v33 != 0) {
                                                    this.zze().zzb(zzbr$zzg$zza0.zzj(), "_se");
                                                }
                                                if(zzmv.zzb()) {
                                                    String s14 = zzbr$zzg$zza0.zzj();
                                                    if(!this.zzj.zzb().zze(s14, zzap.zzbp) || zzkw.zza(zzbr$zzg$zza0, "_sid") >= 0) {
                                                        goto label_394;
                                                    }
                                                    int v34 = zzkw.zza(zzbr$zzg$zza0, "_se");
                                                    if(v34 >= 0) {
                                                        zzbr$zzg$zza0.zze(v34);
                                                        if((zzkz.zzb()) && (this.zzj.zzb().zze(zzks$zza0.zza.zzx(), zzap.zzcy))) {
                                                            this.zzj.zzr().zzf().zza("Session engagement user property is in the bundle without session ID. appId", zzfj.zza(zzks$zza0.zza.zzx()));
                                                        }
                                                        else {
                                                            this.zzj.zzr().zzi().zza("Session engagement user property is in the bundle without session ID. appId", zzfj.zza(zzks$zza0.zza.zzx()));
                                                        }
                                                    }
                                                }
                                                else {
                                                label_394:
                                                    this.zza(zzbr$zzg$zza0, v31, true);
                                                }
                                            }
                                            else {
                                                String s15 = zzbr$zzg$zza0.zzj();
                                                if(this.zzj.zzb().zze(s15, zzap.zzbr)) {
                                                    this.zze().zzb(zzbr$zzg$zza0.zzj(), "_se");
                                                }
                                            }
                                            String s16 = zzbr$zzg$zza0.zzj();
                                            if(this.zzj.zzb().zze(s16, zzap.zzbd)) {
                                                zzkw zzkw0 = this.zzh();
                                                zzkw0.zzr().zzx().zza("Checking account type status for ad personalization signals");
                                                if(zzkw0.zzj().zze(zzbr$zzg$zza0.zzj())) {
                                                    com.google.android.gms.measurement.internal.zzg zzg0 = zzkw0.zzi().zzb(zzbr$zzg$zza0.zzj());
                                                    if(zzg0 != null && (zzg0.zzaf()) && (zzkw0.zzl().zzj())) {
                                                        zzkw0.zzr().zzw().zza("Turning off ad personalization due to account type");
                                                        zzk zzbr$zzk0 = (zzk)(((zzfd)zzk.zzj().zza("_npa").zza(zzkw0.zzl().zzh()).zzb(1L).zzu()));
                                                        int v35 = 0;
                                                        while(v35 < zzbr$zzg$zza0.zze()) {
                                                            if("_npa".equals(zzbr$zzg$zza0.zzd(v35).zzc())) {
                                                                zzbr$zzg$zza0.zza(v35, zzbr$zzk0);
                                                                v36 = 1;
                                                                goto label_417;
                                                            }
                                                            ++v35;
                                                        }
                                                        v36 = 0;
                                                    label_417:
                                                        if(v36 == 0) {
                                                            zzbr$zzg$zza0.zza(zzbr$zzk0);
                                                        }
                                                    }
                                                }
                                            }
                                            String s17 = zzbr$zzg$zza0.zzj();
                                            if(this.zzj.zzb().zze(s17, zzap.zzcg)) {
                                                zzks.zza(zzbr$zzg$zza0);
                                            }
                                            zzbr$zzg$zza0.zzm().zzc(this.zzf().zza(zzbr$zzg$zza0.zzj(), zzbr$zzg$zza0.zza(), zzbr$zzg$zza0.zzd(), Long.valueOf(zzbr$zzg$zza0.zzf()), Long.valueOf(zzbr$zzg$zza0.zzg())));
                                            if(this.zzj.zzb().zzg(zzks$zza0.zza.zzx())) {
                                                HashMap hashMap0 = new HashMap();
                                                ArrayList arrayList1 = new ArrayList();
                                                SecureRandom secureRandom0 = this.zzj.zzi().zzh();
                                                int v37 = 0;
                                                while(v37 < zzbr$zzg$zza0.zzb()) {
                                                    com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza7 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza)zzbr$zzg$zza0.zzb(v37).zzbm();
                                                    if(zzbr$zzc$zza7.zzd().equals("_ep")) {
                                                        String s18 = (String)this.zzh().zzb(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))), "_en");
                                                        zzaj zzaj0 = (zzaj)hashMap0.get(s18);
                                                        if(zzaj0 == null) {
                                                            zzaj0 = this.zze().zza(zzks$zza0.zza.zzx(), s18);
                                                            hashMap0.put(s18, zzaj0);
                                                        }
                                                        if(zzaj0.zzi == null) {
                                                            if(((long)zzaj0.zzj) > 1L) {
                                                                this.zzh().zza(zzbr$zzc$zza7, "_sr", zzaj0.zzj);
                                                            }
                                                            if(zzaj0.zzk != null && (zzaj0.zzk.booleanValue())) {
                                                                this.zzh().zza(zzbr$zzc$zza7, "_efs", Long.valueOf(1L));
                                                            }
                                                            arrayList1.add(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))));
                                                        }
                                                        zzbr$zzg$zza0.zza(v37, zzbr$zzc$zza7);
                                                        goto label_499;
                                                    }
                                                    else {
                                                        long v38 = this.zzc().zzf(zzks$zza0.zza.zzx());
                                                        this.zzj.zzi();
                                                        long v39 = zzla.zza(zzbr$zzc$zza7.zzf(), v38);
                                                        zzc zzbr$zzc1 = (zzc)(((zzfd)zzbr$zzc$zza7.zzu()));
                                                        Long long2 = (long)1L;
                                                        if(!TextUtils.isEmpty("_dbg") && long2 != null) {
                                                            Iterator iterator1 = zzbr$zzc1.zza().iterator();
                                                            while(true) {
                                                                if(!iterator1.hasNext()) {
                                                                    goto label_461;
                                                                }
                                                                Object object1 = iterator1.next();
                                                                zze zzbr$zze5 = (zze)object1;
                                                                if("_dbg".equals(zzbr$zze5.zzb())) {
                                                                    if((!(long2 instanceof Long) || !long2.equals(Long.valueOf(zzbr$zze5.zzf()))) && (!(long2 instanceof String) || !long2.equals(zzbr$zze5.zzd())) && (!(long2 instanceof Double) || !long2.equals(Double.valueOf(zzbr$zze5.zzh())))) {
                                                                        goto label_461;
                                                                    }
                                                                    v40 = 1;
                                                                    break;
                                                                }
                                                                iterator1 = iterator1;
                                                            }
                                                        }
                                                        else {
                                                        label_461:
                                                            zzgk zzgk2 = this.zzc();
                                                            String s19 = zzbr$zzc$zza7.zzd();
                                                            v40 = zzgk2.zzd(zzks$zza0.zza.zzx(), s19);
                                                        }
                                                        if(v40 <= 0) {
                                                            this.zzj.zzr().zzi().zza("Sample rate must be positive. event, rate", zzbr$zzc$zza7.zzd(), Integer.valueOf(v40));
                                                            arrayList1.add(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))));
                                                            zzbr$zzg$zza0.zza(v37, zzbr$zzc$zza7);
                                                            goto label_499;
                                                        }
                                                        zzaj zzaj1 = (zzaj)hashMap0.get(zzbr$zzc$zza7.zzd());
                                                        if(zzaj1 == null) {
                                                            zzac zzac1 = this.zze();
                                                            v41 = v38;
                                                            String s20 = zzbr$zzc$zza7.zzd();
                                                            zzaj1 = zzac1.zza(zzks$zza0.zza.zzx(), s20);
                                                            if(zzaj1 == null) {
                                                                zzfl zzfl0 = this.zzj.zzr().zzi();
                                                                String s21 = zzbr$zzc$zza7.zzd();
                                                                zzfl0.zza("Event being bundled has no eventAggregate. appId, eventName", zzks$zza0.zza.zzx(), s21);
                                                                if(this.zzj.zzb().zze(zzks$zza0.zza.zzx(), zzap.zzbn)) {
                                                                    String s22 = zzbr$zzc$zza7.zzd();
                                                                    long v42 = zzbr$zzc$zza7.zzf();
                                                                    zzaj2 = new zzaj(zzks$zza0.zza.zzx(), s22, 1L, 1L, 1L, v42, 0L, null, null, null, null);
                                                                }
                                                                else {
                                                                    String s23 = zzbr$zzc$zza7.zzd();
                                                                    long v43 = zzbr$zzc$zza7.zzf();
                                                                    zzaj2 = new zzaj(zzks$zza0.zza.zzx(), s23, 1L, 1L, v43, 0L, null, null, null, null);
                                                                }
                                                                zzaj1 = zzaj2;
                                                            }
                                                        }
                                                        else {
                                                            v41 = v38;
                                                        }
                                                        Long long3 = (Long)this.zzh().zzb(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))), "_eid");
                                                        Boolean boolean0 = Boolean.valueOf(long3 != null);
                                                        if(v40 == 1) {
                                                            arrayList1.add(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))));
                                                            if((boolean0.booleanValue()) && (zzaj1.zzi != null || zzaj1.zzj != null || zzaj1.zzk != null)) {
                                                                hashMap0.put(zzbr$zzc$zza7.zzd(), zzaj1.zza(null, null, null));
                                                            }
                                                            zzbr$zzg$zza0.zza(v37, zzbr$zzc$zza7);
                                                        label_499:
                                                            zzks$zza1 = zzks$zza0;
                                                            zzbr$zzg$zza1 = zzbr$zzg$zza0;
                                                            secureRandom1 = secureRandom0;
                                                            v44 = v37;
                                                            goto label_538;
                                                        }
                                                        if(secureRandom0.nextInt(v40) == 0) {
                                                            zzks$zza1 = zzks$zza0;
                                                            this.zzh().zza(zzbr$zzc$zza7, "_sr", Long.valueOf(v40));
                                                            arrayList1.add(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))));
                                                            if(boolean0.booleanValue()) {
                                                                zzaj1 = zzaj1.zza(null, Long.valueOf(v40), null);
                                                            }
                                                            hashMap0.put(zzbr$zzc$zza7.zzd(), zzaj1.zza(zzbr$zzc$zza7.zzf(), v39));
                                                            secureRandom1 = secureRandom0;
                                                            v44 = v37;
                                                            zzbr$zzg$zza1 = zzbr$zzg$zza0;
                                                        }
                                                        else {
                                                            zzks$zza1 = zzks$zza0;
                                                            if(zzaj1.zzh == null) {
                                                                this.zzj.zzi();
                                                                secureRandom1 = secureRandom0;
                                                                v46 = v37;
                                                                v45 = zzla.zza(zzbr$zzc$zza7.zzg(), v41);
                                                            }
                                                            else {
                                                                v45 = (long)zzaj1.zzh;
                                                                secureRandom1 = secureRandom0;
                                                                v46 = v37;
                                                            }
                                                            if(v45 != v39) {
                                                                this.zzh().zza(zzbr$zzc$zza7, "_efs", Long.valueOf(1L));
                                                                this.zzh().zza(zzbr$zzc$zza7, "_sr", Long.valueOf(v40));
                                                                arrayList1.add(((zzc)(((zzfd)zzbr$zzc$zza7.zzu()))));
                                                                if(boolean0.booleanValue()) {
                                                                    zzaj1 = zzaj1.zza(null, Long.valueOf(v40), Boolean.valueOf(true));
                                                                }
                                                                hashMap0.put(zzbr$zzc$zza7.zzd(), zzaj1.zza(zzbr$zzc$zza7.zzf(), v39));
                                                            }
                                                            else if(boolean0.booleanValue()) {
                                                                hashMap0.put(zzbr$zzc$zza7.zzd(), zzaj1.zza(long3, null, null));
                                                            }
                                                            zzbr$zzg$zza1 = zzbr$zzg$zza0;
                                                            v44 = v46;
                                                        }
                                                        zzbr$zzg$zza1.zza(v44, zzbr$zzc$zza7);
                                                    }
                                                label_538:
                                                    v37 = v44 + 1;
                                                    zzbr$zzg$zza0 = zzbr$zzg$zza1;
                                                    secureRandom0 = secureRandom1;
                                                    zzks$zza0 = zzks$zza1;
                                                }
                                                zzks$zza2 = zzks$zza0;
                                                zzbr$zzg$zza2 = zzbr$zzg$zza0;
                                                if(arrayList1.size() < zzbr$zzg$zza2.zzb()) {
                                                    zzbr$zzg$zza2.zzc().zza(arrayList1);
                                                }
                                                for(Object object2: hashMap0.entrySet()) {
                                                    this.zze().zza(((zzaj)((Map.Entry)object2).getValue()));
                                                }
                                            }
                                            else {
                                                zzks$zza2 = zzks$zza0;
                                                zzbr$zzg$zza2 = zzbr$zzg$zza0;
                                            }
                                            String s24 = zzbr$zzg$zza2.zzj();
                                            if(!this.zzj.zzb().zze(s24, zzap.zzcg)) {
                                                zzks.zza(zzbr$zzg$zza2);
                                            }
                                            String s25 = zzks$zza2.zza.zzx();
                                            com.google.android.gms.measurement.internal.zzg zzg1 = this.zze().zzb(s25);
                                            if(zzg1 == null) {
                                                this.zzj.zzr().zzf().zza("Bundling raw events w/o app info. appId", zzfj.zza(zzks$zza2.zza.zzx()));
                                            }
                                            else if(zzbr$zzg$zza2.zzb() > 0) {
                                                long v47 = zzg1.zzk();
                                                if(v47 == 0L) {
                                                    zzbr$zzg$zza2.zzi();
                                                }
                                                else {
                                                    zzbr$zzg$zza2.zze(v47);
                                                }
                                                long v48 = zzg1.zzj();
                                                if(v48 != 0L) {
                                                    v47 = v48;
                                                }
                                                if(v47 == 0L) {
                                                    zzbr$zzg$zza2.zzh();
                                                }
                                                else {
                                                    zzbr$zzg$zza2.zzd(v47);
                                                }
                                                zzg1.zzv();
                                                zzbr$zzg$zza2.zzg(((int)zzg1.zzs()));
                                                zzg1.zza(zzbr$zzg$zza2.zzf());
                                                zzg1.zzb(zzbr$zzg$zza2.zzg());
                                                String s26 = zzg1.zzad();
                                                if(s26 == null) {
                                                    zzbr$zzg$zza2.zzk();
                                                }
                                                else {
                                                    zzbr$zzg$zza2.zzj(s26);
                                                }
                                                this.zze().zza(zzg1);
                                            }
                                            if(zzbr$zzg$zza2.zzb() > 0) {
                                                zzb zzbo$zzb0 = this.zzc().zza(zzks$zza2.zza.zzx());
                                                if(zzbo$zzb0 != null && (zzbo$zzb0.zza())) {
                                                    zzbr$zzg$zza2.zzi(zzbo$zzb0.zzb());
                                                }
                                                else if(TextUtils.isEmpty(zzks$zza2.zza.zzam())) {
                                                    zzbr$zzg$zza2.zzi(-1L);
                                                }
                                                else {
                                                    this.zzj.zzr().zzi().zza("Did not find measurement config or missing version info. appId", zzfj.zza(zzks$zza2.zza.zzx()));
                                                }
                                                this.zze().zza(((zzg)(((zzfd)zzbr$zzg$zza2.zzu()))), z7);
                                            }
                                            zzac zzac2 = this.zze();
                                            List list0 = zzks$zza2.zzb;
                                            Preconditions.checkNotNull(list0);
                                            zzac2.zzd();
                                            zzac2.zzak();
                                            StringBuilder stringBuilder0 = new StringBuilder("rowid in (");
                                            for(int v49 = 0; v49 < list0.size(); ++v49) {
                                                if(v49 != 0) {
                                                    stringBuilder0.append(",");
                                                }
                                                stringBuilder0.append(((Long)list0.get(v49)).longValue());
                                            }
                                            stringBuilder0.append(")");
                                            int v50 = zzac2.c_().delete("raw_events", stringBuilder0.toString(), null);
                                            if(v50 != list0.size()) {
                                                zzac2.zzr().zzf().zza("Deleted fewer rows from raw events table than expected", Integer.valueOf(v50), Integer.valueOf(list0.size()));
                                            }
                                            zzac zzac3 = this.zze();
                                            SQLiteDatabase sQLiteDatabase1 = zzac3.c_();
                                            try {
                                                sQLiteDatabase1.execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{s25, s25});
                                            }
                                            catch(SQLiteException sQLiteException3) {
                                                zzac3.zzr().zzf().zza("Failed to remove unused event metadata. appId", zzfj.zza(s25), sQLiteException3);
                                            }
                                            this.zze().b_();
                                            goto label_621;
                                        }
                                        goto label_623;
                                    }
                                    catch(Throwable throwable0) {
                                        this.zze().zzh();
                                        throw throwable0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        goto label_140;
    label_621:
        this.zze().zzh();
        return true;
        try {
        label_623:
            this.zze().b_();
        }
        catch(Throwable throwable0) {
            this.zze().zzh();
            throw throwable0;
        }
        this.zze().zzh();
        return false;
    }

    protected final void zza() {
    }

    final void zza(int v, Throwable throwable0, byte[] arr_b, String s) {
        zzac zzac0;
        List list0;
        this.zzw();
        this.zzk();
        if(arr_b == null) {
            try {
                arr_b = new byte[0];
                list0 = this.zzv;
                this.zzv = null;
                goto label_6;
            }
            catch(Throwable throwable1) {
                this.zzr = false;
                this.zzaa();
                throw throwable1;
            }
        }
        list0 = this.zzv;
        this.zzv = null;
    label_6:
        int v1 = 1;
        switch(v) {
            case 200: 
            case 204: {
                if(throwable0 != null) {
                    goto label_50;
                }
                try {
                    this.zzj.zzc().zzc.zza(this.zzj.zzm().currentTimeMillis());
                    this.zzj.zzc().zzd.zza(0L);
                    this.zzz();
                    this.zzj.zzr().zzx().zza("Successful upload. Got network response. code, size", Integer.valueOf(v), Integer.valueOf(arr_b.length));
                    this.zze().zzf();
                }
                catch(SQLiteException sQLiteException0) {
                    goto label_46;
                }
                catch(Throwable throwable1) {
                    this.zzr = false;
                    this.zzaa();
                    throw throwable1;
                }
                try {
                    Iterator iterator0 = list0.iterator();
                    while(true) {
                    label_16:
                        if(!iterator0.hasNext()) {
                            goto label_31;
                        }
                        Object object0 = iterator0.next();
                        Long long0 = (Long)object0;
                        try {
                            zzac0 = this.zze();
                            zzac0.zzd();
                            zzac0.zzak();
                            SQLiteDatabase sQLiteDatabase0 = zzac0.c_();
                        }
                        catch(SQLiteException sQLiteException1) {
                            goto label_29;
                        }
                        try {
                            if(sQLiteDatabase0.delete("queue", "rowid=?", new String[]{String.valueOf(long0.longValue())}) == 1) {
                                goto label_16;
                            }
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                        }
                        catch(SQLiteException sQLiteException2) {
                            break;
                        }
                    }
                }
                catch(Throwable throwable2) {
                    goto label_34;
                }
                try {
                    zzac0.zzr().zzf().zza("Failed to delete a bundle in a queue table", sQLiteException2);
                    throw sQLiteException2;
                }
                catch(SQLiteException sQLiteException1) {
                }
                catch(Throwable throwable2) {
                    goto label_34;
                }
                try {
                label_29:
                    if(this.zzw != null && (this.zzw.contains(long0))) {
                        goto label_16;
                    }
                    throw sQLiteException1;
                label_31:
                    this.zze().b_();
                    goto label_36;
                }
                catch(Throwable throwable2) {
                    try {
                    label_34:
                        this.zze().zzh();
                        throw throwable2;
                    label_36:
                        this.zze().zzh();
                        this.zzw = null;
                        if((this.zzd().zzf()) && (this.zzy())) {
                            this.zzl();
                        }
                        else {
                            this.zzx = -1L;
                            this.zzz();
                        }
                        this.zzm = 0L;
                        goto label_63;
                    }
                    catch(SQLiteException sQLiteException0) {
                    }
                    catch(Throwable throwable1) {
                        this.zzr = false;
                        this.zzaa();
                        throw throwable1;
                    }
                }
                try {
                label_46:
                    this.zzj.zzr().zzf().zza("Database error while trying to delete uploaded bundles", sQLiteException0);
                    this.zzm = this.zzj.zzm().elapsedRealtime();
                    this.zzj.zzr().zzx().zza("Disable upload, time", Long.valueOf(this.zzm));
                    goto label_63;
                label_50:
                    this.zzj.zzr().zzx().zza("Network upload failed. Will retry later. code, error", Integer.valueOf(v), throwable0);
                    this.zzj.zzc().zzd.zza(this.zzj.zzm().currentTimeMillis());
                    switch(v) {
                        case 429: 
                        case 503: {
                            break;
                        }
                        default: {
                            v1 = 0;
                        }
                    }
                    if(v1 != 0) {
                        this.zzj.zzc().zze.zza(this.zzj.zzm().currentTimeMillis());
                    }
                    this.zze().zza(list0);
                    this.zzz();
                }
                catch(Throwable throwable1) {
                    this.zzr = false;
                    this.zzaa();
                    throw throwable1;
                }
            label_63:
                this.zzr = false;
                this.zzaa();
                return;
            }
            default: {
                goto label_50;
            }
        }
    }

    final void zza(zzan zzan0, zzm zzm0) {
    }

    final void zza(zzan zzan0, String s) {
    }

    final void zza(zzkp zzkp0) {
        ++this.zzo;
    }

    final void zza(com.google.android.gms.measurement.internal.zzkz zzkz0, zzm zzm0) {
    }

    final void zza(zzm zzm0) {
    }

    final void zza(zzv zzv0) {
        zzm zzm0 = this.zza(zzv0.zza);
        if(zzm0 != null) {
            this.zza(zzv0, zzm0);
        }
    }

    final void zza(zzv zzv0, zzm zzm0) {
    }

    final void zza(Runnable runnable0) {
    }

    final void zza(String s, int v, Throwable throwable0, byte[] arr_b, Map map0) {
    }

    final void zza(boolean z) {
    }

    private final void zzaa() {
        this.zzw();
        if(!this.zzq && !this.zzr && !this.zzs) {
            this.zzj.zzr().zzx().zza("Stopping uploading service(s)");
            List list0 = this.zzn;
            if(list0 == null) {
                return;
            }
            for(Object object0: list0) {
                ((Runnable)object0).run();
            }
            this.zzn.clear();
            return;
        }
        this.zzj.zzr().zzx().zza("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzq), Boolean.valueOf(this.zzr), Boolean.valueOf(this.zzs));
    }

    private final boolean zzab() {
    }

    private final Boolean zzb(com.google.android.gms.measurement.internal.zzg zzg0) {
        try {
            if(zzg0.zzm() == 0xFFFFFFFF80000000L) {
                String s1 = zzg0.zzc();
                String s2 = Wrappers.packageManager(this.zzj.zzn()).getPackageInfo(s1, 0).versionName;
                if(zzg0.zzl() != null && (zzg0.zzl().equals(s2))) {
                    return Boolean.valueOf(true);
                }
            }
            else {
                String s = zzg0.zzc();
                int v = Wrappers.packageManager(this.zzj.zzn()).getPackageInfo(s, 0).versionCode;
                if(zzg0.zzm() == ((long)v)) {
                    return Boolean.valueOf(true);
                }
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
        return Boolean.valueOf(false);
    }

    private final void zzb(com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza0, com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza1) {
    }

    private final void zzb(zzan zzan0, zzm zzm0) {
    }

    private static void zzb(zzkp zzkp0) {
        if(zzkp0 != null) {
            if(zzkp0.zzaj()) {
                return;
            }
            throw new IllegalStateException("Component not initialized: " + zzkp0.getClass());
        }
        throw new IllegalStateException("Upload Component not created");
    }

    public final zzx zzb() {
    }

    final void zzb(com.google.android.gms.measurement.internal.zzkz zzkz0, zzm zzm0) {
    }

    final void zzb(zzm zzm0) {
    }

    final void zzb(zzv zzv0) {
        zzm zzm0 = this.zza(zzv0.zza);
        if(zzm0 != null) {
            this.zzb(zzv0, zzm0);
        }
    }

    final void zzb(zzv zzv0, zzm zzm0) {
        Preconditions.checkNotNull(zzv0);
        Preconditions.checkNotEmpty(zzv0.zza);
        Preconditions.checkNotNull(zzv0.zzc);
        Preconditions.checkNotEmpty(zzv0.zzc.zza);
        this.zzw();
        this.zzk();
        if(!this.zze(zzm0)) {
            return;
        }
        if(!zzm0.zzh) {
            this.zzc(zzm0);
            return;
        }
        this.zze().zzf();
        try {
            this.zzc(zzm0);
            zzv zzv1 = this.zze().zzd(zzv0.zza, zzv0.zzc.zza);
            if(zzv1 == null) {
                this.zzj.zzr().zzi().zza("Conditional user property doesn\'t exist", zzfj.zza(zzv0.zza), this.zzj.zzj().zzc(zzv0.zzc.zza));
            }
            else {
                this.zzj.zzr().zzw().zza("Removing conditional user property", zzv0.zza, this.zzj.zzj().zzc(zzv0.zzc.zza));
                this.zze().zze(zzv0.zza, zzv0.zzc.zza);
                if(zzv1.zze) {
                    this.zze().zzb(zzv0.zza, zzv0.zzc.zza);
                }
                if(zzv0.zzk != null) {
                    Bundle bundle0 = zzv0.zzk.zzb == null ? null : zzv0.zzk.zzb.zzb();
                    this.zzb(this.zzj.zzi().zza(zzv0.zza, zzv0.zzk.zza, bundle0, zzv1.zzb, zzv0.zzk.zzd, true, false), zzm0);
                }
            }
            this.zze().b_();
        }
        catch(Throwable throwable0) {
            this.zze().zzh();
            throw throwable0;
        }
        this.zze().zzh();
    }

    final com.google.android.gms.measurement.internal.zzg zzc(zzm zzm0) {
    }

    public final zzgk zzc() {
    }

    public final zzfq zzd() {
        zzks.zzb(this.zzc);
        return this.zzc;
    }

    final String zzd(zzm zzm0) {
        Future future0 = this.zzj.zzq().zza(new zzkv(this, zzm0));
        try {
            return (String)future0.get(30000L, TimeUnit.MILLISECONDS);
        }
        catch(ExecutionException | InterruptedException | TimeoutException timeoutException0) {
            this.zzj.zzr().zzf().zza("Failed to get app instance id. appId", zzfj.zza(zzm0.zza), timeoutException0);
            return null;
        }
    }

    private final boolean zze(zzm zzm0) {
        return (zzll.zzb()) && (this.zzj.zzb().zze(zzm0.zza, zzap.zzch)) ? !TextUtils.isEmpty(zzm0.zzb) || !TextUtils.isEmpty(zzm0.zzv) || !TextUtils.isEmpty(zzm0.zzr) : !TextUtils.isEmpty(zzm0.zzb) || !TextUtils.isEmpty(zzm0.zzr);
    }

    public final zzac zze() {
    }

    public final zzn zzf() {
        zzks.zzb(this.zzg);
        return this.zzg;
    }

    public final zzit zzg() {
    }

    public final zzkw zzh() {
    }

    public final zzfh zzi() {
    }

    public final zzla zzj() {
    }

    final void zzk() {
    }

    final void zzl() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
    }

    final void zzo() {
    }

    final void zzp() {
        ++this.zzp;
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final zzfj zzr() {
        return this.zzj.zzr();
    }

    final zzgq zzs() {
    }

    private final zzft zzt() {
        zzft zzft0 = this.zze;
        if(zzft0 != null) {
            return zzft0;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
        return this.zzj.zzu();
    }

    private final zzko zzv() {
    }

    private final void zzw() {
    }

    private final long zzx() {
    }

    private final boolean zzy() {
    }

    private final void zzz() {
    }
}

