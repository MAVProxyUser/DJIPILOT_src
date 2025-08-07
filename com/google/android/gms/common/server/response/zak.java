package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR;
    private final int zalf;
    private final HashMap zaqv;
    private final ArrayList zaqw;
    private final String zaqx;

    static {
    }

    zak(int v, ArrayList arrayList0, String s) {
    }

    public zak(Class class0) {
    }

    @Override
    public final String toString() {
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
    }

    public final void zaa(Class class0, Map map0) {
    }

    public final boolean zaa(Class class0) {
    }

    public final void zacr() {
        Iterator iterator0 = this.zaqv.keySet().iterator();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Map map0 = (Map)this.zaqv.get(((String)object0));
            Iterator iterator1 = map0.keySet().iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    continue label_1;
                }
                Object object1 = iterator1.next();
                ((Field)map0.get(((String)object1))).zaa(this);
            }
        }
    }

    public final void zacs() {
    }

    public final String zact() {
        return this.zaqx;
    }

    public final Map zai(String s) {
    }
}

