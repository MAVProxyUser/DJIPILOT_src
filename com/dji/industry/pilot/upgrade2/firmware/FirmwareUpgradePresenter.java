package com.dji.industry.pilot.upgrade2.firmware;

import android.text.TextUtils;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.model.upgrade.UpgradeComponentConfig;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareDownloadProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeStateModel;
import com.dji.industry.pilot.upgrade2.firmware.models.ComponentVersion.Type;
import com.dji.industry.pilot.upgrade2.firmware.models.ComponentVersion;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper;
import com.dji.industry.reporter.Reporter;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.component.DJIComponentManager;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FirmwareUpgradePresenter implements Presenter, UpgradeManagerDynamicComponentListener {
    private static final String TAG;
    protected boolean dSX;
    protected boolean dSY;
    private UpgradeFirmwareListener dTa;
    protected UpgradeSelfRepository dey;
    protected FirmwareUpgradeRepository dfZ;
    protected View gBk;
    private static final int gBn;
    private static final int gBo;
    protected ComponentVersionHelper gBp;
    UpgradeCheckStateController gBq;
    private boolean gBr;
    private List gBs;
    private Map gBt;
    private FirmwareUpgradeProgress gBu;
    private FirmwareDownloadProgress gBv;
    UpgradeController gxP;
    private FirmwareUpgradeStateModel gyG;
    private UpgradeComponentConfig gyI;
    private long gye;
    private boolean gyf;
    private boolean gyg;
    private long gzA;
    protected CompositeDisposable mCompositeDisposable;

    static {
    }

    public FirmwareUpgradePresenter(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0, UpgradeSelfRepository upgradeSelfRepository0) {
    }

    private void IIl(Long long0) throws Exception {
    }

    private void IIll(Long long0) throws Exception {
    }

    protected void N(Throwable throwable0) {
    }

    private static void O(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public void Ow() {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
    }

    private UpElement Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgressModel firmwareDownloadProgressModel0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareDownloadProgressModel0.ahZ(), firmwareDownloadProgressModel0.aic());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgressModel firmwareUpgradeProgressModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateModel firmwareUpgradeStateModel0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
        return firmwareUpgradePresenter0.gBr;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentVersion componentVersion0, ComponentVersion componentVersion1) {
    }

    private UpElement Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, String s, boolean z) {
        UpElement upElement0 = new UpElement(upgradeComponent0, s, z);
        if(upgradeComponent0.eet() != ComponentType.CAMERA) {
            upElement0.setName(AndUtil.iY(UpgradeResHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet())));
            return upElement0;
        }
        upElement0.setName(this.gBp.wC(upgradeComponent0.eeu()));
        return upElement0;
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, UpgradeComponent upgradeComponent0, String s, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareState upgradeFirmwareState0) {
    }

    static String access$200() {
    }

    private void aie() throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public void bGg() {
    }

    protected void bJw() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public boolean bLT() {
        for(Object object0: this.bLh()) {
            if(((UpgradeComponent)object0).eet() != ComponentType.REMOTE_CONTROLLER || DJIComponentManager.getInstance().dmE() != RcComponentType.PM430) {
                continue;
            }
            return true;
        }
        return false;
    }

    private void bLX() {
        HashMap hashMap0 = new HashMap(1);
        List list0 = this.cZ(this.bLh());
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                switch(com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.4.gBx[((UpgradeComponent)object0).eet().ordinal()]) {
                    case 1: {
                        hashMap0.put("upgrade_battery_type", "1");
                        continue;
                    }
                    case 2: {
                        hashMap0.put("upgrade_rc_type", "1");
                        continue;
                    }
                    case 3: {
                        hashMap0.put("upgrade_payload_type", "1");
                        continue;
                    }
                    case 4: {
                        goto label_14;
                    }
                }
                continue;
            label_14:
                hashMap0.put("upgrade_drone_type", "1");
            }
        }
        Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_upgrade", hashMap0);
    }

    private boolean bLY() {
    }

    private boolean bLZ() {
    }

    protected List bLh() {
    }

    protected void bLk() {

        class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.2 implements Comparator {
            final FirmwareUpgradePresenter gBw;

            com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.2(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, UpElement upElement1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    private void bLw() {
    }

    protected List bMa() {
    }

    private boolean bMb() {
    }

    private boolean bMc() {
    }

    private void bMd() {
    }

    private void bMe() {
    }

    private void bMf() {
    }

    private void bMg() throws Exception {
    }

    private void cS(Boolean boolean0) throws Exception {
    }

    private void cT(Boolean boolean0) throws Exception {
        DJILog.d("FirmwareUpgradePresenter", "onBattery changed", new Object[0]);
        this.bMd();
    }

    private void cU(Boolean boolean0) throws Exception {
    }

    private SingleSource cV(Boolean boolean0) throws Exception {
    }

    private List cZ(List list0) {
    }

    private boolean da(List list0) {
    }

    private boolean db(List list0) {
    }

    private List dc(List list0) {

        class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.1 implements Comparator {
            final FirmwareUpgradePresenter gBw;

            com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.1(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, UpgradeComponent upgradeComponent1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((UpgradeComponent)object0), ((UpgradeComponent)object1));
            }
        }

    }

    private void dd(List list0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public boolean isUpgrading() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradeContract$Presenter
    public void kS(boolean z) {
        this.gyf = z;
        this.gxP.kV(z);
        if(this.gyf) {
            this.bGg();
        }
    }

    private void kZ(boolean z) {
        Type componentVersion$Type1;
        Type componentVersion$Type2;
        String s2;
        int v;
        if((this.dSY) && !z) {
            UpgradeLog.LOGD(FirmwareUpgradePresenter.TAG, "正在升级，跳过 updateComponentVersion");
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        Iterator iterator0 = this.bMa().iterator();
        while(true) {
            v = 0;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            UpgradeComponent upgradeComponent0 = (UpgradeComponent)object0;
            String s = AndUtil.iY(UpgradeResHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet()));
            int v1 = UpgradeResHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet());
            String s1 = upgradeComponent0.eeo();
            Type componentVersion$Type0 = Type.UNKNOWN;
            switch(com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.4.gBx[upgradeComponent0.eet().ordinal()]) {
                case 2: {
                    componentVersion$Type1 = Type.REMOTE_CONTROLLER;
                    componentVersion$Type2 = componentVersion$Type1;
                    s2 = s;
                    break;
                }
                case 3: {
                    if(!TextUtils.isEmpty(this.gBp.wC(upgradeComponent0.eeu()))) {
                        s = this.gBp.wC(upgradeComponent0.eeu());
                    }
                    s2 = s;
                    componentVersion$Type2 = componentVersion$Type0;
                    break;
                }
                case 4: {
                    componentVersion$Type1 = Type.AIRCRAFT;
                    componentVersion$Type2 = componentVersion$Type1;
                    s2 = s;
                    break;
                }
                case 5: {
                    componentVersion$Type1 = Type.ADAPTERS;
                    componentVersion$Type2 = componentVersion$Type1;
                    s2 = s;
                    break;
                }
                case 6: {
                    componentVersion$Type1 = Type.GIMBAL;
                    componentVersion$Type2 = componentVersion$Type1;
                    s2 = s;
                    break;
                }
                default: {
                    componentVersion$Type1 = Type.UNKNOWN;
                    componentVersion$Type2 = componentVersion$Type1;
                    s2 = s;
                    break;
                }
            }
            UpgradeLog.LOGD(FirmwareUpgradePresenter.TAG, "currentVersion=" + s1 + " type=" + upgradeComponent0.eet());
            String s3 = upgradeComponent0.aia().eez() == UpgradeFirmwareState.NEED_UPDATE || upgradeComponent0.aia().eez() == UpgradeFirmwareState.NEED_FORCE_UPDATE ? upgradeComponent0.eem() : null;
            ComponentVersion componentVersion0 = new ComponentVersion(componentVersion$Type2, v1, s2, s1, s3, true);
            if(s3 == null) {
                v = 1;
            }
            componentVersion0.lb(((boolean)v));
            arrayList0.add(componentVersion0);
        }
        for(int v2 = 0; v2 < 6; ++v2) {
            String s4 = this.gBp.wz(v2);
            if(s4 != null) {
                arrayList0.add(new ComponentVersion(Type.BATTERY, 0x7F0809BE, AndUtil.iY(0x7F111AB5) + "" + (v2 + 1), s4, null, true));  // drawable:upgrade_ic_battery2
            }
        }
        while(v < 2) {
            if(!CommonUtil.isGD610Camera(v)) {
                String s5 = this.gBp.wA(v);
                if(s5 != null) {
                    String s6 = this.gBp.vi(v);
                    arrayList0.add(new ComponentVersion(Type.CAMERA, 0x7F0809C2, s6, s5, null, false));  // drawable:upgrade_ic_load2
                }
            }
            ++v;
        }
        Collections.sort(arrayList0, -..Lambda.FirmwareUpgradePresenter.4mGl7MECfV8P7vn4h6Vs_rhvzBU.INSTANCE);
        this.gBk.cY(arrayList0);
    }

    private void lK(String s) throws Exception {
    }

    private void lL(String s) throws Exception {
    }

    public static void lambda$4D2GNqjI8JEOhFGVqcPvOczEaiM(FirmwareUpgradePresenter firmwareUpgradePresenter0, FirmwareUpgradeProgressModel firmwareUpgradeProgressModel0) {
    }

    public static int lambda$4mGl7MECfV8P7vn4h6Vs_rhvzBU(ComponentVersion componentVersion0, ComponentVersion componentVersion1) {
        return FirmwareUpgradePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(componentVersion0, componentVersion1);
    }

    public static void lambda$4mlx_3DsO4VWpNOidmH72xIvTrw(FirmwareUpgradePresenter firmwareUpgradePresenter0, String s) {
    }

    public static void lambda$7NDoswktPtVPq83najyyqntF-ps(FirmwareUpgradePresenter firmwareUpgradePresenter0, Long long0) {
    }

    public static void lambda$9NTyFfUQUatetgvBzcsGhiXTRTw(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
    }

    public static void lambda$BW_5ckgaeZENJl9fO1VL7PLZNzY(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
    }

    public static void lambda$N5uXvqRmOAgy-9Tdpf14g-Zuzvc(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
    }

    public static void lambda$NKviM0HIUOx0p5AH-tIl4DmLNDk(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
    }

    public static void lambda$S0bB3IoWcwSKqgQOYq4Ndo7gS6Y(Throwable throwable0) {
    }

    public static void lambda$W1U6BYJ0zErn8ehoYDUQ5zYTpUU(FirmwareUpgradePresenter firmwareUpgradePresenter0, Boolean boolean0) {
    }

    public static SingleSource lambda$fJFY5FC4rPJfcW2fB31EBrW1B_o(FirmwareUpgradePresenter firmwareUpgradePresenter0, Boolean boolean0) {
    }

    public static void lambda$k8Nz6Su3_nW_j4F_EisCu5v3auE(FirmwareUpgradePresenter firmwareUpgradePresenter0, FirmwareUpgradeStateModel firmwareUpgradeStateModel0) {
    }

    public static void lambda$ksuFC1oFtkwh1mDUJ_L_C6L_LrM(FirmwareUpgradePresenter firmwareUpgradePresenter0, Boolean boolean0) {
    }

    public static void lambda$pVOJ2Km5Fr5l-UclLOba04yysaI(FirmwareUpgradePresenter firmwareUpgradePresenter0, Boolean boolean0) {
        firmwareUpgradePresenter0.cT(boolean0);
    }

    public static void lambda$qygLxHtYYqumCaKiAii4OA5H2Ck(FirmwareUpgradePresenter firmwareUpgradePresenter0, String s) {
    }

    public static void lambda$sqDRKEwpFFsPd7mMT4foA2vtT4Q(FirmwareUpgradePresenter firmwareUpgradePresenter0, Long long0) {
    }

    public static void lambda$xtF-c12mYVYhYeaX-nWb3cxstJA(FirmwareUpgradePresenter firmwareUpgradePresenter0, FirmwareDownloadProgressModel firmwareDownloadProgressModel0) {
        firmwareUpgradePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareDownloadProgressModel0);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
    public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.4 {
        static final int[] cQO;
        static final int[] cQP;
        static final int[] gBx;
        static final int[] gyi;
        static final int[] gyj;

        static {
        }
    }


    class com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.3 extends UpgradeFirmwareListenerAdapter {
        final FirmwareUpgradePresenter gBw;

        com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter.3(FirmwareUpgradePresenter firmwareUpgradePresenter0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }
    }

}

