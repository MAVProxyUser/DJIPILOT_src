package com.amap.api.mapcore.util;

import android.content.Context;
import android.os.Build.VERSION;
import android.telephony.CellIdentityGsm;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager.CellInfoCallback;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

public final class ky {
    final class a extends TelephonyManager.CellInfoCallback {
        final ky a;

        a(ky ky0) {
        }

        @Override  // android.telephony.TelephonyManager$CellInfoCallback
        public final void onCellInfo(List list0) {
        }
    }

    final class b extends PhoneStateListener {
        final ky a;

        b(ky ky0) {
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
            int v1 = 0xFFFFFF8F;
            try {
                switch(this.a.a) {
                    case 1: 
                    case 2: {
                        v1 = jz.a(v);
                    }
                }
                ky.a(this.a, v1);
            }
            catch(Throwable unused_ex) {
            }
        }

        @Override  // android.telephony.PhoneStateListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength0) {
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
    private kw p;
    private Object q;
    private int r;
    private long s;
    private TelephonyManager.CellInfoCallback t;
    private boolean u;
    private static boolean v;
    private kv w;
    private boolean x;
    private Object y;

    static {
    }

    public ky(Context context0) {
    }

    static long a(ky ky0, long v) {
    }

    static CellLocation a(ky ky0, List list0) {
    }

    private CellLocation a(Object object0, String s, Object[] arr_object) {
    }

    private CellLocation a(List list0) {
    }

    private static kx a(int v, boolean z, int v1, int v2, int v3, int v4, int v5) {
    }

    private kx a(CellInfo cellInfo0) {
    }

    private kx a(CellInfoCdma cellInfoCdma0, boolean z) {
    }

    private static kx a(CellInfoGsm cellInfoGsm0, boolean z) {
        if(cellInfoGsm0 != null && cellInfoGsm0.getCellIdentity() != null) {
            CellIdentityGsm cellIdentityGsm0 = cellInfoGsm0.getCellIdentity();
            return !ky.c(cellIdentityGsm0.getLac()) || !ky.d(cellIdentityGsm0.getCid()) ? null : ky.a(1, z, cellIdentityGsm0.getMcc(), cellIdentityGsm0.getMnc(), cellIdentityGsm0.getLac(), cellIdentityGsm0.getCid(), cellInfoGsm0.getCellSignalStrength().getDbm());
        }
        return null;
    }

    private static kx a(CellInfoLte cellInfoLte0, boolean z) {
    }

    private static kx a(CellInfoWcdma cellInfoWcdma0, boolean z) {
    }

    private kx a(CellLocation cellLocation0, String[] arr_s) {
    }

    private static kx a(NeighboringCellInfo neighboringCellInfo0, String[] arr_s) {
        try {
            kx kx0 = new kx(1, false);
            kx0.a = Integer.parseInt(arr_s[0]);
            kx0.b = Integer.parseInt(arr_s[1]);
            kx0.c = jx.b(neighboringCellInfo0, "getLac", new Object[0]);
            kx0.d = neighboringCellInfo0.getCid();
            kx0.j = jz.a(neighboringCellInfo0.getRssi());
            return kx0;
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "CgiManager", "getGsm");
            return null;
        }
    }

    static Object a(ky ky0) {
        return ky0.y;
    }

    private void a(CellLocation cellLocation0, String[] arr_s, boolean z) {
    }

    static void a(ky ky0, int v) {
    }

    public static boolean a(int v) {
        return v > 0 && v <= 15;
    }

    private static boolean a(int v, int v1) {
        switch(v) {
            case -1: 
            case 0: {
                return false;
            }
            default: {
                if(v <= 0xFFFF) {
                    switch(v1) {
                        case -1: 
                        case 0: 
                        case 0xFFFF: {
                            return false;
                        }
                        default: {
                            return v1 < 0xFFFFFFF;
                        }
                    }
                }
                return false;
            }
        }
    }

    public final List a() {
    }

    final boolean a(CellLocation cellLocation0) {
        String s;
        if(cellLocation0 == null) {
            return false;
        }
        switch(this.c(cellLocation0)) {
            case 1: {
                try {
                    return ky.a(((GsmCellLocation)cellLocation0).getLac(), ((GsmCellLocation)cellLocation0).getCid());
                }
                catch(Throwable throwable0) {
                    s = "cgiUseful Cgi.I_GSM_T";
                    jv.a(throwable0, "CgiManager", s);
                    return true;
                }
            }
            case 2: {
                break;
            }
            default: {
                return true;
            }
        }
        try {
            return jx.b(cellLocation0, "getSystemId", new Object[0]) > 0 && jx.b(cellLocation0, "getNetworkId", new Object[0]) >= 0 ? jx.b(cellLocation0, "getBaseStationId", new Object[0]) >= 0 : false;
        }
        catch(Throwable throwable0) {
            s = "cgiUseful Cgi.I_CDMA_T";
        }
        jv.a(throwable0, "CgiManager", s);
        return true;
    }

    private void b(int v) {
    }

    private void b(CellLocation cellLocation0, String[] arr_s) {
    }

    private boolean b(CellLocation cellLocation0) {
    }

    static boolean b(ky ky0) {
    }

    public final void b() {
    }

    private int c(CellLocation cellLocation0) {
    }

    static void c(ky ky0) {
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
        __monitor_enter(this);
        __monitor_exit(this);
        return this.b;
    }

    private static boolean d(int v) {
    }

    static boolean d(ky ky0) {
    }

    public final ArrayList d() {
        return this.n;
    }

    static void e(ky ky0) {
    }

    public final int e() {
    }

    static kv f(ky ky0) {
    }

    public final int f() {
        return this.a & 3;
    }

    public final TelephonyManager g() {
    }

    public final void h() {
        this.p.a();
        this.s = 0L;
        Object object0 = this.y;
        synchronized(object0) {
            this.x = true;
        }
        TelephonyManager telephonyManager0 = this.d;
        if(telephonyManager0 != null) {
            PhoneStateListener phoneStateListener0 = this.h;
            if(phoneStateListener0 != null) {
                try {
                    telephonyManager0.listen(phoneStateListener0, 0);
                    goto label_20;
                }
                catch(Throwable throwable1) {
                }
                jv.a(throwable1, "CgiManager", "destroy");
            }
        }
    label_20:
        this.h = null;
        this.o = 0xFFFFFF8F;
        this.d = null;
        this.q = null;
    }

    final void i() {
        synchronized(this) {
            this.i = null;
            this.f = null;
            this.a = 0;
            this.b.clear();
            this.n.clear();
        }
    }

    public final String j() {
    }

    private void k() {

        final class com.amap.api.mapcore.util.ky.1 implements Runnable {
            final ky a;

            com.amap.api.mapcore.util.ky.1() {
                ky.this = ky0;
                super();
            }

            @Override
            public final void run() {
            }
        }

    }

    private void l() {
    }

    private CellLocation m() {
    }

    private boolean n() {
    }

    private void o() {
    }

    private void p() {
    }

    private void q() {
        synchronized(this) {
            if(!this.j && this.d != null) {
                if(Build.VERSION.SDK_INT >= 29) {
                    if(this.t == null) {
                        this.t = new a(this);
                    }
                    this.d.requestCellInfoUpdate(hd.d(), this.t);
                }
                CellLocation cellLocation0 = this.s();
                if(!this.b(cellLocation0)) {
                    cellLocation0 = this.t();
                }
                if(this.b(cellLocation0)) {
                    this.f = cellLocation0;
                    this.s = jz.b();
                }
                else if(jz.b() - this.s > 60000L) {
                    this.f = null;
                    this.b.clear();
                    this.n.clear();
                }
            }
            this.g = true;
            if(this.b(this.f)) {
                this.r();
            }
        }
        try {
            if(jz.c() >= 18) {
                this.v();
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            if(this.d != null) {
                this.m = this.d.getNetworkOperator();
                if(!TextUtils.isEmpty(this.m)) {
                    this.a |= 8;
                }
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    private void r() {
        String[] arr_s;
        synchronized(this) {
            arr_s = jz.a(this.d);
            switch(this.c(this.f)) {
                case 1: {
                    this.a(this.f, arr_s, false);
                    break;
                }
                case 2: {
                    goto label_7;
                }
                default: {
                    return;
                }
            }
        }
        return;
        try {
        label_7:
            this.b(this.f, arr_s);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    private CellLocation s() {
        TelephonyManager telephonyManager0 = this.d;
        CellLocation cellLocation0 = null;
        if(telephonyManager0 == null) {
            return null;
        }
        if(jz.c() >= 18) {
            try {
                cellLocation0 = this.a(telephonyManager0.getAllCellInfo());
            }
            catch(SecurityException securityException0) {
                this.i = securityException0.getMessage();
            }
        }
        if(cellLocation0 != null) {
            return cellLocation0;
        }
        CellLocation cellLocation1 = this.m();
        if(this.b(cellLocation1)) {
            return cellLocation1;
        }
        CellLocation cellLocation2 = this.a(telephonyManager0, "getCellLocationExt", new Object[]{((int)1)});
        return cellLocation2 == null ? this.a(telephonyManager0, "getCellLocationGemini", new Object[]{((int)1)}) : cellLocation2;
    }

    private CellLocation t() {
        Integer integer0 = (int)1;
        if(!ky.v) {
            ky.v = true;
        }
        Object object0 = this.q;
        CellLocation cellLocation0 = null;
        if(object0 == null) {
            return null;
        }
        try {
            Class class0 = this.u();
            if(class0.isInstance(object0)) {
                Object object1 = class0.cast(object0);
                cellLocation0 = this.a(object1, "getCellLocation", new Object[0]);
                if(cellLocation0 != null) {
                    return cellLocation0;
                }
                cellLocation0 = this.a(object1, "getCellLocation", new Object[]{integer0});
                if(cellLocation0 != null) {
                    return cellLocation0;
                }
                cellLocation0 = this.a(object1, "getCellLocationGemini", new Object[]{integer0});
                return cellLocation0 == null ? this.a(object1, "getAllCellInfo", new Object[]{integer0}) : cellLocation0;
            }
        }
        catch(Throwable throwable0) {
            jv.a(throwable0, "CgiManager", "getSim2Cgi");
        }
        return cellLocation0;
    }

    private Class u() {
    }

    private void v() {
    }

    private int w() {
    }
}

