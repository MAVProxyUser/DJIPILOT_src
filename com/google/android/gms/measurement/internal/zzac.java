package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzbj.zzb;
import com.google.android.gms.internal.measurement.zzbj.zze;
import com.google.android.gms.internal.measurement.zzbr.zzc;
import com.google.android.gms.internal.measurement.zzbr.zzg.zza;
import com.google.android.gms.internal.measurement.zzbr.zzg;
import com.google.android.gms.internal.measurement.zzfd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

final class zzac extends zzkp {
    private static final String[] zzb;
    private static final String[] zzc;
    private static final String[] zzd;
    private static final String[] zze;
    private static final String[] zzf;
    private static final String[] zzg;
    private static final String[] zzh;
    private static final String[] zzi;
    private final zzad zzj;
    private final zzkl zzk;

    static {
        zzac.zzb = new String[]{"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
        zzac.zzc = new String[]{"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
        zzac.zzd = new String[]{"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};
        zzac.zze = new String[]{"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
        zzac.zzf = new String[]{"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
        zzac.zzg = new String[]{"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
        zzac.zzh = new String[]{"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
        zzac.zzi = new String[]{"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    }

    zzac(zzks zzks0) {
    }

    public final void b_() {
    }

    final SQLiteDatabase c_() {
        this.zzd();
        try {
            return this.zzj.getWritableDatabase();
        }
        catch(SQLiteException sQLiteException0) {
            this.zzr().zzi().zza("Error opening database", sQLiteException0);
            throw sQLiteException0;
        }
    }

    public final String d_() {
    }

    private final long zza(String s, String[] arr_s, long v) {
    }

    static zzkl zza(zzac zzac0) {
    }

    private final Object zza(Cursor cursor0, int v) {
    }

    private static void zza(ContentValues contentValues0, String s, Object object0) {
    }

    private final boolean zza(String s, int v, zzb zzbj$zzb0) {
        this.zzak();
        this.zzd();
        Preconditions.checkNotEmpty(s);
        Preconditions.checkNotNull(zzbj$zzb0);
        Integer integer0 = null;
        zzfl zzfl0 = this.zzr().zzi();
        Object object0 = zzfj.zza(s);
        Integer integer1 = v;
        if(zzbj$zzb0.zza()) {
            integer0 = zzbj$zzb0.zzb();
        }
        zzfl0.zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", object0, integer1, String.valueOf(integer0));
        return false;
    }

    private final boolean zza(String s, int v, zze zzbj$zze0) {
    }

    public final long zza(zzg zzbr$zzg0) throws IOException {
    }

    public final Pair zza(String s, Long long0) {
    }

    public final zzab zza(long v, String s, long v1, boolean z, boolean z1, boolean z2, boolean z3, boolean z4) {
    }

    public final zzab zza(long v, String s, boolean z, boolean z1, boolean z2, boolean z3, boolean z4) {
    }

    public final zzaj zza(String s, String s1) {
    }

    public final String zza(long v) {
        String s;
        Cursor cursor0;
        this.zzd();
        this.zzak();
        try {
            cursor0 = this.c_().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(v)});
        }
        catch(SQLiteException sQLiteException0) {
            cursor0 = null;
            goto label_19;
        }
        catch(Throwable throwable0) {
            cursor0 = null;
            goto label_24;
        }
        try {
            if(!cursor0.moveToFirst()) {
                this.zzr().zzx().zza("No expired configs for apps with pending events");
                goto label_12;
            }
            s = cursor0.getString(0);
            goto label_27;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_19;
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
    label_12:
        if(cursor0 != null) {
            cursor0.close();
        }
        return null;
        try {
            s = cursor0.getString(0);
            goto label_27;
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
        label_19:
            this.zzr().zzf().zza("Error selecting expired configs", sQLiteException0);
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return null;
    label_24:
        if(cursor0 != null) {
            cursor0.close();
        }
        throw throwable0;
    label_27:
        if(cursor0 != null) {
            cursor0.close();
        }
        return s;
    }

    public final List zza(String s) {
        Cursor cursor0;
        Preconditions.checkNotEmpty(s);
        this.zzd();
        this.zzak();
        List list0 = new ArrayList();
        try {
            cursor0 = this.c_().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{s}, null, null, "rowid", "1000");
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            cursor0 = null;
            goto label_36;
        }
        cursor0 = null;
        goto label_31;
        try {
        label_12:
            boolean z = cursor0.moveToFirst();
        }
        catch(SQLiteException sQLiteException0) {
            goto label_31;
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        if(!z) {
            if(cursor0 != null) {
                cursor0.close();
            }
            return list0;
        }
        try {
            do {
            label_17:
                String s1 = cursor0.getString(0);
                String s2 = cursor0.getString(1);
                if(s2 == null) {
                    s2 = "";
                }
                long v = cursor0.getLong(2);
                Object object0 = this.zza(cursor0, 3);
                if(object0 == null) {
                    this.zzr().zzf().zza("Read invalid user property value, ignoring it. appId", zzfj.zza(s));
                }
                else {
                    list0.add(new zzlb(s, s2, s1, v, object0));
                }
                boolean z1 = cursor0.moveToNext();
                goto label_39;
            }
            while(true);
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        try {
        label_31:
            this.zzr().zzf().zza("Error querying user properties. appId", zzfj.zza(s), sQLiteException0);
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return null;
    label_36:
        if(cursor0 != null) {
            cursor0.close();
        }
        throw throwable0;
    label_39:
        if(z1) {
            goto label_17;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return list0;
    }

    public final List zza(String s, int v, int v1) {
        List list2;
        zza zzbr$zzg$zza0;
        byte[] arr_b1;
        List list1;
        List list0;
        this.zzd();
        this.zzak();
        Preconditions.checkArgument(v > 0);
        Preconditions.checkArgument(v1 > 0);
        Preconditions.checkNotEmpty(s);
        Cursor cursor0 = null;
        try {
            cursor0 = this.c_().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{s}, null, null, "rowid", String.valueOf(v));
            if(!cursor0.moveToFirst()) {
                list0 = Collections.emptyList();
                goto label_9;
            }
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
            goto label_36;
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
    label_9:
        if(cursor0 != null) {
            cursor0.close();
        }
        return list0;
        try {
        label_12:
            list1 = new ArrayList();
            int v2 = 0;
            do {
            label_14:
                long v3 = cursor0.getLong(0);
                try {
                    byte[] arr_b = cursor0.getBlob(1);
                    arr_b1 = this.zzg().zzb(arr_b);
                }
                catch(IOException iOException0) {
                    this.zzr().zzf().zza("Failed to unzip queued bundle. appId", zzfj.zza(s), iOException0);
                    goto label_33;
                }
                if(list1.isEmpty()) {
                    goto label_23;
                }
                if(arr_b1.length + v2 > v1) {
                    goto label_47;
                }
                try {
                label_23:
                    zzbr$zzg$zza0 = (zza)zzkw.zza(zzg.zzbf(), arr_b1);
                }
                catch(IOException iOException1) {
                    this.zzr().zzf().zza("Failed to merge queued bundle. appId", zzfj.zza(s), iOException1);
                    goto label_33;
                }
                if(!cursor0.isNull(2)) {
                    zzbr$zzg$zza0.zzi(cursor0.getInt(2));
                }
                v2 += arr_b1.length;
                list1.add(Pair.create(((zzg)(((zzfd)zzbr$zzg$zza0.zzu()))), Long.valueOf(v3)));
            label_33:
                boolean z = cursor0.moveToNext();
                goto label_46;
            }
            while(true);
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
        try {
        label_36:
            this.zzr().zzf().zza("Error querying bundles. appId", zzfj.zza(s), sQLiteException0);
            list2 = Collections.emptyList();
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return list2;
    label_43:
        if(cursor0 != null) {
            cursor0.close();
        }
        throw throwable0;
    label_46:
        if((z) && v2 <= v1) {
            goto label_14;
        }
    label_47:
        if(cursor0 != null) {
            cursor0.close();
        }
        return list1;
    }

    public final List zza(String s, String s1, String s2) {
    }

    public final List zza(String s, String[] arr_s) {
    }

    final Map zza(String s, List list0) {
    }

    public final void zza(zzaj zzaj0) {
    }

    public final void zza(com.google.android.gms.measurement.internal.zzg zzg0) {
    }

    final void zza(List list0) {
    }

    public final boolean zza(zzg zzbr$zzg0, boolean z) {
    }

    public final boolean zza(zzak zzak0, long v, boolean z) {
    }

    public final boolean zza(zzlb zzlb0) {
    }

    public final boolean zza(zzv zzv0) {
    }

    public final boolean zza(String s, Long long0, long v, zzc zzbr$zzc0) {
    }

    public final long zzaa() {
    }

    static String[] zzab() {
    }

    static String[] zzac() {
    }

    static String[] zzad() {
    }

    static String[] zzae() {
    }

    static String[] zzaf() {
        return zzac.zze;
    }

    static String[] zzag() {
    }

    static String[] zzah() {
    }

    static String[] zzai() {
    }

    private final boolean zzam() {
    }

    private final long zzb(String s, String[] arr_s) {
    }

    public final com.google.android.gms.measurement.internal.zzg zzb(String s) {
    }

    public final List zzb(String s, String s1, String s2) {
    }

    public final void zzb(String s, String s1) {
    }

    final void zzb(String s, List list0) {
    }

    private final boolean zzc(String s, List list0) {
    }

    public final long zzc(String s) {
        Preconditions.checkNotEmpty(s);
        this.zzd();
        this.zzak();
        try {
            SQLiteDatabase sQLiteDatabase0 = this.c_();
            zzfc zzfc0 = zzap.zzo;
            return (long)sQLiteDatabase0.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{s, String.valueOf(Math.max(0, Math.min(1000000, this.zzt().zzb(s, zzfc0))))});
        }
        catch(SQLiteException sQLiteException0) {
            this.zzr().zzf().zza("Error deleting over the limit events. appId", zzfj.zza(s), sQLiteException0);
            return 0L;
        }
    }

    public final zzlb zzc(String s, String s1) {
        zzlb zzlb0;
        long v;
        Cursor cursor0;
        Preconditions.checkNotEmpty(s);
        Preconditions.checkNotEmpty(s1);
        this.zzd();
        this.zzak();
        try {
            cursor0 = this.c_().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{s, s1}, null, null, null);
            goto label_12;
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            cursor0 = null;
            goto label_35;
        }
        cursor0 = null;
        goto label_30;
        try {
        label_12:
            boolean z = cursor0.moveToFirst();
        }
        catch(SQLiteException sQLiteException0) {
            goto label_30;
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
        if(!z) {
            if(cursor0 != null) {
                cursor0.close();
            }
            return null;
        }
        try {
            v = cursor0.getLong(0);
            goto label_23;
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
        goto label_30;
        try {
        label_23:
            Object object0 = this.zza(cursor0, 1);
            zzlb0 = new zzlb(s, cursor0.getString(2), s1, v, object0);
            if(cursor0.moveToNext()) {
                this.zzr().zzf().zza("Got multiple records for user property, expected one. appId", zzfj.zza(s));
            }
            goto label_38;
        }
        catch(SQLiteException sQLiteException0) {
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
        try {
        label_30:
            this.zzr().zzf().zza("Error querying user property. appId", zzfj.zza(s), this.zzo().zzc(s1), sQLiteException0);
        }
        catch(Throwable throwable0) {
            goto label_35;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return null;
    label_35:
        if(cursor0 != null) {
            cursor0.close();
        }
        throw throwable0;
    label_38:
        if(cursor0 != null) {
            cursor0.close();
        }
        return zzlb0;
    }

    public final zzv zzd(String s, String s1) {
    }

    public final byte[] zzd(String s) {
    }

    public final int zze(String s, String s1) {
        Preconditions.checkNotEmpty(s);
        Preconditions.checkNotEmpty(s1);
        this.zzd();
        this.zzak();
        try {
            return this.c_().delete("conditional_properties", "app_id=? and name=?", new String[]{s, s1});
        }
        catch(SQLiteException sQLiteException0) {
            this.zzr().zzf().zza("Error deleting conditional property", zzfj.zza(s), this.zzo().zzc(s1), sQLiteException0);
            return 0;
        }
    }

    final Map zze(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkp
    protected final boolean zze() {
    }

    final Map zzf(String s) {
    }

    final Map zzf(String s, String s1) {
    }

    public final void zzf() {
    }

    final Map zzg(String s) {
    }

    final Map zzg(String s, String s1) {
    }

    public final long zzh(String s) {
        Preconditions.checkNotEmpty(s);
        return this.zza("select count(1) from events where app_id=? and name not like \'!_%\' escape \'!\'", new String[]{s}, 0L);
    }

    protected final long zzh(String s, String s1) {
    }

    public final void zzh() {
    }

    public final boolean zzk() {
    }

    final void zzv() {
        this.zzd();
        this.zzak();
        if(!this.zzam()) {
            return;
        }
        long v = this.zzs().zzf.zza();
        long v1 = this.zzm().elapsedRealtime();
        if(Math.abs(v1 - v) > ((long)(((Long)zzap.zzx.zza(null))))) {
            this.zzs().zzf.zza(v1);
            this.zzd();
            this.zzak();
            if(this.zzam()) {
                int v2 = this.c_().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.zzm().currentTimeMillis()), String.valueOf(zzx.zzk())});
                if(v2 > 0) {
                    this.zzr().zzx().zza("Deleted stale rows. rowsDeleted", Integer.valueOf(v2));
                }
            }
        }
    }

    public final long zzw() {
    }

    public final long zzx() {
    }

    public final boolean zzy() {
        return this.zzb("select count(1) > 0 from raw_events", null) != 0L;
    }

    public final boolean zzz() {
    }
}

