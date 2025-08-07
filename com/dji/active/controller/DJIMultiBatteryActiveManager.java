package com.dji.active.controller;

import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;

public class DJIMultiBatteryActiveManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActivedOneofMultiBattery extends Enum {
        public static final enum ActivedOneofMultiBattery TRUE;
        private static final ActivedOneofMultiBattery[] bIP;

        static {
            ActivedOneofMultiBattery.TRUE = new ActivedOneofMultiBattery("TRUE", 0);
            ActivedOneofMultiBattery.bIP = new ActivedOneofMultiBattery[]{ActivedOneofMultiBattery.TRUE};
        }

        private ActivedOneofMultiBattery(String s, int v) {
        }

        public static ActivedOneofMultiBattery valueOf(String s) {
        }

        public static ActivedOneofMultiBattery[] values() {
        }
    }

    private static DJIMultiBatteryActiveManager bIJ;
    private static boolean bIK;
    private boolean[] bIL;
    private boolean bIM;
    private int bIN;
    private String bIO;
    IActiveInject inject;

    static {
    }

    public boolean HK() {
    }

    public String HL() {
        return this.bIO;
    }

    public int HM() {
    }

    public void HN() {
    }

    public void Wwwwwwwwwwwwwww(int v, boolean z) {
    }

    public void ao(String s) {
        this.bIO = s;
    }

    public boolean eD(int v) {
    }

    public static DJIMultiBatteryActiveManager getInstance() {
    }

    public void init() {
        this.inject = ActiveInjectManager.getInstance.getActiveInject();
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        if(this.inject.isProductM600Series(productType0)) {
            this.bIL = new boolean[]{false, false, false, false, false, false};
        }
        else if(productType0 == ProductType.Orange2 || (this.inject.isM200Product(productType0))) {
            this.bIL = new boolean[]{false, false};
        }
        DJIMultiBatteryActiveManager.bIK = true;
    }

    public void k(boolean z) {
        this.bIM = z;
    }
}

