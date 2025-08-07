package com.dji.industry.pilot.upgrade2.controller;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeStateModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

public class BaseUpgradeCheckStateController implements UpgradeCheckStateController {
    class BaseDynamicComponentListener implements UpgradeManagerDynamicComponentListener {
        protected UpgradeFirmwareListener dTa;
        final BaseUpgradeCheckStateController gzf;
        protected List gzh;
        protected List gzi;
        protected OnComponentListChangedListener gzj;

        public BaseDynamicComponentListener(BaseUpgradeCheckStateController baseUpgradeCheckStateController0, UpgradeFirmwareListener upgradeFirmwareListener0, List list0, OnComponentListChangedListener baseUpgradeCheckStateController$OnComponentListChangedListener0) {
        }

        public void dispose() {
        }

        @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
        public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
        }
    }

    class BatteryBoxDynamicComponentListener extends BaseDynamicComponentListener {
        private DJIKey dez;
        final BaseUpgradeCheckStateController gzf;
        private UpgradeComponent gzk;
        private CompositeDisposable mCompositeDisposable;

        public BatteryBoxDynamicComponentListener(BaseUpgradeCheckStateController baseUpgradeCheckStateController0, UpgradeFirmwareListener upgradeFirmwareListener0, List list0, OnComponentListChangedListener baseUpgradeCheckStateController$OnComponentListChangedListener0) {
        }

        private void Kkkkkkkkkkkkkkkkk(DJIError dJIError0) {
        }

        private void Wwwwwwww(int v, String s) throws Exception {
            UpgradeLog.LOGD(BaseUpgradeCheckStateController.access$000(), "battery version=" + s + " index=" + v);
            this.bKm();
        }

        private void bKm() {
        }

        private static Boolean cA(Object object0) throws Exception {
        }

        private void cO(Boolean boolean0) throws Exception {
            UpgradeLog.LOGD(BaseUpgradeCheckStateController.access$000(), "电池箱连接: " + boolean0 + " 电池箱组件: " + this.gzk);
        }

        @Override  // com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController$BaseDynamicComponentListener
        public void dispose() {
            this.mCompositeDisposable.dispose();
            super.dispose();
        }

        public static void lambda$4IUjkN7xZcxLntYOj-o1__ZTy6U(BatteryBoxDynamicComponentListener baseUpgradeCheckStateController$BatteryBoxDynamicComponentListener0, String s) {
        }

        public static void lambda$AjTDp4-qAOALKUrhOPWpW4oHt6M(BatteryBoxDynamicComponentListener baseUpgradeCheckStateController$BatteryBoxDynamicComponentListener0, Boolean boolean0) {
        }

        public static void lambda$DPpK6QLGOtnWabEGo9zvaZdK1Sk(BatteryBoxDynamicComponentListener baseUpgradeCheckStateController$BatteryBoxDynamicComponentListener0) {
            baseUpgradeCheckStateController$BatteryBoxDynamicComponentListener0.bKm();
        }

        public static Boolean lambda$JZqit2evOHIeWPX_wY3H5rPWQxk(Object object0) {
        }

        public static void lambda$Vt23ZELO2uJbwARbqd4vVqRjtco(BatteryBoxDynamicComponentListener baseUpgradeCheckStateController$BatteryBoxDynamicComponentListener0, int v, String s) {
        }

        public static void lambda$xezJGhdCPYoFZ50OPRpfLF44ciU(BatteryBoxDynamicComponentListener baseUpgradeCheckStateController$BatteryBoxDynamicComponentListener0, DJIError dJIError0) {
        }

        private void lg(String s) throws Exception {
        }

        @Override  // com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController$BaseDynamicComponentListener
        public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
            super.onUpgradeComponent(upgradeComponent0, upgradeDynamicComponentChangeState0);
            if(upgradeComponent0.eet() == ComponentType.BATTERY_BOX) {
                this.gzk = upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD ? upgradeComponent0 : null;
                this.bKm();
            }
        }
    }

    interface OnComponentListChangedListener {
        void cT(List arg1);
    }

    private static final String TAG;
    private KeyManagerDataRepository dew;
    private BatteryBoxVersionHelper gxQ;
    private FirmwareChecker gyF;
    private static boolean gzc;
    private FirmwareUpgradeRepository gzd;

    static {
    }

    @Inject
    public BaseUpgradeCheckStateController(KeyManagerDataRepository keyManagerDataRepository0, FirmwareUpgradeRepository firmwareUpgradeRepository0, BatteryBoxVersionHelper batteryBoxVersionHelper0) {
        this.dew = keyManagerDataRepository0;
        this.gzd = firmwareUpgradeRepository0;
        this.gyF = new FirmwareChecker();
        this.gxQ = batteryBoxVersionHelper0;
    }

    static FirmwareUpgradeRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeCheckStateController baseUpgradeCheckStateController0) {
    }

    static BatteryBoxVersionHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeCheckStateController baseUpgradeCheckStateController0) {
    }

    static KeyManagerDataRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeCheckStateController baseUpgradeCheckStateController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseDynamicComponentListener baseUpgradeCheckStateController$BaseDynamicComponentListener0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType[] arr_componentType, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController.1 extends UpgradeFirmwareListenerAdapter {
            final ObservableEmitter cBN;
            final List gze;
            final BaseUpgradeCheckStateController gzf;

            com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController.1(BaseUpgradeCheckStateController baseUpgradeCheckStateController0, List list0, ObservableEmitter observableEmitter0) {
            }

            @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
                FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo1 = this.gzf.gyF.cW(this.gze);
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: this.gze) {
                    UpgradeComponent upgradeComponent1 = (UpgradeComponent)object0;
                    DJILog.d("BaseUpgradeCheckStateController", "component " + upgradeComponent1.eet() + " state=" + upgradeComponent1.aia().eez(), new Object[0]);
                    if(upgradeComponent1.aia().eez() != UpgradeFirmwareState.NEED_UPDATE && upgradeComponent1.aia().eez() != UpgradeFirmwareState.NEED_FORCE_UPDATE) {
                        continue;
                    }
                    DJILog.d("BaseUpgradeCheckStateController", "component " + upgradeComponent1.eet() + " need update.", new Object[0]);
                    arrayList0.add(upgradeComponent1);
                }
                FirmwareUpgradeStateModel firmwareUpgradeStateModel0 = new FirmwareUpgradeStateModel(firmwareUpgradeStateCheckInfo1, arrayList0);
                this.cBN.onNext(firmwareUpgradeStateModel0);
            }
        }


        class com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController.2 implements OnComponentListChangedListener {
            final List gze;
            final BaseUpgradeCheckStateController gzf;
            final UpgradeFirmwareListener gzg;

            com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController.2(BaseUpgradeCheckStateController baseUpgradeCheckStateController0, List list0, UpgradeFirmwareListener upgradeFirmwareListener0) {
            }

            @Override  // com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController$OnComponentListChangedListener
            public void cT(List list0) {
                this.gze.clear();
                this.gze.addAll(list0);
                this.gzg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, null);
            }
        }

    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType[] arr_componentType) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    static String access$000() {
        return BaseUpgradeCheckStateController.TAG;
    }

    static boolean access$400() {
    }

    private static FirmwareUpgradeStateModel cH(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController
    public void cleanup() {
    }

    static boolean kU(boolean z) {
    }

    public static void lambda$ITsrrc9DUWDMfoUylK3-q3qRkRc(BaseUpgradeCheckStateController baseUpgradeCheckStateController0, BaseDynamicComponentListener baseUpgradeCheckStateController$BaseDynamicComponentListener0) {
    }

    public static void lambda$cAJ21ePtQ8wSe3H6KGDYYkxS7Ik(BaseUpgradeCheckStateController baseUpgradeCheckStateController0, ComponentType[] arr_componentType, ObservableEmitter observableEmitter0) {
        baseUpgradeCheckStateController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_componentType, observableEmitter0);
    }

    public static FirmwareUpgradeStateModel lambda$lW5705lEKGPbOblX_Pg07yaNaf8(Object object0) {
    }
}

