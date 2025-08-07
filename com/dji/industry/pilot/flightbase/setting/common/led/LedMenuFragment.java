package com.dji.industry.pilot.flightbase.setting.common.led;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.GravityEnum;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.keysdk.AccessoryAggregationKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;

public class LedMenuFragment extends MenuFragment implements OnCheckedChangedListener, OnTabChangeListener, KeyView, View {
    private long dQx;
    private DJIKey dRA;
    private DJIKey dRB;
    private DJIKey dRC;
    private FillLightMode dRD;
    private FillLightMode dRE;
    Presenter dRw;
    private DJIKey dRx;
    private DJIKey dRy;
    private DJIKey dRz;
    protected KeyPresenter drg;
    SwitcherCell m430BeaconLedCell;
    TabSelectCell m430BottomAuxiliaryTabSelectCell;
    SwitcherCell m430LEDsHideModeCell;
    LinearLayout m430LedSettingLayout;
    TabSelectCell m430TopAuxiliaryTabSelectCell;
    SwitcherCell mLEDArmCell;
    SwitcherCell mLEDBeaconCell;
    SwitcherCell mLEDStatusCell;

    private static void O0(Boolean boolean0) throws Exception {
    }

    private static void O00(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            ToastBox.iT(0x7F1100F7);  // string:app_operator_fail "Failed to operate, please try again."
        }
    }

    private static void O000(Boolean boolean0) throws Exception {
    }

    private void OO000(Boolean boolean0) throws Exception {
        if(System.currentTimeMillis() - this.dQx < 800L) {
            return;
        }
        if(this.m430LEDsHideModeCell != null && this.m430LEDsHideModeCell.isChecked() != boolean0.booleanValue()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.m430LEDsHideModeCell, boolean0.booleanValue());
        }
        this.m430LedSettingLayout.setVisibility((boolean0.booleanValue() ? 8 : 0));
    }

    private void OO0000(Boolean boolean0) throws Exception {
    }

    private void OO00000(Boolean boolean0) throws Exception {
    }

    private void OO000000(Boolean boolean0) throws Exception {
    }

    private static void OO0000000(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            ToastBox.iT(0x7F1100F7);  // string:app_operator_fail "Failed to operate, please try again."
        }
    }

    private static void OO00000000(Boolean boolean0) throws Exception {
    }

    private static void OO000000000(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            ToastBox.iT(0x7F1100F7);  // string:app_operator_fail "Failed to operate, please try again."
            return;
        }
        this.m430LedSettingLayout.setVisibility((z ? 8 : 0));
        this.m430BeaconLedCell.setChecked(false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dRw.kP(v).subscribe(-..Lambda.LedMenuFragment.w0I9-YFzYRZxYsUHM90VR1MA64E.INSTANCE));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    private void aBZ() {
        this.mLEDBeaconCell.setVisibility(8);
        this.mLEDArmCell.setVisibility(8);
        this.mLEDStatusCell.setVisibility(8);
        this.m430LEDsHideModeCell.setVisibility(0);
        this.m430LEDsHideModeCell.setOnCheckedChangedListener(this);
        this.m430BeaconLedCell.setOnCheckedChangedListener(this);
        this.m430TopAuxiliaryTabSelectCell.setOnTabChangeListener(this);
        this.m430BottomAuxiliaryTabSelectCell.setOnTabChangeListener(this);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dRw.aBW().subscribe(new -..Lambda.LedMenuFragment.EAOv8ic9l-_Fxq-HWcrc1eiWzWU(this)));
    }

    private void aCa() {
    }

    private void aCb() {
        this.m430LEDsHideModeCell.setVisibility(8);
        this.m430LedSettingLayout.setVisibility(8);
        this.mLEDArmCell.setVisibility(0);
        this.mLEDArmCell.setOnCheckedChangedListener(this);
        this.mLEDBeaconCell.setVisibility(8);
        this.mLEDStatusCell.setVisibility(0);
        this.mLEDStatusCell.setOnCheckedChangedListener(this);
        this.aCf();
        this.aCh();
    }

    private void aCc() {
        this.m430LEDsHideModeCell.setVisibility(8);
        this.m430LedSettingLayout.setVisibility(8);
        this.mLEDArmCell.setVisibility(0);
        this.mLEDArmCell.setOnCheckedChangedListener(this);
        this.mLEDBeaconCell.setVisibility(0);
        this.mLEDBeaconCell.setOnCheckedChangedListener(this);
        this.mLEDStatusCell.setVisibility(0);
        this.mLEDStatusCell.setOnCheckedChangedListener(this);
        this.aCf();
        this.aCg();
        this.aCh();
    }

    private void aCd() {
    }

    private void aCe() {
    }

    private void aCf() {
    }

    private void aCg() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dRw.aeW().subscribe(new -..Lambda.LedMenuFragment.NffHm2IfN2EIo5CVEyp7wlLsq-4(this)));
    }

    private void aCh() {
    }

    private void ajs() {
        this.dRx = AccessoryAggregationKey.createBeaconKey("Connection");
        this.dRy = FlightControllerKey.create("HasInternalBeaconLeds");
        if(this.drg.getValue(this.dRy) == Boolean.TRUE) {
            this.dRA = FlightControllerKey.create("LEDsEnabledSettings");
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRA);
        }
        else {
            this.dRz = AccessoryAggregationKey.createBeaconKey("BeaconEnabled");
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRz);
        }
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRx);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRy);
        this.dRB = FlightControllerKey.createFlightAssistantKey("BottomAuxiliaryLightMode");
        this.dRC = FlightControllerKey.createFlightAssistantKey("TopAuxiliaryLightMode");
        if(KeyManager.getInstance() != null) {
            if(KeyManager.getInstance().isKeySupported(this.dRB)) {
                this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRB);
            }
            if(KeyManager.getInstance().isKeySupported(this.dRC)) {
                this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dRC);
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void dl(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$-LC9pnczHZFVt12CPaMbL1Bfgzs(LedMenuFragment ledMenuFragment0, boolean z, Boolean boolean0) {
        ledMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwww(z, boolean0);
    }

    public static void lambda$EAOv8ic9l-_Fxq-HWcrc1eiWzWU(LedMenuFragment ledMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$IEvjz4X-aHWpTrXNnyu5qvICMpU(Boolean boolean0) {
        LedMenuFragment.O000(boolean0);
    }

    public static void lambda$NffHm2IfN2EIo5CVEyp7wlLsq-4(LedMenuFragment ledMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$NzWs6S7SAucRGWIIactwXX1oRrk(Boolean boolean0) {
    }

    public static void lambda$XsccwCHSjRdUQlHyCRUhXk-k0hw(Boolean boolean0) {
    }

    public static void lambda$a_mgWvS-htdYXpOVzYcdGEUmxOU(LedMenuFragment ledMenuFragment0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$b9J-pFhvfYPp8Z4TJy5HQvmN7mc(LedMenuFragment ledMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$bfACBj9vVdc8aUloUJ8HqtdvMGY(LedMenuFragment ledMenuFragment0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$dqVQ0aeMaXbI4luBowixS-hc20A(LedMenuFragment ledMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$fI2Bfmba_-EPcCXKThNnPENnhHE(LedMenuFragment ledMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$pkth_5Q3hobRQ87wZ5194zWwaAA(Boolean boolean0) {
    }

    public static void lambda$tehKp2pRS9x3wbOPmjNwtHUtRx0(LedMenuFragment ledMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$w0I9-YFzYRZxYsUHM90VR1MA64E(Boolean boolean0) {
    }

    public static void lambda$xUnDqsVAlQylOQPBWvuFv7qdegg(Boolean boolean0) {
        LedMenuFragment.OO000000000(boolean0);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        int v = switcherCell0.getId();
        if(v != 0x7F0A0CAF) {  // id:setting_menu_common_beacon_led
            switch(v) {
                case 0x7F0A0CB3: {  // id:setting_menu_common_led_arm
                    this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dRw.ed(z).subscribe(-..Lambda.LedMenuFragment.XsccwCHSjRdUQlHyCRUhXk-k0hw.INSTANCE));
                    return;
                }
                case 0x7F0A0CB4: {  // id:setting_menu_common_led_beacon
                    break;
                }
                case 0x7F0A0CB5: {  // id:setting_menu_common_led_status
                    this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dRw.ee(z).subscribe(-..Lambda.LedMenuFragment.xUnDqsVAlQylOQPBWvuFv7qdegg.INSTANCE));
                    return;
                }
                case 0x7F0A0CB6: {  // id:setting_menu_common_leds_hide_mode
                    if(z) {
                        new Builder(this.getContext()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GravityEnum.START).gj(0x7F111905).gA(0x7F110294).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LedMenuFragment.fI2Bfmba_-EPcCXKThNnPENnhHE(this)).ad(false).gs(0x7F1100E4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LedMenuFragment.b9J-pFhvfYPp8Z4TJy5HQvmN7mc(this)).QZ();  // string:setting_menu_open_leds_hide_tips "Enabling Discreet mode will turn off all 
                                                                                                                                                                                                                                                                                                                                                                                 // lights. Downward vision system will be unavailable when landing in low ambient light. 
                                                                                                                                                                                                                                                                                                                                                                                 // Fly with caution.\nEnable Discreet mode?"
                        return;
                    }
                    this.dl(false);
                    return;
                }
                default: {
                    return;
                }
            }
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dRw.ec(z).subscribe(-..Lambda.LedMenuFragment.pkth_5Q3hobRQ87wZ5194zWwaAA.INSTANCE));
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.common.led.LedMenuFragment.1 {
        static final int[] cZP;

        static {
        }
    }

}

