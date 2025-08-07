package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Map;

public abstract class FastJsonResponse {
    public static class Field extends AbstractSafeParcelable {
        public static final zai CREATOR;
        private final int zalf;
        protected final int zapr;
        protected final boolean zaps;
        protected final int zapt;
        protected final boolean zapu;
        protected final String zapv;
        protected final int zapw;
        protected final Class zapx;
        private final String zapy;
        private zak zapz;
        private FieldConverter zaqa;

        static {
        }

        Field(int v, int v1, boolean z, int v2, boolean z1, String s, int v3, String s1, zaa zaa0) {
        }

        private Field(int v, boolean z, int v1, boolean z1, String s, int v2, Class class0, FieldConverter fastJsonResponse$FieldConverter0) {
        }

        public final Object convert(Object object0) {
        }

        public final Object convertBack(Object object0) {
            return this.zaqa.convertBack(object0);
        }

        public static Field forBase64(String s, int v) {
        }

        public static Field forBoolean(String s, int v) {
        }

        public static Field forConcreteType(String s, int v, Class class0) {
        }

        public static Field forConcreteTypeArray(String s, int v, Class class0) {
        }

        public static Field forDouble(String s, int v) {
        }

        public static Field forFloat(String s, int v) {
        }

        public static Field forInteger(String s, int v) {
        }

        public static Field forLong(String s, int v) {
        }

        public static Field forString(String s, int v) {
            return new Field(7, false, 7, false, s, v, null, null);
        }

        public static Field forStrings(String s, int v) {
        }

        public int getSafeParcelableFieldId() {
        }

        @Override
        public String toString() {
        }

        public static Field withConverter(String s, int v, FieldConverter fastJsonResponse$FieldConverter0, boolean z) {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        static FieldConverter zaa(Field fastJsonResponse$Field0) {
        }

        public final void zaa(zak zak0) {
        }

        public final Field zacl() {
        }

        private final String zacm() {
        }

        public final boolean zacn() {
            return this.zaqa != null;
        }

        private final zaa zaco() {
            return this.zaqa == null ? null : zaa.zaa(this.zaqa);
        }

        public final FastJsonResponse zacp() throws InstantiationException, IllegalAccessException {
        }

        public final Map zacq() {
        }
    }

    public interface FieldConverter {
        Object convert(Object arg1);

        Object convertBack(Object arg1);

        int zacj();

        int zack();
    }

    public void addConcreteTypeArrayInternal(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public void addConcreteTypeInternal(Field fastJsonResponse$Field0, String s, FastJsonResponse fastJsonResponse0) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    public abstract Map getFieldMappings();

    protected Object getFieldValue(Field fastJsonResponse$Field0) {
    }

    protected abstract Object getValueObject(String arg1);

    protected boolean isFieldSet(Field fastJsonResponse$Field0) {
    }

    protected abstract boolean isPrimitiveFieldSet(String arg1);

    protected void setBooleanInternal(Field fastJsonResponse$Field0, String s, boolean z) {
    }

    protected void setDecodedBytesInternal(Field fastJsonResponse$Field0, String s, byte[] arr_b) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    protected void setIntegerInternal(Field fastJsonResponse$Field0, String s, int v) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    protected void setLongInternal(Field fastJsonResponse$Field0, String s, long v) {
    }

    protected void setStringInternal(Field fastJsonResponse$Field0, String s, String s1) {
    }

    protected void setStringsInternal(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    @Override
    public String toString() {
    }

    private final void zaa(Field fastJsonResponse$Field0, Object object0) {
    }

    private static void zaa(StringBuilder stringBuilder0, Field fastJsonResponse$Field0, Object object0) {
    }

    private static boolean zaa(String s, Object object0) {
        if(object0 == null) {
            if(Log.isLoggable("FastJsonResponse", 6)) {
                Log.e("FastJsonResponse", "Output field (" + s + ") has a null value, but expected a primitive");
            }
            return false;
        }
        return true;
    }

    public final void zaa(Field fastJsonResponse$Field0, double f) {
        if(Field.zaa(fastJsonResponse$Field0) != null) {
            this.zaa(fastJsonResponse$Field0, Double.valueOf(f));
            return;
        }
        this.zaa(fastJsonResponse$Field0, fastJsonResponse$Field0.zapv, f);
    }

    public final void zaa(Field fastJsonResponse$Field0, float f) {
    }

    public final void zaa(Field fastJsonResponse$Field0, int v) {
        if(Field.zaa(fastJsonResponse$Field0) != null) {
            this.zaa(fastJsonResponse$Field0, Integer.valueOf(v));
            return;
        }
        this.setIntegerInternal(fastJsonResponse$Field0, fastJsonResponse$Field0.zapv, v);
    }

    public final void zaa(Field fastJsonResponse$Field0, long v) {
    }

    public final void zaa(Field fastJsonResponse$Field0, String s) {
    }

    protected void zaa(Field fastJsonResponse$Field0, String s, double f) {
    }

    protected void zaa(Field fastJsonResponse$Field0, String s, float f) {
    }

    protected void zaa(Field fastJsonResponse$Field0, String s, BigDecimal bigDecimal0) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    protected void zaa(Field fastJsonResponse$Field0, String s, BigInteger bigInteger0) {
    }

    protected void zaa(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    protected void zaa(Field fastJsonResponse$Field0, String s, Map map0) {
    }

    public final void zaa(Field fastJsonResponse$Field0, BigDecimal bigDecimal0) {
    }

    public final void zaa(Field fastJsonResponse$Field0, BigInteger bigInteger0) {
    }

    public final void zaa(Field fastJsonResponse$Field0, ArrayList arrayList0) {
        if(Field.zaa(fastJsonResponse$Field0) != null) {
            this.zaa(fastJsonResponse$Field0, arrayList0);
            return;
        }
        this.zaa(fastJsonResponse$Field0, fastJsonResponse$Field0.zapv, arrayList0);
    }

    public final void zaa(Field fastJsonResponse$Field0, Map map0) {
    }

    public final void zaa(Field fastJsonResponse$Field0, boolean z) {
    }

    public final void zaa(Field fastJsonResponse$Field0, byte[] arr_b) {
        if(Field.zaa(fastJsonResponse$Field0) != null) {
            this.zaa(fastJsonResponse$Field0, arr_b);
            return;
        }
        this.setDecodedBytesInternal(fastJsonResponse$Field0, fastJsonResponse$Field0.zapv, arr_b);
    }

    protected static Object zab(Field fastJsonResponse$Field0, Object object0) {
    }

    protected void zab(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public final void zab(Field fastJsonResponse$Field0, ArrayList arrayList0) {
    }

    protected void zac(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    public final void zac(Field fastJsonResponse$Field0, ArrayList arrayList0) {
    }

    protected void zad(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    public final void zad(Field fastJsonResponse$Field0, ArrayList arrayList0) {
    }

    protected void zae(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public final void zae(Field fastJsonResponse$Field0, ArrayList arrayList0) {
        if(Field.zaa(fastJsonResponse$Field0) != null) {
            this.zaa(fastJsonResponse$Field0, arrayList0);
            return;
        }
        this.zae(fastJsonResponse$Field0, fastJsonResponse$Field0.zapv, arrayList0);
    }

    protected void zaf(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    public final void zaf(Field fastJsonResponse$Field0, ArrayList arrayList0) {
    }

    protected void zag(Field fastJsonResponse$Field0, String s, ArrayList arrayList0) {
    }

    public final void zag(Field fastJsonResponse$Field0, ArrayList arrayList0) {
    }

    public final void zah(Field fastJsonResponse$Field0, ArrayList arrayList0) {
    }
}

