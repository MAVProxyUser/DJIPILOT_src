package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzbj.zzb;
import com.google.android.gms.internal.measurement.zzbj.zzd;
import com.google.android.gms.internal.measurement.zzbr.zzc;
import com.google.android.gms.internal.measurement.zzbr.zze;
import com.google.android.gms.internal.measurement.zzbr.zzf;
import com.google.android.gms.internal.measurement.zzbr.zzg.zza;
import com.google.android.gms.internal.measurement.zzbr.zzi;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzgn;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class zzkw extends zzkp {
    zzkw(zzks zzks0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzn e_() {
        return super.e_();
    }

    static int zza(zza zzbr$zzg$zza0, String s) {
    }

    static zze zza(zzc zzbr$zzc0, String s) {
    }

    static zzgn zza(zzgn zzgn0, byte[] arr_b) throws zzfo {
    }

    private static String zza(boolean z, boolean z1, boolean z2) {
    }

    static List zza(BitSet bitSet0) {
    }

    private static List zza(Bundle[] arr_bundle) {
    }

    private static void zza(StringBuilder stringBuilder0, int v) {
    }

    private final void zza(StringBuilder stringBuilder0, int v, com.google.android.gms.internal.measurement.zzbj.zzc zzbj$zzc0) {
    }

    private final void zza(StringBuilder stringBuilder0, int v, String s, zzd zzbj$zzd0) {
    }

    private static void zza(StringBuilder stringBuilder0, int v, String s, zzi zzbr$zzi0, String s1) {
    }

    private static void zza(StringBuilder stringBuilder0, int v, String s, Object object0) {
    }

    private final void zza(StringBuilder stringBuilder0, int v, List list0) {
    }

    static boolean zza(String s) {
    }

    static boolean zza(List list0, int v) {
    }

    final long zza(byte[] arr_b) {
    }

    final Parcelable zza(byte[] arr_b, Parcelable.Creator parcelable$Creator0) {
    }

    final String zza(zzb zzbj$zzb0) {
    }

    final String zza(com.google.android.gms.internal.measurement.zzbj.zze zzbj$zze0) {
    }

    final String zza(zzf zzbr$zzf0) {
    }

    final List zza(List list0, List list1) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
    }

    final void zza(com.google.android.gms.internal.measurement.zzbr.zzc.zza zzbr$zzc$zza0, String s, Object object0) {
    }

    final void zza(com.google.android.gms.internal.measurement.zzbr.zze.zza zzbr$zze$zza0, Object object0) {
    }

    final void zza(com.google.android.gms.internal.measurement.zzbr.zzk.zza zzbr$zzk$zza0, Object object0) {
        Preconditions.checkNotNull(object0);
        zzbr$zzk$zza0.zza().zzb().zzc();
        if((object0 instanceof String)) {
            zzbr$zzk$zza0.zzb(((String)object0));
            return;
        }
        if((object0 instanceof Long)) {
            zzbr$zzk$zza0.zzb(((Long)object0).longValue());
            return;
        }
        if((object0 instanceof Double)) {
            zzbr$zzk$zza0.zza(((Double)object0).doubleValue());
            return;
        }
        this.zzr().zzf().zza("Ignoring invalid (type) user attribute value", object0);
    }

    final boolean zza(long v, long v1) {
        return v == 0L || v1 <= 0L || Math.abs(this.zzm().currentTimeMillis() - v) > v1;
    }

    final boolean zza(zzan zzan0, zzm zzm0) {
    }

    final Object zzb(zzc zzbr$zzc0, String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
        super.zzb();
    }

    final byte[] zzb(byte[] arr_b) throws IOException {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
    }

    final byte[] zzc(byte[] arr_b) throws IOException {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkp
    protected final boolean zze() {
    }

    final List zzf() {
        Map map0 = zzap.zza(this.zza.zzn());
        if(map0 != null && map0.size() != 0) {
            List list0 = new ArrayList();
            int v = (int)(((Integer)zzap.zzao.zza(null)));
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(!((String)map$Entry0.getKey()).startsWith("measurement.id.")) {
                    continue;
                }
                try {
                    int v1 = Integer.parseInt(((String)map$Entry0.getValue()));
                    if(v1 == 0) {
                        continue;
                    }
                    list0.add(Integer.valueOf(v1));
                    if(list0.size() < v) {
                        continue;
                    }
                    this.zzr().zzi().zza("Too many experiment IDs. Number of IDs", Integer.valueOf(list0.size()));
                    return list0.size() == 0 ? null : list0;
                }
                catch(NumberFormatException numberFormatException0) {
                    this.zzr().zzi().zza("Experiment ID NumberFormatException", numberFormatException0);
                }
            }
            return list0.size() == 0 ? null : list0;
        }
        return null;
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzkw zzg() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzac zzi() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzkq
    public final zzgk zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
        return super.zzo();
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
        return super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
        return super.zzt();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
    }
}

