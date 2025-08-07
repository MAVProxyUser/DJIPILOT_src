package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import java.util.List;

public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator CREATOR;
    private long durationMillis;
    private final int versionCode;
    private final long zzfo;
    private int zzfp;
    private final String zzfq;
    private final String zzfr;
    private final String zzfs;
    private final int zzft;
    private final List zzfu;
    private final String zzfv;
    private final long zzfw;
    private int zzfx;
    private final String zzfy;
    private final float zzfz;
    private final long zzga;
    private final boolean zzgb;

    static {
    }

    WakeLockEvent(int v, long v1, int v2, String s, int v3, List list0, String s1, long v4, int v5, String s2, String s3, float f, long v6, String s4, boolean z) {
        this.versionCode = v;
        this.zzfo = v1;
        this.zzfp = v2;
        this.zzfq = s;
        this.zzfr = s2;
        this.zzfs = s4;
        this.zzft = v3;
        this.durationMillis = -1L;
        this.zzfu = list0;
        this.zzfv = s1;
        this.zzfw = v4;
        this.zzfx = v5;
        this.zzfy = s3;
        this.zzfz = f;
        this.zzga = v6;
        this.zzgb = z;
    }

    public WakeLockEvent(long v, int v1, String s, int v2, List list0, String s1, long v3, int v4, String s2, String s3, float f, long v5, String s4, boolean z) {
    }

    @Override  // com.google.android.gms.common.stats.StatsEvent
    public final int getEventType() {
    }

    @Override  // com.google.android.gms.common.stats.StatsEvent
    public final long getTimeMillis() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    @Override  // com.google.android.gms.common.stats.StatsEvent
    public final long zzu() {
    }

    @Override  // com.google.android.gms.common.stats.StatsEvent
    public final String zzv() {
    }
}

