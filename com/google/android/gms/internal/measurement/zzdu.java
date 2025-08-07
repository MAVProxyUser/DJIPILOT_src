package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

public abstract class zzdu implements Serializable, Iterable {
    public static final zzdu zza;
    private static final zzea zzb;
    private int zzc;
    private static final Comparator zzd;

    static {
    }

    @Override
    public abstract boolean equals(Object arg1);

    @Override
    public final int hashCode() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), this.zza(), (this.zza() > 50 ? zzhr.zza(this.zza(0, 0x2F)) + "..." : zzhr.zza(this)));
    }

    static int zza(byte b) {
        return b & 0xFF;
    }

    public static zzdu zza(String s) {
    }

    static zzdu zza(byte[] arr_b) {
    }

    public static zzdu zza(byte[] arr_b, int v, int v1) {
    }

    public abstract byte zza(int arg1);

    public abstract int zza();

    protected abstract int zza(int arg1, int arg2, int arg3);

    public abstract zzdu zza(int arg1, int arg2);

    protected abstract String zza(Charset arg1);

    abstract void zza(zzdv arg1) throws IOException;

    private static int zzb(byte b) {
    }

    static int zzb(int v, int v1, int v2) {
    }

    abstract byte zzb(int arg1);

    public final String zzb() {
    }

    static zzec zzc(int v) {
    }

    public abstract boolean zzc();

    protected final int zzd() {
    }
}

