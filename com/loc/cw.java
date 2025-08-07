package com.loc;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.Iterator;
import java.util.List;

public final class cw {
    static final class a {
        int a;
        long b;
        boolean c;

        private a() {
        }

        a(byte b) {
        }
    }

    private LongSparseArray a;
    private LongSparseArray b;
    private LongSparseArray c;
    private LongSparseArray d;
    private Object e;
    private Object f;
    private static volatile cw g;
    private static Object h;

    static {
    }

    public static cw a() {
        if(cw.g == null) {
            Object object0 = cw.h;
            synchronized(object0) {
                if(cw.g == null) {
                    cw.g = new cw();
                }
                return cw.g;
            }
        }
        return cw.g;
    }

    private static short a(LongSparseArray longSparseArray0, long v) {
    }

    private static void a(List list0, LongSparseArray longSparseArray0, LongSparseArray longSparseArray1) {
        long v = SystemClock.elapsedRealtime();
        Iterator iterator0 = list0.iterator();
        if(longSparseArray0.size() == 0) {
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                a cw$a0 = new a(0);
                cw$a0.a = ((cv)object0).b();
                cw$a0.b = v;
                cw$a0.c = false;
                longSparseArray1.put(((cv)object0).a(), cw$a0);
            }
            return;
        }
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            cv cv0 = (cv)object1;
            long v1 = cv0.a();
            a cw$a1 = (a)longSparseArray0.get(v1);
            if(cw$a1 == null) {
                cw$a1 = new a(0);
                goto label_21;
            }
            else if(cw$a1.a != cv0.b()) {
            label_21:
                cw$a1.a = cv0.b();
                cw$a1.b = v;
                cw$a1.c = true;
            }
            longSparseArray1.put(v1, cw$a1);
        }
    }

    final short a(long v) {
    }

    final void a(List list0) {
    }

    final short b(long v) {
    }

    final void b(List list0) {
    }
}

