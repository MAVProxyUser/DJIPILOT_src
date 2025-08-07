package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;
import com.google.android.gms.common.util.Clock;
import java.util.List;

public final class zzff extends zze {
    private final zzfi zza;
    private boolean zzb;

    zzff(zzgq zzgq0) {
    }

    private static long zza(SQLiteDatabase sQLiteDatabase0) {
    }

    private final boolean zza(int v, byte[] arr_b) {
    }

    public final List zza(int v) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zza() {
    }

    public final boolean zza(zzan zzan0) {
    }

    public final boolean zza(zzkz zzkz0) {
    }

    public final boolean zza(zzv zzv0) {
    }

    public final void zzab() {
    }

    public final boolean zzac() {
    }

    public final boolean zzad() {
        this.zzd();
        this.zzb();
        if(this.zzb) {
            return false;
        }
        if(!this.zzaf()) {
            return false;
        }
        int v = 5;
        int v1 = 0;
        while(v1 < 5) {
            SQLiteDatabase sQLiteDatabase0 = null;
            try {
                sQLiteDatabase0 = this.zzae();
                if(sQLiteDatabase0 == null) {
                    this.zzb = true;
                    return false;
                }
                sQLiteDatabase0.beginTransaction();
                sQLiteDatabase0.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                sQLiteDatabase0.setTransactionSuccessful();
                sQLiteDatabase0.endTransaction();
                goto label_46;
            }
            catch(SQLiteFullException sQLiteFullException0) {
            }
            catch(SQLiteDatabaseLockedException unused_ex) {
                goto label_25;
            }
            catch(SQLiteException sQLiteException0) {
                goto label_31;
            }
            catch(Throwable throwable0) {
                goto label_43;
            }
            try {
                this.zzr().zzf().zza("Error deleting app launch break from local database", sQLiteFullException0);
                this.zzb = true;
            }
            catch(Throwable throwable0) {
                goto label_43;
            }
            if(sQLiteDatabase0 != null) {
                sQLiteDatabase0.close();
                ++v1;
                continue;
                try {
                label_25:
                    SystemClock.sleep(v);
                }
                catch(Throwable throwable0) {
                    goto label_43;
                }
                v += 20;
                if(sQLiteDatabase0 != null) {
                    sQLiteDatabase0.close();
                    ++v1;
                    continue;
                label_31:
                    if(sQLiteDatabase0 != null) {
                        try {
                            if(sQLiteDatabase0.inTransaction()) {
                                sQLiteDatabase0.endTransaction();
                            }
                        label_34:
                            this.zzr().zzf().zza("Error deleting app launch break from local database", sQLiteException0);
                            this.zzb = true;
                            goto label_36;
                        }
                        catch(Throwable throwable0) {
                            goto label_43;
                        }
                    }
                    goto label_34;
                label_36:
                    if(sQLiteDatabase0 != null) {
                        sQLiteDatabase0.close();
                    }
                }
            }
            ++v1;
            continue;
        label_43:
            if(sQLiteDatabase0 != null) {
                sQLiteDatabase0.close();
            }
            throw throwable0;
        label_46:
            if(sQLiteDatabase0 != null) {
                sQLiteDatabase0.close();
            }
            return true;
        }
        this.zzr().zzi().zza("Error deleting app launch break from local database in reasonable time");
        return false;
    }

    private final SQLiteDatabase zzae() throws SQLiteException {
    }

    private final boolean zzaf() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzb() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzc() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzd() {
        super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzb zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzhr zzf() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzfg zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziz zzh() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziy zzi() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzff zzj() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzke zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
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

    @Override  // com.google.android.gms.measurement.internal.zze
    protected final boolean zzz() {
    }
}

