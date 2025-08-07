package com.dji.service.popup.controller;

import android.content.Context;
import com.dji.service.popup.IDJIPopupInject;

public class DJIPopupParamManager {
    private static String hhi;
    private static IDJIPopupInject hoB;
    private static volatile DJIPopupParamManager hoE;
    private static String hoF;
    private static String hoG;
    private static String hoH;
    private boolean hoI;
    private boolean hoJ;
    private DJIPopupGetter hoK;
    private final String hoL;
    private final String hoM;
    private final String hoN;
    private final String hoO;
    private Context mContext;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, IDJIPopupInject iDJIPopupInject0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1, String s2) {
    }

    public void Xx(String s, String s1) {
        synchronized(this) {
            if(!s.equals(DJIPopupParamManager.hhi)) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            DJIPopupParamManager.hoH = s1;
            this.ccq();
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public void ccp() {
        synchronized(this) {
            this.ccr();
            this.ccq();
        }
    }

    private void ccq() {
    }

    private void ccr() {
    }

    private void clearData() {
        DJIPopupParamManager.hhi = null;
        DJIPopupParamManager.hoF = null;
        DJIPopupParamManager.hoG = null;
        DJIPopupParamManager.hoH = null;
        this.hoI = false;
    }

    public static DJIPopupParamManager getInstance() {
    }

    public void init() {
    }

    public void mZ(boolean z) {
    }
}

