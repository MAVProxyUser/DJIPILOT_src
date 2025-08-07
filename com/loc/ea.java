package com.loc;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager.CellInfoCallback;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public final class ea {
    final class a extends TelephonyManager.CellInfoCallback {
        final ea a;

        a(ea ea0) {
        }

        @Override  // android.telephony.TelephonyManager$CellInfoCallback
        public final void onCellInfo(List list0) {
        }
    }

    final class b extends PhoneStateListener {
        final ea a;

        b(ea ea0) {
        }

        @Override  // android.telephony.PhoneStateListener
        public final void onCellInfoChanged(List list0) {
        }

        @Override  // android.telephony.PhoneStateListener
        public final void onCellLocationChanged(CellLocation cellLocation0) {
        }

        @Override  // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState0) {
        }

        @Override  // android.telephony.PhoneStateListener
        public final void onSignalStrengthChanged(int v) {
        }

        @Override  // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength0) {
            if(signalStrength0 == null) {
                return;
            }
            int v = 0xFFFFFF8F;
            try {
                switch(this.a.a) {
                    case 1: {
                        v = et.a(signalStrength0.getGsmSignalStrength());
                        break;
                    }
                    case 2: {
                        v = signalStrength0.getCdmaDbm();
                    }
                }
                ea.a(this.a, v);
                if(ea.f(this.a) != null) {
                    ea.f(this.a).c();
                }
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    int a;
    ArrayList b;
    ArrayList c;
    TelephonyManager d;
    long e;
    CellLocation f;
    boolean g;
    PhoneStateListener h;
    String i;
    boolean j;
    StringBuilder k;
    private Context l;
    private String m;
    private ArrayList n;
    private int o;
    private dy p;
    private Object q;
    private int r;
    private long s;
    private TelephonyManager.CellInfoCallback t;
    private boolean u;
    private static boolean v;
    private ds w;
    private boolean x;
    private Object y;

    static {
    }

    public ea(Context context0) {
    }

    static long a(ea ea0, long v) {
    }

    static CellLocation a(ea ea0, List list0) {
    }

    private CellLocation a(Object object0, String s, Object[] arr_object) {
        if(object0 == null) {
            return null;
        }
        try {
            Object object1 = eq.a(object0, s, arr_object);
            CellLocation cellLocation0 = object1 == null ? null : ((CellLocation)object1);
            return this.b(cellLocation0) ? cellLocation0 : null;
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    private CellLocation a(List list0) {
    }

    private static dz a(int v, boolean z, int v1, int v2, int v3, int v4, int v5) {
    }

    private dz a(CellInfo cellInfo0) {
    }

    private dz a(CellInfoCdma cellInfoCdma0, boolean z) {
    }

    private static dz a(NeighboringCellInfo neighboringCellInfo0, String[] arr_s) {
    }

    static Object a(ea ea0) {
    }

    private void a(CellLocation cellLocation0, String[] arr_s, boolean z) {
    }

    static void a(ea ea0, int v) {
    }

    private void a(boolean z) {
        int v1;
        CellLocation cellLocation0;
        int v;
        String[] arr_s;
        synchronized(this) {
            arr_s = et.a(this.d);
            v = 1;
            switch(this.c(this.f)) {
                case 1: {
                    this.a(this.f, arr_s, z);
                    break;
                }
                case 2: {
                    goto label_8;
                }
                default: {
                    return;
                }
            }
        }
        return;
        try {
        label_8:
            cellLocation0 = this.f;
            if(cellLocation0 != null) {
                this.b.clear();
                goto label_11;
            }
            return;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    label_11:
        if(this.q != null) {
            try {
                Field field0 = cellLocation0.getClass().getDeclaredField("mGsmCellLoc");
                if(!field0.isAccessible()) {
                    field0.setAccessible(true);
                }
                GsmCellLocation gsmCellLocation0 = (GsmCellLocation)field0.get(cellLocation0);
                if(gsmCellLocation0 != null && (this.b(gsmCellLocation0))) {
                    this.a(gsmCellLocation0, arr_s, z);
                    v1 = 1;
                    goto label_21;
                }
            }
            catch(Throwable unused_ex) {
            }
            v1 = 0;
        label_21:
            if(v1 == 0) {
                goto label_24;
            }
            return;
        }
        try {
        label_24:
            boolean z1 = this.b(cellLocation0);
        }
        catch(Throwable throwable1) {
            goto label_47;
        }
        if(!z1) {
            return;
        }
        try {
            this.a = 2;
            dz dz0 = new dz(2, true);
            dz0.a = Integer.parseInt(arr_s[0]);
            dz0.b = Integer.parseInt(arr_s[1]);
            dz0.g = eq.b(cellLocation0, "getSystemId", new Object[0]);
            dz0.h = eq.b(cellLocation0, "getNetworkId", new Object[0]);
            dz0.i = eq.b(cellLocation0, "getBaseStationId", new Object[0]);
            dz0.j = this.o;
            dz0.e = eq.b(cellLocation0, "getBaseStationLatitude", new Object[0]);
            dz0.f = eq.b(cellLocation0, "getBaseStationLongitude", new Object[0]);
            if(dz0.e != dz0.f || dz0.e <= 0) {
                v = 0;
            }
            if(dz0.e < 0 || dz0.f < 0 || dz0.e == 0x7FFFFFFF || dz0.f == 0x7FFFFFFF || v != 0) {
                dz0.e = 0;
                dz0.f = 0;
            }
            if(!this.b.contains(dz0)) {
                this.b.add(dz0);
            }
            return;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_47:
            en.a(throwable1, "CgiManager", "hdlCdmaLocChange");
            return;
        }
        catch(Throwable throwable0) {
        }
        throw throwable0;
    }

    public static boolean a(int v) {
    }

    private static boolean a(int v, int v1) {
    }

    public final List a() {
    }

    public final void a(ds ds0) {
    }

    public final void a(boolean z, boolean z1) {
    }

    final boolean a(CellLocation cellLocation0) {
    }

    private void b(int v) {
    }

    private void b(boolean z, boolean z1) {
    }

    private boolean b(CellLocation cellLocation0) {
    }

    static boolean b(ea ea0) {
    }

    public final ArrayList b() {
    }

    private int c(CellLocation cellLocation0) {
    }

    static void c(ea ea0) {
    }

    private static boolean c(int v) {
        switch(v) {
            case -1: 
            case 0: {
                return false;
            }
            default: {
                return v <= 0xFFFF;
            }
        }
    }

    public final ArrayList c() {
    }

    private static boolean d(int v) {
    }

    static boolean d(ea ea0) {
        ea0.u = true;
        return true;
    }

    public final dz d() {
    }

    static void e(ea ea0) {
    }

    public final int e() {
    }

    static ds f(ea ea0) {
    }

    public final int f() {
    }

    public final TelephonyManager g() {
    }

    public final void h() {
    }

    final void i() {
    }

    public final String j() {
        return this.i;
    }

    public final String k() {
    }

    public final String l() {
        String s;
        synchronized(this) {
            if(this.j) {
                this.i();
            }
            if(this.k == null) {
                this.k = new StringBuilder();
            }
            else {
                this.k.delete(0, this.k.length());
            }
            if((this.a & 3) == 1) {
                for(int v = 1; v < this.b.size(); ++v) {
                    StringBuilder stringBuilder0 = this.k;
                    stringBuilder0.append("#");
                    stringBuilder0.append(((dz)this.b.get(v)).b);
                    StringBuilder stringBuilder1 = this.k;
                    stringBuilder1.append("|");
                    stringBuilder1.append(((dz)this.b.get(v)).c);
                    StringBuilder stringBuilder2 = this.k;
                    stringBuilder2.append("|");
                    stringBuilder2.append(((dz)this.b.get(v)).d);
                }
            }
            if(this.k.length() > 0) {
                this.k.deleteCharAt(0);
            }
            s = this.k.toString();
        }
        return s;
    }

    public final boolean m() {
    }

    private CellLocation n() {
        TelephonyManager telephonyManager0 = this.d;
        if(telephonyManager0 != null) {
            try {
                CellLocation cellLocation0 = telephonyManager0.getCellLocation();
                this.i = null;
                if(this.b(cellLocation0)) {
                    this.f = cellLocation0;
                    return cellLocation0;
                }
            }
            catch(SecurityException securityException0) {
                this.i = securityException0.getMessage();
                return null;
            }
            catch(Throwable throwable0) {
                this.i = null;
                en.a(throwable0, "CgiManager", "getCellLocation");
                return null;
            }
        }
        return null;
    }

    private void o() {
    }

    private CellLocation p() {
    }

    private CellLocation q() {
    }

    private Class r() {
    }

    private int s() {
    }

    final class com.loc.ea.1 implements Runnable {
        final ea a;

        com.loc.ea.1(ea ea0) {
        }

        @Override
        public final void run() {
        }
    }

}

