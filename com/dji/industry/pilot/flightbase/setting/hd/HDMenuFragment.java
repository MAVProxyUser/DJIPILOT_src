package com.dji.industry.pilot.flightbase.setting.hd;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell2;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.domain.model.SecondaryVideoOutputPort;
import com.dji.industry.pilot.domain.model.SystemHDMIMode;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.hd.items.SystemHDMIDecoderSettingSpinner;
import com.dji.industry.pilot.flightbase.setting.hd.mnet.HD4GSignalFragment;
import dji.internal.mobilenetwork.MobileNetworkLinkType;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;

public class HDMenuFragment extends MenuFragment implements OnItemSelectedListener, OnCheckedChangedListener, OnNetworkLinkTypeListener, View {
    Presenter dXV;
    private boolean dYr;
    private boolean dYs;
    private boolean dYt;
    private boolean dYu;
    private boolean dYv;
    private static final int dYw;
    LinearLayout mHDMIConfigLy;
    SpinnerCell mHDMIModeCell;
    TextCell2 mHDMIOSDCell;
    SpinnerCell mHDMIPIPCell;
    SystemHDMIDecoderSettingSpinner mHDMISystemDecoderSettingSpinner;
    SpinnerCell mHDMISystemModeSettingSpinner;
    TextCell mHDMISystemOsdSettingCell;
    LinearLayout mHDMISystemSettingLy;
    SwitcherCell mHDMISystemSettingSwitcher;
    SpinnerCell mHDMIVideoCell;
    SpinnerCell mHDModeSpinner;
    FpvMnetSpinnerCell mLteChanelSpinnerCell;
    TextCell mLteSettingCell;
    android.view.View mSDRSettingView;
    android.view.View mSdrCamsTagView;
    SwitcherCell mSecondaryOutputSwitcher;
    android.view.View mVideoCameras;
    SpinnerCell mVideoOutputPortCell;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.FpvMnetSpinnerCell$OnNetworkLinkTypeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            v = v1;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SystemHDMIMode systemHDMIMode0) {
        if(systemHDMIMode0 == SystemHDMIMode.SAME) {
            this.mHDMISystemDecoderSettingSpinner.setVisibility(8);
            this.mHDMISystemOsdSettingCell.setVisibility(8);
            return;
        }
        if(systemHDMIMode0 == SystemHDMIMode.CAMERA) {
            this.mHDMISystemDecoderSettingSpinner.aGB();
            this.mHDMISystemOsdSettingCell.setVisibility(8);
            return;
        }
        if(systemHDMIMode0 == SystemHDMIMode.FPV) {
            this.mHDMISystemDecoderSettingSpinner.aGB();
            this.mHDMISystemOsdSettingCell.setVisibility(8);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            v = v1;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuFragment hDMenuFragment0, boolean z) {
        hDMenuFragment0.eM(z);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SpinnerCell spinnerCell0, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            v = v1;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v);
        this.dYs = v == 0;
        if(boolean0.booleanValue()) {
            this.eL(this.dYs);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuFragment hDMenuFragment0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOutputPort[] arr_secondaryVideoOutputPort, SecondaryVideoOutputPort secondaryVideoOutputPort0) {
        boolean z = true;
        if(arr_secondaryVideoOutputPort != null && arr_secondaryVideoOutputPort.length >= 1) {
            this.mVideoOutputPortCell.setVisibility(0);
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_secondaryVideoOutputPort.length; ++v) {
                arrayList0.add(arr_secondaryVideoOutputPort[v].toString());
            }
            this.mVideoOutputPortCell.setEntries(arrayList0);
            if(secondaryVideoOutputPort0 != null) {
                this.mVideoOutputPortCell.de(secondaryVideoOutputPort0.toString());
                if(secondaryVideoOutputPort0 != SecondaryVideoOutputPort.HDMI) {
                    z = false;
                }
                if(z != this.dYs) {
                    this.dYs = z;
                    this.eL(this.dYs);
                }
            }
            this.mVideoOutputPortCell.setOnItemSelectedListener(this);
            this.mSecondaryOutputSwitcher.dm(this.getString(0x7F1119FA));  // string:setting_menu_title_hd_ouput "Video Output"
            this.mHDMIPIPCell.setSummaryText(this.getString(0x7F1119FB));  // string:setting_menu_title_hd_ouput_pip "PIP"
            return;
        }
        this.mVideoOutputPortCell.setVisibility(8);
        this.dYs = true;
        this.mSecondaryOutputSwitcher.dm(this.getString(0x7F1119ED));  // string:setting_menu_title_hd_hdmi "HDMI"
        this.mHDMIPIPCell.setSummaryText(this.getString(0x7F1119F0));  // string:setting_menu_title_hd_hdmi_pip "HDMI Output PIP"
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void aFX() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void aFY() {
    }

    private boolean aFZ() {
    }

    private void ajs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "Image Transmission Settings";
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eB(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eC(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eD(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eE(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eF(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eG(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eH(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void eI(boolean z) {
    }

    private void eJ(boolean z) {
    }

    private void eK(boolean z) {

        class com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.2 implements Consumer {
            final HDMenuFragment dYx;

            com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.2(HDMenuFragment hDMenuFragment0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.3 implements Consumer {
            final HDMenuFragment dYx;

            com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.3() {
                HDMenuFragment.this = hDMenuFragment0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void eL(boolean z) {

        class com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.4 implements Consumer {
            final HDMenuFragment dYx;
            final boolean dYy;

            com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.4(HDMenuFragment hDMenuFragment0, boolean z) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void eM(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void hB(String s) {
    }

    public static void lambda$-W2h2d6o3QykJFyaoVAsFmc0oCc(HDMenuFragment hDMenuFragment0, SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) {
        hDMenuFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v, v1, boolean0);
    }

    public static void lambda$F9ao_KJnM2vu_uD-wIEKf-XASpw(HDMenuFragment hDMenuFragment0, SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$GOH8vUFqdpElNaFEwbp8su9eRMw(HDMenuFragment hDMenuFragment0, SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) {
    }

    public static void lambda$brxR2RbMC_3Q8jG_uPChGL4X8S4(HDMenuFragment hDMenuFragment0, int v, int v1, SpinnerCell spinnerCell0, Boolean boolean0) {
    }

    public static void lambda$sBlmg2JsO6t7neCU2wqmCF3pZFA(HDMenuFragment hDMenuFragment0, SpinnerCell spinnerCell0, int v, int v1, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void oD(int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mHDModeSpinner, v);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.hd.HDMenuContract$View
    public void oE(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.1 implements Consumer {
            final boolean dRl;
            final HDMenuFragment dYx;

            com.dji.industry.pilot.flightbase.setting.hd.HDMenuFragment.1(HDMenuFragment hDMenuFragment0, boolean z) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    public void onClick() {
    }

    public void onClick(android.view.View view0) {
    }

    public void onClickHDMIOsdSetting() {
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

    public void onHandleLteSetting(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @OnClick({0x7F0A0CF7})  // id:setting_menu_hd_4g
    public void onSelectLteFragment() {
        HD4GSignalFragment hD4GSignalFragment0 = new HD4GSignalFragment();
        HDMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager(), hD4GSignalFragment0);
    }

    public void onSelectVideoCams() {
    }
}

