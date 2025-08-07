package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import sun.misc.Unsafe;

final class zzgs implements zzhd {
    private static final int[] zza;
    private static final Unsafe zzb;
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgo zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzgw zzo;
    private final zzfy zzp;
    private final zzhv zzq;
    private final zzes zzr;
    private final zzgh zzs;

    static {
    }

    private zzgs(int[] arr_v, Object[] arr_object, int v, int v1, zzgo zzgo0, boolean z, boolean z1, int[] arr_v1, int v2, int v3, zzgw zzgw0, zzfy zzfy0, zzhv zzhv0, zzes zzes0, zzgh zzgh0) {
    }

    private final int zza(int v, int v1) {
    }

    private static int zza(zzhv zzhv0, Object object0) {
    }

    private final int zza(Object object0, byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7, int v8, zzdt zzdt0) throws IOException {
    }

    private final int zza(Object object0, byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, long v6, int v7, long v8, zzdt zzdt0) throws IOException {
    }

    private final int zza(Object object0, byte[] arr_b, int v, int v1, int v2, long v3, zzdt zzdt0) throws IOException {
        Unsafe unsafe0 = zzgs.zzb;
        Object object1 = this.zzb(v2);
        Object object2 = unsafe0.getObject(object0, v3);
        if(this.zzs.zzc(object2)) {
            Object object3 = this.zzs.zze(object1);
            this.zzs.zza(object3, object2);
            unsafe0.putObject(object0, v3, object3);
            object2 = object3;
        }
        zzgf zzgf0 = this.zzs.zzf(object1);
        Map map0 = this.zzs.zza(object2);
        int v4 = zzdq.zza(arr_b, v, zzdt0);
        int v5 = zzdt0.zza;
        if(v5 >= 0 && v5 <= v1 - v4) {
            int v6 = v5 + v4;
            Object object4 = zzgf0.zzb;
            Object object5 = zzgf0.zzd;
            while(v4 < v6) {
                int v7 = v4 + 1;
                int v8 = arr_b[v4];
                if(v8 < 0) {
                    v7 = zzdq.zza(v8, arr_b, v7, zzdt0);
                    v8 = zzdt0.zza;
                }
                switch(v8 >>> 3) {
                    case 1: {
                        goto label_24;
                    }
                    case 2: {
                        goto label_28;
                    }
                }
                goto label_33;
            label_24:
                if((v8 & 7) == zzgf0.zza.zzb()) {
                    v4 = zzgs.zza(arr_b, v7, v1, zzgf0.zza, null, zzdt0);
                    object4 = zzdt0.zzc;
                    continue;
                label_28:
                    if((v8 & 7) == zzgf0.zzc.zzb()) {
                        Class class0 = zzgf0.zzd.getClass();
                        v4 = zzgs.zza(arr_b, v7, v1, zzgf0.zzc, class0, zzdt0);
                        object5 = zzdt0.zzc;
                        continue;
                    }
                }
            label_33:
                v4 = zzdq.zza(v8, arr_b, v7, v1, zzdt0);
            }
            if(v4 == v6) {
                map0.put(object4, object5);
                return v6;
            }
            throw zzfo.zzg();
        }
        throw zzfo.zza();
    }

    private static int zza(byte[] arr_b, int v, int v1, zzim zzim0, Class class0, zzdt zzdt0) throws IOException {
    }

    static zzgs zza(Class class0, zzgm zzgm0, zzgw zzgw0, zzfy zzfy0, zzhv zzhv0, zzes zzes0, zzgh zzgh0) {
    }

    private final zzhd zza(int v) {
    }

    private final Object zza(int v, int v1, Map map0, zzfk zzfk0, Object object0, zzhv zzhv0) {
    }

    private final Object zza(Object object0, int v, Object object1, zzhv zzhv0) {
    }

    private static Field zza(Class class0, String s) {
        return class0.getDeclaredField(s);
    }

    private static List zza(Object object0, long v) {
    }

    private static void zza(int v, Object object0, zzis zzis0) throws IOException {
    }

    private static void zza(zzhv zzhv0, Object object0, zzis zzis0) throws IOException {
    }

    private final void zza(zzis zzis0, int v, Object object0, int v1) throws IOException {
        if(object0 != null) {
            Object object1 = this.zzb(v1);
            zzis0.zza(v, this.zzs.zzf(object1), this.zzs.zzb(object0));
        }
    }

    private final void zza(Object object0, int v, zzhe zzhe0) throws IOException {
        if(zzgs.zzf(v)) {
            zzib.zza(object0, ((long)(v & 0xFFFFF)), zzhe0.zzm());
            return;
        }
        if(this.zzi) {
            zzib.zza(object0, ((long)(v & 0xFFFFF)), zzhe0.zzl());
            return;
        }
        zzib.zza(object0, ((long)(v & 0xFFFFF)), zzhe0.zzn());
    }

    private final void zza(Object object0, Object object1, int v) {
    }

    private final boolean zza(Object object0, int v) {
    }

    private final boolean zza(Object object0, int v, int v1) {
    }

    private final boolean zza(Object object0, int v, int v1, int v2) {
    }

    private static boolean zza(Object object0, int v, zzhd zzhd0) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final int zza(Object object0) {
    }

    final int zza(Object object0, byte[] arr_b, int v, int v1, int v2, zzdt zzdt0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final Object zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zza(Object object0, zzhe zzhe0, zzeq zzeq0) throws IOException {
        int v4;
        int v1;
        int v;
        if(zzeq0 != null) {
            zzhv zzhv0 = this.zzq;
            zzes zzes0 = this.zzr;
            zzew zzew0 = null;
            Object object1 = null;
            try {
                do {
                label_5:
                    v = zzhe0.zza();
                    v1 = this.zzg(v);
                    break;
                }
                while(true);
            }
            catch(Throwable throwable0) {
                goto label_281;
            }
            if(v1 < 0) {
                if(v == 0x7FFFFFFF) {
                    for(int v2 = this.zzm; v2 < this.zzn; ++v2) {
                        object1 = this.zza(object0, this.zzl[v2], object1, zzhv0);
                    }
                    if(object1 != null) {
                        zzhv0.zzb(object0, object1);
                    }
                    return;
                }
                try {
                    Object object2 = this.zzh ? zzes0.zza(zzeq0, this.zzg, v) : null;
                    if(object2 != null) {
                        if(zzew0 == null) {
                            zzew0 = zzes0.zzb(object0);
                        }
                        object1 = zzes0.zza(zzhe0, object2, zzeq0, zzew0, object1, zzhv0);
                        zzew0 = zzew0;
                        goto label_5;
                    }
                    zzhv0.zza(zzhe0);
                    if(object1 == null) {
                        object1 = zzhv0.zzc(object0);
                    }
                    boolean z = zzhv0.zza(object1, zzhe0);
                }
                catch(Throwable throwable0) {
                    goto label_281;
                }
                if(z) {
                    goto label_5;
                }
                for(int v3 = this.zzm; v3 < this.zzn; ++v3) {
                    object1 = this.zza(object0, this.zzl[v3], object1, zzhv0);
                }
                if(object1 != null) {
                    zzhv0.zzb(object0, object1);
                }
                return;
            }
            try {
                v4 = this.zzd(v1);
            }
            catch(Throwable throwable0) {
                goto label_281;
            }
            switch((0xFF00000 & v4) >>> 20) {
                case 0: {
                    goto label_52;
                }
                case 1: {
                    goto label_55;
                }
                case 2: {
                    goto label_58;
                }
                case 3: {
                    goto label_61;
                }
                case 4: {
                    goto label_64;
                }
                case 5: {
                    goto label_67;
                }
                case 6: {
                    goto label_70;
                }
                case 7: {
                    goto label_73;
                }
                case 8: {
                    goto label_76;
                }
                case 9: {
                    goto label_79;
                }
                case 10: {
                    goto label_85;
                }
                case 11: {
                    goto label_88;
                }
                case 12: {
                    goto label_91;
                }
                case 13: {
                    goto label_99;
                }
                case 14: {
                    goto label_102;
                }
                case 15: {
                    goto label_105;
                }
                case 16: {
                    goto label_108;
                }
                case 17: {
                    goto label_111;
                }
                case 18: {
                    goto label_117;
                }
                case 19: {
                    goto label_119;
                }
                case 20: {
                    goto label_121;
                }
                case 21: {
                    goto label_123;
                }
                case 22: {
                    goto label_125;
                }
                case 23: {
                    goto label_127;
                }
                case 24: {
                    goto label_129;
                }
                case 25: {
                    goto label_131;
                }
                case 26: {
                    goto label_133;
                }
                case 27: {
                    goto label_138;
                }
                case 28: {
                    goto label_141;
                }
                case 29: {
                    goto label_143;
                }
                case 30: {
                    goto label_145;
                }
                case 0x1F: {
                    goto label_149;
                }
                case 0x20: {
                    goto label_151;
                }
                case 33: {
                    goto label_153;
                }
                case 34: {
                    goto label_155;
                }
                case 35: {
                    goto label_157;
                }
                case 36: {
                    goto label_159;
                }
                case 37: {
                    goto label_161;
                }
                case 38: {
                    goto label_163;
                }
                case 39: {
                    goto label_165;
                }
                case 40: {
                    goto label_167;
                }
                case 41: {
                    goto label_169;
                }
                case 42: {
                    goto label_171;
                }
                case 43: {
                    goto label_173;
                }
                case 44: {
                    goto label_175;
                }
                case 45: {
                    goto label_179;
                }
                case 46: {
                    goto label_181;
                }
                case 0x2F: {
                    goto label_183;
                }
                case 0x30: {
                    goto label_185;
                }
                case 49: {
                    goto label_187;
                }
                case 50: {
                    goto label_190;
                }
                case 51: {
                    goto label_204;
                }
                case 52: {
                    goto label_207;
                }
                case 53: {
                    goto label_210;
                }
                case 54: {
                    goto label_213;
                }
                case 55: {
                    goto label_216;
                }
                case 56: {
                    goto label_219;
                }
                case 57: {
                    goto label_222;
                }
                case 58: {
                    goto label_225;
                }
                case 59: {
                    goto label_228;
                }
                case 60: {
                    goto label_231;
                }
                case 61: {
                    goto label_238;
                }
                case 62: {
                    goto label_241;
                }
                case 0x3F: {
                    goto label_244;
                }
                case 0x40: {
                    goto label_252;
                }
                case 65: {
                    goto label_255;
                }
                case 66: {
                    goto label_258;
                }
                case 67: {
                    goto label_261;
                }
                case 68: {
                    goto label_264;
                }
            }
            if(object1 == null) {
                try {
                    object1 = zzhv0.zza();
                label_42:
                    boolean z1 = zzhv0.zza(object1, zzhe0);
                    goto label_43;
                }
                catch(zzfn unused_ex) {
                    goto label_267;
                }
                catch(Throwable throwable0) {
                    goto label_281;
                }
            }
            goto label_42;
        label_43:
            if(z1) {
                goto label_5;
            }
            for(int v5 = this.zzm; v5 < this.zzn; ++v5) {
                object1 = this.zza(object0, this.zzl[v5], object1, zzhv0);
            }
            if(object1 != null) {
                zzhv0.zzb(object0, object1);
            }
            return;
            try {
                try {
                label_52:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzd());
                    this.zzb(object0, v1);
                    goto label_5;
                label_55:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zze());
                    this.zzb(object0, v1);
                    goto label_5;
                label_58:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzg());
                    this.zzb(object0, v1);
                    goto label_5;
                label_61:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzf());
                    this.zzb(object0, v1);
                    goto label_5;
                label_64:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzh());
                    this.zzb(object0, v1);
                    goto label_5;
                label_67:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzi());
                    this.zzb(object0, v1);
                    goto label_5;
                label_70:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzj());
                    this.zzb(object0, v1);
                    goto label_5;
                label_73:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzk());
                    this.zzb(object0, v1);
                    goto label_5;
                label_76:
                    this.zza(object0, v4, zzhe0);
                    this.zzb(object0, v1);
                    goto label_5;
                label_79:
                    if(this.zza(object0, v1)) {
                        zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzff.zza(zzib.zzf(object0, ((long)(v4 & 0xFFFFF))), zzhe0.zza(this.zza(v1), zzeq0)));
                        goto label_5;
                    }
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zza(this.zza(v1), zzeq0));
                    this.zzb(object0, v1);
                    goto label_5;
                label_85:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzn());
                    this.zzb(object0, v1);
                    goto label_5;
                label_88:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzo());
                    this.zzb(object0, v1);
                    goto label_5;
                label_91:
                    int v6 = zzhe0.zzp();
                    zzfk zzfk0 = this.zzc(v1);
                    if(zzfk0 != null && !zzfk0.zza(v6)) {
                        object1 = zzhf.zza(v, v6, object1, zzhv0);
                        goto label_5;
                    }
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), v6);
                    this.zzb(object0, v1);
                    goto label_5;
                label_99:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzq());
                    this.zzb(object0, v1);
                    goto label_5;
                label_102:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzr());
                    this.zzb(object0, v1);
                    goto label_5;
                label_105:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzs());
                    this.zzb(object0, v1);
                    goto label_5;
                label_108:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzt());
                    this.zzb(object0, v1);
                    goto label_5;
                label_111:
                    if(this.zza(object0, v1)) {
                        zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzff.zza(zzib.zzf(object0, ((long)(v4 & 0xFFFFF))), zzhe0.zzb(this.zza(v1), zzeq0)));
                        goto label_5;
                    }
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzb(this.zza(v1), zzeq0));
                    this.zzb(object0, v1);
                    goto label_5;
                label_117:
                    zzhe0.zza(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_119:
                    zzhe0.zzb(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_121:
                    zzhe0.zzd(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_123:
                    zzhe0.zzc(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_125:
                    zzhe0.zze(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_127:
                    zzhe0.zzf(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_129:
                    zzhe0.zzg(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_131:
                    zzhe0.zzh(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_133:
                    if(zzgs.zzf(v4)) {
                        zzhe0.zzj(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                        goto label_5;
                    }
                    zzhe0.zzi(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_138:
                    zzhd zzhd0 = this.zza(v1);
                    zzhe0.zza(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))), zzhd0, zzeq0);
                    goto label_5;
                label_141:
                    zzhe0.zzk(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_143:
                    zzhe0.zzl(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_145:
                    List list0 = this.zzp.zza(object0, ((long)(v4 & 0xFFFFF)));
                    zzhe0.zzm(list0);
                    object1 = zzhf.zza(v, list0, this.zzc(v1), object1, zzhv0);
                    goto label_5;
                label_149:
                    zzhe0.zzn(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_151:
                    zzhe0.zzo(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_153:
                    zzhe0.zzp(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_155:
                    zzhe0.zzq(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_157:
                    zzhe0.zza(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_159:
                    zzhe0.zzb(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_161:
                    zzhe0.zzd(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_163:
                    zzhe0.zzc(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_165:
                    zzhe0.zze(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_167:
                    zzhe0.zzf(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_169:
                    zzhe0.zzg(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_171:
                    zzhe0.zzh(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_173:
                    zzhe0.zzl(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_175:
                    List list1 = this.zzp.zza(object0, ((long)(v4 & 0xFFFFF)));
                    zzhe0.zzm(list1);
                    object1 = zzhf.zza(v, list1, this.zzc(v1), object1, zzhv0);
                    goto label_5;
                label_179:
                    zzhe0.zzn(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_181:
                    zzhe0.zzo(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_183:
                    zzhe0.zzp(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_185:
                    zzhe0.zzq(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_5;
                label_187:
                    zzhd zzhd1 = this.zza(v1);
                    zzhe0.zzb(this.zzp.zza(object0, ((long)(v4 & 0xFFFFF))), zzhd1, zzeq0);
                    goto label_5;
                label_190:
                    Object object3 = this.zzb(v1);
                    long v7 = (long)(this.zzd(v1) & 0xFFFFF);
                    Object object4 = zzib.zzf(object0, v7);
                    if(object4 == null) {
                        object4 = this.zzs.zze(object3);
                        zzib.zza(object0, v7, object4);
                    }
                    else if(this.zzs.zzc(object4)) {
                        Object object5 = this.zzs.zze(object3);
                        this.zzs.zza(object5, object4);
                        zzib.zza(object0, v7, object5);
                        object4 = object5;
                    }
                    zzhe0.zza(this.zzs.zza(object4), this.zzs.zzf(object3), zzeq0);
                    goto label_5;
                label_204:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Double.valueOf(zzhe0.zzd()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_207:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Float.valueOf(zzhe0.zze()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_210:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Long.valueOf(zzhe0.zzg()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_213:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Long.valueOf(zzhe0.zzf()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_216:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Integer.valueOf(zzhe0.zzh()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_219:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Long.valueOf(zzhe0.zzi()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_222:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Integer.valueOf(zzhe0.zzj()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_225:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Boolean.valueOf(zzhe0.zzk()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_228:
                    this.zza(object0, v4, zzhe0);
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_231:
                    if(this.zza(object0, v, v1)) {
                        zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzff.zza(zzib.zzf(object0, ((long)(v4 & 0xFFFFF))), zzhe0.zza(this.zza(v1), zzeq0)));
                    }
                    else {
                        zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zza(this.zza(v1), zzeq0));
                        this.zzb(object0, v1);
                    }
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_238:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzn());
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_241:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Integer.valueOf(zzhe0.zzo()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_244:
                    int v8 = zzhe0.zzp();
                    zzfk zzfk1 = this.zzc(v1);
                    if(zzfk1 != null && !zzfk1.zza(v8)) {
                        object1 = zzhf.zza(v, v8, object1, zzhv0);
                        goto label_5;
                    }
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Integer.valueOf(v8));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_252:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Integer.valueOf(zzhe0.zzq()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_255:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Long.valueOf(zzhe0.zzr()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_258:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Integer.valueOf(zzhe0.zzs()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_261:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), Long.valueOf(zzhe0.zzt()));
                    this.zzb(object0, v, v1);
                    goto label_5;
                label_264:
                    zzib.zza(object0, ((long)(v4 & 0xFFFFF)), zzhe0.zzb(this.zza(v1), zzeq0));
                    this.zzb(object0, v, v1);
                    goto label_5;
                }
                catch(zzfn unused_ex) {
                }
            label_267:
                zzhv0.zza(zzhe0);
                if(object1 == null) {
                    object1 = zzhv0.zzc(object0);
                }
                boolean z2 = zzhv0.zza(object1, zzhe0);
            }
            catch(Throwable throwable0) {
                goto label_281;
            }
            if(z2) {
                goto label_5;
            }
            for(int v9 = this.zzm; v9 < this.zzn; ++v9) {
                object1 = this.zza(object0, this.zzl[v9], object1, zzhv0);
            }
            if(object1 != null) {
                zzhv0.zzb(object0, object1);
            }
            return;
        label_281:
            for(int v10 = this.zzm; v10 < this.zzn; ++v10) {
                object1 = this.zza(object0, this.zzl[v10], object1, zzhv0);
            }
            if(object1 != null) {
                zzhv0.zzb(object0, object1);
            }
            throw throwable0;
        }
        throw new NullPointerException();
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zza(Object object0, zzis zzis0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zza(Object object0, byte[] arr_b, int v, int v1, zzdt zzdt0) throws IOException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final boolean zza(Object object0, Object object1) {
    }

    private static double zzb(Object object0, long v) {
    }

    private final int zzb(int v, int v1) {
    }

    private final Object zzb(int v) {
    }

    private final void zzb(Object object0, int v) {
    }

    private final void zzb(Object object0, int v, int v1) {
    }

    private final void zzb(Object object0, zzis zzis0) throws IOException {
        int v8;
        Map.Entry map$Entry0;
        Iterator iterator0;
        if(this.zzh) {
            zzew zzew0 = this.zzr.zza(object0);
            if(zzew0.zza.isEmpty()) {
                goto label_7;
            }
            iterator0 = zzew0.zzd();
            Object object1 = iterator0.next();
            map$Entry0 = (Map.Entry)object1;
        }
        else {
        label_7:
            iterator0 = null;
            map$Entry0 = null;
        }
        int v = -1;
        Unsafe unsafe0 = zzgs.zzb;
        Map.Entry map$Entry1 = map$Entry0;
        int v1 = 0;
        int v2 = 0;
        while(v1 < this.zzc.length) {
            int v3 = this.zzd(v1);
            int[] arr_v = this.zzc;
            int v4 = arr_v[v1];
            int v5 = (0xFF00000 & v3) >>> 20;
            if(!this.zzj && v5 <= 17) {
                int v6 = arr_v[v1 + 2];
                int v7 = v6 & 0xFFFFF;
                if(v7 == v) {
                    v7 = v;
                }
                else {
                    v2 = unsafe0.getInt(object0, ((long)v7));
                }
                v8 = 1 << (v6 >>> 20);
                v = v7;
                map$Entry1 = map$Entry1;
            }
            else {
                map$Entry1 = map$Entry1;
                v8 = 0;
            }
            while(map$Entry1 != null && this.zzr.zza(map$Entry1) <= v4) {
                this.zzr.zza(zzis0, map$Entry1);
                if(iterator0.hasNext()) {
                    Object object2 = iterator0.next();
                    map$Entry1 = (Map.Entry)object2;
                    continue;
                }
                map$Entry1 = null;
            }
            switch(v5) {
                case 0: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, zzib.zze(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 1: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, zzib.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 2: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, unsafe0.getLong(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 3: {
                    if((v2 & v8) != 0) {
                        zzis0.zzc(v4, unsafe0.getLong(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 4: {
                    if((v2 & v8) != 0) {
                        zzis0.zzc(v4, unsafe0.getInt(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 5: {
                    if((v2 & v8) != 0) {
                        zzis0.zzd(v4, unsafe0.getLong(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 6: {
                    if((v2 & v8) != 0) {
                        zzis0.zzd(v4, unsafe0.getInt(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 7: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, zzib.zzc(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 8: {
                    if((v2 & v8) != 0) {
                        zzgs.zza(v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), zzis0);
                    }
                    break;
                }
                case 9: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), this.zza(v1));
                    }
                    break;
                }
                case 10: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, ((zzdu)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))));
                    }
                    break;
                }
                case 11: {
                    if((v2 & v8) != 0) {
                        zzis0.zze(v4, unsafe0.getInt(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 12: {
                    if((v2 & v8) != 0) {
                        zzis0.zzb(v4, unsafe0.getInt(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 13: {
                    if((v2 & v8) != 0) {
                        zzis0.zza(v4, unsafe0.getInt(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 14: {
                    if((v2 & v8) != 0) {
                        zzis0.zzb(v4, unsafe0.getLong(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 15: {
                    if((v2 & v8) != 0) {
                        zzis0.zzf(v4, unsafe0.getInt(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 16: {
                    if((v2 & v8) != 0) {
                        zzis0.zze(v4, unsafe0.getLong(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 17: {
                    if((v2 & v8) != 0) {
                        zzis0.zzb(v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), this.zza(v1));
                    }
                    break;
                }
                case 18: {
                    zzhf.zza(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 19: {
                    zzhf.zzb(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 20: {
                    zzhf.zzc(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 21: {
                    zzhf.zzd(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 22: {
                    zzhf.zzh(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 23: {
                    zzhf.zzf(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 24: {
                    zzhf.zzk(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 25: {
                    zzhf.zzn(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 26: {
                    zzhf.zza(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0);
                    break;
                }
                case 27: {
                    zzhf.zza(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, this.zza(v1));
                    break;
                }
                case 28: {
                    zzhf.zzb(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0);
                    break;
                }
                case 29: {
                    zzhf.zzi(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 30: {
                    zzhf.zzm(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 0x1F: {
                    zzhf.zzl(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 0x20: {
                    zzhf.zzg(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 33: {
                    zzhf.zzj(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 34: {
                    zzhf.zze(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, false);
                    break;
                }
                case 35: {
                    zzhf.zza(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 36: {
                    zzhf.zzb(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 37: {
                    zzhf.zzc(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 38: {
                    zzhf.zzd(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 39: {
                    zzhf.zzh(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 40: {
                    zzhf.zzf(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 41: {
                    zzhf.zzk(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 42: {
                    zzhf.zzn(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 43: {
                    zzhf.zzi(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 44: {
                    zzhf.zzm(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 45: {
                    zzhf.zzl(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 46: {
                    zzhf.zzg(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 0x2F: {
                    zzhf.zzj(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 0x30: {
                    zzhf.zze(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, true);
                    break;
                }
                case 49: {
                    zzhf.zzb(this.zzc[v1], ((List)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))), zzis0, this.zza(v1));
                    break;
                }
                case 50: {
                    this.zza(zzis0, v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), v1);
                    break;
                }
                case 51: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, zzgs.zzb(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 52: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, zzgs.zzc(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 53: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, zzgs.zze(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 54: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzc(v4, zzgs.zze(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 55: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzc(v4, zzgs.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 56: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzd(v4, zzgs.zze(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 57: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzd(v4, zzgs.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 58: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, zzgs.zzf(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 59: {
                    if(this.zza(object0, v4, v1)) {
                        zzgs.zza(v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), zzis0);
                    }
                    break;
                }
                case 60: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), this.zza(v1));
                    }
                    break;
                }
                case 61: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, ((zzdu)unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF)))));
                    }
                    break;
                }
                case 62: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zze(v4, zzgs.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 0x3F: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzb(v4, zzgs.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 0x40: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zza(v4, zzgs.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 65: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzb(v4, zzgs.zze(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 66: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzf(v4, zzgs.zzd(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 67: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zze(v4, zzgs.zze(object0, ((long)(v3 & 0xFFFFF))));
                    }
                    break;
                }
                case 68: {
                    if(this.zza(object0, v4, v1)) {
                        zzis0.zzb(v4, unsafe0.getObject(object0, ((long)(v3 & 0xFFFFF))), this.zza(v1));
                    }
                }
            }
            v1 += 3;
        }
        Map.Entry map$Entry2 = map$Entry1;
        while(map$Entry2 != null) {
            this.zzr.zza(zzis0, map$Entry2);
            if(iterator0.hasNext()) {
                Object object3 = iterator0.next();
                map$Entry2 = (Map.Entry)object3;
                continue;
            }
            map$Entry2 = null;
        }
        zzgs.zza(this.zzq, object0, zzis0);
    }

    private final void zzb(Object object0, Object object1, int v) {
        int v1 = this.zzd(v);
        int v2 = this.zzc[v];
        if(!this.zza(object1, v2, v)) {
            return;
        }
        Object object2 = zzib.zzf(object0, ((long)(v1 & 0xFFFFF)));
        Object object3 = zzib.zzf(object1, ((long)(v1 & 0xFFFFF)));
        if(object2 != null && object3 != null) {
            zzib.zza(object0, ((long)(v1 & 0xFFFFF)), zzff.zza(object2, object3));
            this.zzb(object0, v2, v);
            return;
        }
        if(object3 != null) {
            zzib.zza(object0, ((long)(v1 & 0xFFFFF)), object3);
            this.zzb(object0, v2, v);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final int zzb(Object object0) {
        int v23;
        int v22;
        int v21;
        int v20;
        int v19;
        int v17;
        int v9;
        int v8;
        int v7;
        if(this.zzj) {
            Unsafe unsafe0 = zzgs.zzb;
            int v1 = 0;
            for(int v = 0; v < this.zzc.length; v += 3) {
                int v2 = this.zzd(v);
                int v3 = (v2 & 0xFF00000) >>> 20;
                int v4 = this.zzc[v];
                long v5 = (long)(v2 & 0xFFFFF);
                int v6 = v3 < zzex.zza.zza() || v3 > zzex.zzb.zza() ? 0 : this.zzc[v + 2] & 0xFFFFF;
                switch(v3) {
                    case 0: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzb(v4, 0.0);
                        }
                        break;
                    }
                    case 1: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzb(v4, 0.0f);
                        }
                        break;
                    }
                    case 2: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzd(v4, zzib.zzb(object0, v5));
                        }
                        break;
                    }
                    case 3: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zze(v4, zzib.zzb(object0, v5));
                        }
                        break;
                    }
                    case 4: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzf(v4, zzib.zza(object0, v5));
                        }
                        break;
                    }
                    case 5: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzg(v4, 0L);
                        }
                        break;
                    }
                    case 6: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzi(v4, 0);
                        }
                        break;
                    }
                    case 7: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzb(v4, true);
                        }
                        break;
                    }
                    case 8: {
                        if(this.zza(object0, v)) {
                            Object object1 = zzib.zzf(object0, v5);
                            v1 += ((object1 instanceof zzdu) ? zzen.zzc(v4, ((zzdu)object1)) : zzen.zzb(v4, ((String)object1)));
                        }
                        break;
                    }
                    case 9: {
                        if(this.zza(object0, v)) {
                            v1 += zzhf.zza(v4, zzib.zzf(object0, v5), this.zza(v));
                        }
                        break;
                    }
                    case 10: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzc(v4, ((zzdu)zzib.zzf(object0, v5)));
                        }
                        break;
                    }
                    case 11: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzg(v4, zzib.zza(object0, v5));
                        }
                        break;
                    }
                    case 12: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzk(v4, zzib.zza(object0, v5));
                        }
                        break;
                    }
                    case 13: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzj(v4, 0);
                        }
                        break;
                    }
                    case 14: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzh(v4, 0L);
                        }
                        break;
                    }
                    case 15: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzh(v4, zzib.zza(object0, v5));
                        }
                        break;
                    }
                    case 16: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzf(v4, zzib.zzb(object0, v5));
                        }
                        break;
                    }
                    case 17: {
                        if(this.zza(object0, v)) {
                            v1 += zzen.zzc(v4, ((zzgo)zzib.zzf(object0, v5)), this.zza(v));
                        }
                        break;
                    }
                    case 18: {
                        v1 += zzhf.zzi(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 19: {
                        v1 += zzhf.zzh(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 20: {
                        v1 += zzhf.zza(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 21: {
                        v1 += zzhf.zzb(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 22: {
                        v1 += zzhf.zze(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 23: {
                        v1 += zzhf.zzi(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 24: {
                        v1 += zzhf.zzh(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 25: {
                        v1 += zzhf.zzj(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 26: {
                        v1 += zzhf.zza(v4, zzgs.zza(object0, v5));
                        break;
                    }
                    case 27: {
                        v1 += zzhf.zza(v4, zzgs.zza(object0, v5), this.zza(v));
                        break;
                    }
                    case 28: {
                        v1 += zzhf.zzb(v4, zzgs.zza(object0, v5));
                        break;
                    }
                    case 29: {
                        v1 += zzhf.zzf(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 30: {
                        v1 += zzhf.zzd(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 0x1F: {
                        v1 += zzhf.zzh(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 0x20: {
                        v1 += zzhf.zzi(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 33: {
                        v1 += zzhf.zzg(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 34: {
                        v1 += zzhf.zzc(v4, zzgs.zza(object0, v5), false);
                        break;
                    }
                    case 35: {
                        v7 = zzhf.zzi(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 36: {
                        v7 = zzhf.zzh(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 37: {
                        v7 = zzhf.zza(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 38: {
                        v7 = zzhf.zzb(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 39: {
                        v7 = zzhf.zze(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 40: {
                        v7 = zzhf.zzi(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 41: {
                        v7 = zzhf.zzh(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 42: {
                        v7 = zzhf.zzj(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 43: {
                        v7 = zzhf.zzf(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 44: {
                        v7 = zzhf.zzd(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 45: {
                        v7 = zzhf.zzh(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 46: {
                        v7 = zzhf.zzi(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 0x2F: {
                        v7 = zzhf.zzg(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 0x30: {
                        v7 = zzhf.zzc(((List)unsafe0.getObject(object0, v5)));
                        if(v7 <= 0) {
                            break;
                        }
                        if(this.zzk) {
                            unsafe0.putInt(object0, ((long)v6), v7);
                        }
                        v8 = zzen.zze(v4);
                        v9 = zzen.zzg(v7);
                        v1 += v8 + v9 + v7;
                        break;
                    }
                    case 49: {
                        v1 += zzhf.zzb(v4, zzgs.zza(object0, v5), this.zza(v));
                        break;
                    }
                    case 50: {
                        Object object2 = zzib.zzf(object0, v5);
                        Object object3 = this.zzb(v);
                        v1 += this.zzs.zza(v4, object2, object3);
                        break;
                    }
                    case 51: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzb(v4, 0.0);
                        }
                        break;
                    }
                    case 52: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzb(v4, 0.0f);
                        }
                        break;
                    }
                    case 53: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzd(v4, zzgs.zze(object0, v5));
                        }
                        break;
                    }
                    case 54: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zze(v4, zzgs.zze(object0, v5));
                        }
                        break;
                    }
                    case 55: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzf(v4, zzgs.zzd(object0, v5));
                        }
                        break;
                    }
                    case 56: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzg(v4, 0L);
                        }
                        break;
                    }
                    case 57: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzi(v4, 0);
                        }
                        break;
                    }
                    case 58: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzb(v4, true);
                        }
                        break;
                    }
                    case 59: {
                        if(this.zza(object0, v4, v)) {
                            Object object4 = zzib.zzf(object0, v5);
                            v1 += ((object4 instanceof zzdu) ? zzen.zzc(v4, ((zzdu)object4)) : zzen.zzb(v4, ((String)object4)));
                        }
                        break;
                    }
                    case 60: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzhf.zza(v4, zzib.zzf(object0, v5), this.zza(v));
                        }
                        break;
                    }
                    case 61: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzc(v4, ((zzdu)zzib.zzf(object0, v5)));
                        }
                        break;
                    }
                    case 62: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzg(v4, zzgs.zzd(object0, v5));
                        }
                        break;
                    }
                    case 0x3F: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzk(v4, zzgs.zzd(object0, v5));
                        }
                        break;
                    }
                    case 0x40: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzj(v4, 0);
                        }
                        break;
                    }
                    case 65: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzh(v4, 0L);
                        }
                        break;
                    }
                    case 66: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzh(v4, zzgs.zzd(object0, v5));
                        }
                        break;
                    }
                    case 67: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzf(v4, zzgs.zze(object0, v5));
                        }
                        break;
                    }
                    case 68: {
                        if(this.zza(object0, v4, v)) {
                            v1 += zzen.zzc(v4, ((zzgo)zzib.zzf(object0, v5)), this.zza(v));
                        }
                    }
                }
            }
            return v1 + zzgs.zza(this.zzq, object0);
        }
        Unsafe unsafe1 = zzgs.zzb;
        int v11 = 0;
        int v12 = -1;
        int v13 = 0;
        for(int v10 = 0; v10 < this.zzc.length; v10 += 3) {
            int v14 = this.zzd(v10);
            int[] arr_v = this.zzc;
            int v15 = arr_v[v10];
            int v16 = (v14 & 0xFF00000) >>> 20;
            if(v16 <= 17) {
                v17 = arr_v[v10 + 2];
                int v18 = v17 & 0xFFFFF;
                v19 = 1 << (v17 >>> 20);
                if(v18 == v12) {
                    v18 = v12;
                }
                else {
                    v13 = unsafe1.getInt(object0, ((long)v18));
                }
                v12 = v18;
            }
            else {
                v17 = !this.zzk || v16 < zzex.zza.zza() || v16 > zzex.zzb.zza() ? 0 : this.zzc[v10 + 2] & 0xFFFFF;
                v19 = 0;
            }
            switch(v16) {
                case 0: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzb(v15, 0.0);
                    }
                    break;
                }
                case 1: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzb(v15, 0.0f);
                    }
                    break;
                }
                case 2: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzd(v15, unsafe1.getLong(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 3: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zze(v15, unsafe1.getLong(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 4: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzf(v15, unsafe1.getInt(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 5: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzg(v15, 0L);
                    }
                    break;
                }
                case 6: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzi(v15, 0);
                    }
                    break;
                }
                case 7: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzb(v15, true);
                    }
                    break;
                }
                case 8: {
                    if((v13 & v19) != 0) {
                        Object object5 = unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)));
                        v11 += ((object5 instanceof zzdu) ? zzen.zzc(v15, ((zzdu)object5)) : zzen.zzb(v15, ((String)object5)));
                    }
                    break;
                }
                case 9: {
                    if((v13 & v19) != 0) {
                        v11 += zzhf.zza(v15, unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF))), this.zza(v10));
                    }
                    break;
                }
                case 10: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzc(v15, ((zzdu)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    }
                    break;
                }
                case 11: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzg(v15, unsafe1.getInt(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 12: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzk(v15, unsafe1.getInt(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 13: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzj(v15, 0);
                    }
                    break;
                }
                case 14: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzh(v15, 0L);
                    }
                    break;
                }
                case 15: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzh(v15, unsafe1.getInt(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 16: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzf(v15, unsafe1.getLong(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 17: {
                    if((v13 & v19) != 0) {
                        v11 += zzen.zzc(v15, ((zzgo)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), this.zza(v10));
                    }
                    break;
                }
                case 18: {
                    v11 += zzhf.zzi(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    break;
                }
                case 19: {
                    v20 = zzhf.zzh(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 20: {
                    v20 = zzhf.zza(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 21: {
                    v20 = zzhf.zzb(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 22: {
                    v20 = zzhf.zze(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 23: {
                    v20 = zzhf.zzi(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 24: {
                    v20 = zzhf.zzh(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 25: {
                    v20 = zzhf.zzj(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 26: {
                    v11 += zzhf.zza(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    break;
                }
                case 27: {
                    v11 += zzhf.zza(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), this.zza(v10));
                    break;
                }
                case 28: {
                    v11 += zzhf.zzb(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    break;
                }
                case 29: {
                    v11 += zzhf.zzf(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    break;
                }
                case 30: {
                    v20 = zzhf.zzd(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 0x1F: {
                    v20 = zzhf.zzh(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 0x20: {
                    v20 = zzhf.zzi(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 33: {
                    v20 = zzhf.zzg(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 34: {
                    v20 = zzhf.zzc(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), false);
                    v11 += v20;
                    break;
                }
                case 35: {
                    v21 = zzhf.zzi(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 36: {
                    v21 = zzhf.zzh(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 37: {
                    v21 = zzhf.zza(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 38: {
                    v21 = zzhf.zzb(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 39: {
                    v21 = zzhf.zze(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 40: {
                    v21 = zzhf.zzi(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 41: {
                    v21 = zzhf.zzh(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 42: {
                    v21 = zzhf.zzj(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 43: {
                    v21 = zzhf.zzf(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 44: {
                    v21 = zzhf.zzd(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 45: {
                    v21 = zzhf.zzh(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 46: {
                    v21 = zzhf.zzi(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 0x2F: {
                    v21 = zzhf.zzg(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 0x30: {
                    v21 = zzhf.zzc(((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    if(v21 <= 0) {
                        break;
                    }
                    if(this.zzk) {
                        unsafe1.putInt(object0, ((long)v17), v21);
                    }
                    v22 = zzen.zze(v15);
                    v23 = zzen.zzg(v21);
                    v11 += v22 + v23 + v21;
                    break;
                }
                case 49: {
                    v11 += zzhf.zzb(v15, ((List)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), this.zza(v10));
                    break;
                }
                case 50: {
                    Object object6 = unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)));
                    Object object7 = this.zzb(v10);
                    v11 += this.zzs.zza(v15, object6, object7);
                    break;
                }
                case 51: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzb(v15, 0.0);
                    }
                    break;
                }
                case 52: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzb(v15, 0.0f);
                    }
                    break;
                }
                case 53: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzd(v15, zzgs.zze(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 54: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zze(v15, zzgs.zze(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 55: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzf(v15, zzgs.zzd(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 56: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzg(v15, 0L);
                    }
                    break;
                }
                case 57: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzi(v15, 0);
                    }
                    break;
                }
                case 58: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzb(v15, true);
                    }
                    break;
                }
                case 59: {
                    if(this.zza(object0, v15, v10)) {
                        Object object8 = unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)));
                        v11 += ((object8 instanceof zzdu) ? zzen.zzc(v15, ((zzdu)object8)) : zzen.zzb(v15, ((String)object8)));
                    }
                    break;
                }
                case 60: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzhf.zza(v15, unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF))), this.zza(v10));
                    }
                    break;
                }
                case 61: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzc(v15, ((zzdu)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))));
                    }
                    break;
                }
                case 62: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzg(v15, zzgs.zzd(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 0x3F: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzk(v15, zzgs.zzd(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 0x40: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzj(v15, 0);
                    }
                    break;
                }
                case 65: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzh(v15, 0L);
                    }
                    break;
                }
                case 66: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzh(v15, zzgs.zzd(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 67: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzf(v15, zzgs.zze(object0, ((long)(v14 & 0xFFFFF))));
                    }
                    break;
                }
                case 68: {
                    if(this.zza(object0, v15, v10)) {
                        v11 += zzen.zzc(v15, ((zzgo)unsafe1.getObject(object0, ((long)(v14 & 0xFFFFF)))), this.zza(v10));
                    }
                }
            }
        }
        int v25 = v11 + zzgs.zza(this.zzq, object0);
        if(this.zzh) {
            zzew zzew0 = this.zzr.zza(object0);
            int v26 = 0;
            for(int v24 = 0; v24 < zzew0.zza.zzc(); ++v24) {
                Map.Entry map$Entry0 = zzew0.zza.zzb(v24);
                v26 += zzew.zza(((zzey)map$Entry0.getKey()), map$Entry0.getValue());
            }
            for(Object object9: zzew0.zza.zzd()) {
                v26 += zzew.zza(((zzey)((Map.Entry)object9).getKey()), ((Map.Entry)object9).getValue());
            }
            return v25 + v26;
        }
        return v25;
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zzb(Object object0, Object object1) {
    }

    private static float zzc(Object object0, long v) {
    }

    private final zzfk zzc(int v) {
        return (zzfk)this.zzd[(v / 3 << 1) + 1];
    }

    private final boolean zzc(Object object0, Object object1, int v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final void zzc(Object object0) {
    }

    private final int zzd(int v) {
    }

    private static int zzd(Object object0, long v) {
    }

    @Override  // com.google.android.gms.internal.measurement.zzhd
    public final boolean zzd(Object object0) {
    }

    private final int zze(int v) {
        return this.zzc[v + 2];
    }

    private static long zze(Object object0, long v) {
    }

    private static zzhy zze(Object object0) {
    }

    private static boolean zzf(int v) {
    }

    private static boolean zzf(Object object0, long v) {
    }

    private final int zzg(int v) {
        return v < this.zze || v > this.zzf ? -1 : this.zzb(v, 0);
    }
}

