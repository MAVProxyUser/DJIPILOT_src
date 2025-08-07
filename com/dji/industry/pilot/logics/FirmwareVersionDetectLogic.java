package com.dji.industry.pilot.logics;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.midware.data.manager.Dpad.DpadProductManager;

public class FirmwareVersionDetectLogic implements KeyView, IBusinessLogic {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FirmwareVersionNoMatchEvent extends Enum {
        public static final enum FirmwareVersionNoMatchEvent NEED_UPGRADE_RC245_TO_ENCRYPTION_VERSION;
        private static final FirmwareVersionNoMatchEvent[] eNN;

        static {
        }

        private FirmwareVersionNoMatchEvent(String s, int v) {
            super(s, v);
        }

        public static FirmwareVersionNoMatchEvent valueOf(String s) {
            return (FirmwareVersionNoMatchEvent)Enum.valueOf(FirmwareVersionNoMatchEvent.class, s);
        }

        public static FirmwareVersionNoMatchEvent[] values() {
        }
    }

    private Model dqS;
    private KeyPresenter drg;
    private DJIKey dtW;
    private DJIKey duy;
    private static final String eNE;
    private static final String eNF;
    private DJIKey eNG;
    private DJIKey eNH;
    private DJIKey eNI;
    private String eNJ;
    private String eNK;
    private boolean eNL;
    private boolean eNM;

    private void check() {
        if((this.dqS == Model.MAVIC_2_ENTERPRISE || this.dqS == Model.MAVIC_2_ENTERPRISE_DUAL) && this.eNJ != null && this.eNK != null && (this.eNL) && (this.eNM) && !DpadProductManager.getInstance().aDt() && "01.00.0500".compareTo(this.eNJ) < 0 && "01.00.0500".compareTo(this.eNK) > 0) {
            RxBus.aWN().post(FirmwareVersionNoMatchEvent.NEED_UPGRADE_RC245_TO_ENCRYPTION_VERSION);
        }
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void destroy() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
    }

    @Override  // com.dji.industry.pilot.logics.IBusinessLogic
    public void start() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.duy)) {
            this.dqS = (Model)object0;
        }
        else if(dJIKey0.equals(this.eNG)) {
            this.eNJ = (String)object0;
        }
        else if(dJIKey0.equals(this.eNH)) {
            this.eNK = (String)object0;
        }
        else if(dJIKey0.equals(this.eNI)) {
            this.eNM = ((Boolean)object0).booleanValue();
            if(!this.eNM) {
                this.eNK = null;
            }
        }
        else if(dJIKey0.equals(this.dtW)) {
            this.eNL = ((Boolean)object0).booleanValue();
            if(!this.eNL) {
                this.eNJ = null;
            }
        }
        this.check();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

