package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

final class zzel implements zzhe {
    private final zzeg zza;
    private int zzb;
    private int zzc;
    private int zzd;

    private zzel(zzeg zzeg0) {
    }

    public static zzel zza(zzeg zzeg0) {
    }

    private final Object zza(zzim zzim0, Class class0, zzeq zzeq0) throws IOException {
        switch(zzek.zza[zzim0.ordinal()]) {
            case 1: {
                return Boolean.valueOf(this.zzk());
            }
            case 2: {
                return this.zzn();
            }
            case 3: {
                return this.zzd();
            }
            case 4: {
                return this.zzp();
            }
            case 5: {
                return this.zzj();
            }
            case 6: {
                return this.zzi();
            }
            case 7: {
                return this.zze();
            }
            case 8: {
                return this.zzh();
            }
            case 9: {
                return this.zzg();
            }
            case 10: {
                this.zza(2);
                return this.zzc(zzgz.zza().zza(class0), zzeq0);
            }
            case 11: {
                return this.zzq();
            }
            case 12: {
                return this.zzr();
            }
            case 13: {
                return this.zzs();
            }
            case 14: {
                return this.zzt();
            }
            case 15: {
                return this.zzm();
            }
            case 16: {
                return this.zzo();
            }
            case 17: {
                return this.zzf();
            }
            default: {
                throw new RuntimeException("unsupported field type.");
            }
        }
    }

    private final void zza(int v) throws IOException {
        if((this.zzb & 7) == v) {
            return;
        }
        throw zzfo.zzf();
    }

    private final void zza(List list0, boolean z) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zza() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final Object zza(zzhd zzhd0, zzeq zzeq0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zza(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zza(List list0, zzhd zzhd0, zzeq zzeq0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zza(Map map0, zzgf zzgf0, zzeq zzeq0) throws IOException {
    }

    private static void zzb(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzb() {
        return this.zzb;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final Object zzb(zzhd zzhd0, zzeq zzeq0) throws IOException {
        this.zza(3);
        return this.zzd(zzhd0, zzeq0);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzb(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzb(List list0, zzhd zzhd0, zzeq zzeq0) throws IOException {
    }

    private final Object zzc(zzhd zzhd0, zzeq zzeq0) throws IOException {
    }

    private static void zzc(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzc(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof zzgc)) {
            switch(this.zzb & 7) {
                case 0: {
                    do {
                        ((zzgc)list0).zza(this.zza.zzd());
                        if(this.zza.zzt()) {
                            return;
                        }
                        v = this.zza.zza();
                    }
                    while(v == this.zzb);
                    this.zzd = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw zzfo.zzf();
                }
            }
            int v1 = this.zza.zzm();
            int v2 = this.zza.zzu() + v1;
            do {
                ((zzgc)list0).zza(this.zza.zzd());
            }
            while(this.zza.zzu() < v2);
            this.zzd(v2);
            return;
        }
        switch(this.zzb & 7) {
            case 0: {
                do {
                    list0.add(Long.valueOf(this.zza.zzd()));
                    if(this.zza.zzt()) {
                        return;
                    }
                    v3 = this.zza.zza();
                }
                while(v3 == this.zzb);
                this.zzd = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw zzfo.zzf();
            }
        }
        int v4 = this.zza.zzm();
        int v5 = this.zza.zzu() + v4;
        do {
            list0.add(Long.valueOf(this.zza.zzd()));
        }
        while(this.zza.zzu() < v5);
        this.zzd(v5);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final boolean zzc() throws IOException {
    }

    private final Object zzd(zzhd zzhd0, zzeq zzeq0) throws IOException {
    }

    private final void zzd(int v) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final double zzd() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzd(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final float zze() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zze(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final long zzf() throws IOException {
        this.zza(0);
        return this.zza.zzd();
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzf(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final long zzg() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzg(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzh() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzh(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final long zzi() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzi(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzj() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzj(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzk(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final boolean zzk() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final String zzl() throws IOException {
        this.zza(2);
        return this.zza.zzj();
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzl(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final String zzm() throws IOException {
        this.zza(2);
        return this.zza.zzk();
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzm(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof zzfg)) {
            switch(this.zzb & 7) {
                case 0: {
                    do {
                        ((zzfg)list0).zzd(this.zza.zzn());
                        if(this.zza.zzt()) {
                            return;
                        }
                        v = this.zza.zza();
                    }
                    while(v == this.zzb);
                    this.zzd = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw zzfo.zzf();
                }
            }
            int v1 = this.zza.zzm();
            int v2 = this.zza.zzu() + v1;
            do {
                ((zzfg)list0).zzd(this.zza.zzn());
            }
            while(this.zza.zzu() < v2);
            this.zzd(v2);
            return;
        }
        switch(this.zzb & 7) {
            case 0: {
                do {
                    list0.add(Integer.valueOf(this.zza.zzn()));
                    if(this.zza.zzt()) {
                        return;
                    }
                    v3 = this.zza.zza();
                }
                while(v3 == this.zzb);
                this.zzd = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw zzfo.zzf();
            }
        }
        int v4 = this.zza.zzm();
        int v5 = this.zza.zzu() + v4;
        do {
            list0.add(Integer.valueOf(this.zza.zzn()));
        }
        while(this.zza.zzu() < v5);
        this.zzd(v5);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final zzdu zzn() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzn(List list0) throws IOException {
        int v5;
        int v2;
        if((list0 instanceof zzfg)) {
            switch(this.zzb & 7) {
                case 2: {
                    int v = this.zza.zzm();
                    zzel.zzc(v);
                    int v1 = this.zza.zzu() + v;
                    do {
                        ((zzfg)list0).zzd(this.zza.zzo());
                    }
                    while(this.zza.zzu() < v1);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw zzfo.zzf();
                }
            }
            do {
                ((zzfg)list0).zzd(this.zza.zzo());
                if(this.zza.zzt()) {
                    return;
                }
                v2 = this.zza.zza();
            }
            while(v2 == this.zzb);
            this.zzd = v2;
            return;
        }
        switch(this.zzb & 7) {
            case 2: {
                int v3 = this.zza.zzm();
                zzel.zzc(v3);
                int v4 = this.zza.zzu() + v3;
                do {
                    list0.add(Integer.valueOf(this.zza.zzo()));
                }
                while(this.zza.zzu() < v4);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw zzfo.zzf();
            }
        }
        do {
            list0.add(Integer.valueOf(this.zza.zzo()));
            if(this.zza.zzt()) {
                return;
            }
            v5 = this.zza.zza();
        }
        while(v5 == this.zzb);
        this.zzd = v5;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzo() throws IOException {
        this.zza(0);
        return this.zza.zzm();
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzo(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof zzgc)) {
            switch(this.zzb & 7) {
                case 1: {
                    do {
                        ((zzgc)list0).zza(this.zza.zzp());
                        if(this.zza.zzt()) {
                            return;
                        }
                        v = this.zza.zza();
                    }
                    while(v == this.zzb);
                    this.zzd = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw zzfo.zzf();
                }
            }
            int v1 = this.zza.zzm();
            zzel.zzb(v1);
            int v2 = this.zza.zzu() + v1;
            do {
                ((zzgc)list0).zza(this.zza.zzp());
            }
            while(this.zza.zzu() < v2);
            return;
        }
        switch(this.zzb & 7) {
            case 1: {
                do {
                    list0.add(Long.valueOf(this.zza.zzp()));
                    if(this.zza.zzt()) {
                        return;
                    }
                    v3 = this.zza.zza();
                }
                while(v3 == this.zzb);
                this.zzd = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw zzfo.zzf();
            }
        }
        int v4 = this.zza.zzm();
        zzel.zzb(v4);
        int v5 = this.zza.zzu() + v4;
        do {
            list0.add(Long.valueOf(this.zza.zzp()));
        }
        while(this.zza.zzu() < v5);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzp() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzp(List list0) throws IOException {
        int v3;
        int v;
        if((list0 instanceof zzfg)) {
            switch(this.zzb & 7) {
                case 0: {
                    do {
                        ((zzfg)list0).zzd(this.zza.zzq());
                        if(this.zza.zzt()) {
                            return;
                        }
                        v = this.zza.zza();
                    }
                    while(v == this.zzb);
                    this.zzd = v;
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    throw zzfo.zzf();
                }
            }
            int v1 = this.zza.zzm();
            int v2 = this.zza.zzu() + v1;
            do {
                ((zzfg)list0).zzd(this.zza.zzq());
            }
            while(this.zza.zzu() < v2);
            this.zzd(v2);
            return;
        }
        switch(this.zzb & 7) {
            case 0: {
                do {
                    list0.add(Integer.valueOf(this.zza.zzq()));
                    if(this.zza.zzt()) {
                        return;
                    }
                    v3 = this.zza.zza();
                }
                while(v3 == this.zzb);
                this.zzd = v3;
                return;
            }
            case 2: {
                break;
            }
            default: {
                throw zzfo.zzf();
            }
        }
        int v4 = this.zza.zzm();
        int v5 = this.zza.zzu() + v4;
        do {
            list0.add(Integer.valueOf(this.zza.zzq()));
        }
        while(this.zza.zzu() < v5);
        this.zzd(v5);
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzq() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final void zzq(List list0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final long zzr() throws IOException {
        this.zza(1);
        return this.zza.zzp();
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final int zzs() throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhe
    public final long zzt() throws IOException {
        this.zza(0);
        return this.zza.zzr();
    }
}

