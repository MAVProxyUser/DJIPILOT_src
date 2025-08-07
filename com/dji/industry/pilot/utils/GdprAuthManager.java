package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.gdpr.PrivacyDataEvent;
import com.hwangjr.rxbus.RxBus;

public class GdprAuthManager {
    static class LazyHolder {
        private static GdprAuthManager gDz;

        static {
        }

        static GdprAuthManager bNo() {
        }
    }

    private boolean cSh;
    private boolean gDx;
    private boolean gDy;

    private GdprAuthManager() {
    }

    GdprAuthManager(com.dji.industry.pilot.utils.GdprAuthManager.1 gdprAuthManager$10) {
    }

    private void bNn() {
        this.gDx = PrivacyAuthManager.getInstance().aQJ();
        this.gDy = PrivacyAuthManager.getInstance().aQH();
    }

    public static GdprAuthManager getInstance() {
    }

    public void init() {
        if(!this.cSh) {
            RxBus.aWN().register(this);
            this.cSh = true;
        }
        LauncherManager.bOb();
    }

    public void onAccountSignIn(SimpleEvent simpleEvent0) {
    }

    public void onAccountSignOut(SimpleEvent simpleEvent0) {
    }

    public void onGeneralDataChange(PrivacyDataEvent privacyDataEvent0) {
    }

    public void unInit() {
    }

    class com.dji.industry.pilot.utils.GdprAuthManager.1 {
        static final int[] ezE;

        static {
        }
    }

}

