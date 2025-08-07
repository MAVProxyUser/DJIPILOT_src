package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

final class zzad extends SQLiteOpenHelper {
    private final zzac zza;

    zzad(zzac zzac0, Context context0, String s) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        if(zzac.zza(this.zza).zza(3600000L)) {
            try {
                return super.getWritableDatabase();
            }
            catch(SQLiteException unused_ex) {
                zzac.zza(this.zza).zza();
                this.zza.zzr().zzf().zza("Opening the database failed, dropping and recreating it");
                if(!this.zza.zzn().getDatabasePath("google_app_measurement.db").delete()) {
                    this.zza.zzr().zzf().zza("Failed to delete corrupted db file", "google_app_measurement.db");
                }
                try {
                    SQLiteDatabase sQLiteDatabase0 = super.getWritableDatabase();
                    zzac.zza(this.zza).zzb();
                    return sQLiteDatabase0;
                }
                catch(SQLiteException sQLiteException0) {
                    this.zza.zzr().zzf().zza("Failed to open freshly created database", sQLiteException0);
                    throw sQLiteException0;
                }
            }
        }
        throw new SQLiteException("Database open failed");
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase0) {
        zzag.zza(this.zza.zzr(), sQLiteDatabase0);
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase0) {
    }

    @Override  // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }
}

