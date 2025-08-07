package com.dji.industry.pilot.flightbase.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabIcon;
import com.dji.industry.pandora.uikit.layout.taplayout.QTabView.TabTitle;
import com.dji.industry.pandora.uikit.layout.taplayout.TabAdapter;
import com.dji.industry.pandora.uikit.layout.taplayout.TabViewPager;
import com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.product.Model;
import dji.keysdk.AccessoryAggregationKey;
import dji.keysdk.DJIKey;
import dji.keysdk.PayloadKey;
import dji.keysdk.ProductKey;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class SettingPanel extends LinearLayout implements KeyView {
    class MenuBean {
        int chN;
        final SettingPanel dMd;
        int dMe;
        String mTitle;

        MenuBean(SettingPanel settingPanel0, int v, int v1, String s) {
        }
    }

    class SettingFragmentPagerAdapter extends FragmentPagerAdapter implements TabAdapter {
        final SettingPanel dMd;
        private List dMf;
        private List dMg;
        private FragmentManager dMh;

        public SettingFragmentPagerAdapter(SettingPanel settingPanel0, FragmentManager fragmentManager0, List list0, List list1) {
        }

        private void Kkkkkkkkkkkkkk(String s, int v) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingFragmentPagerAdapter settingPanel$SettingFragmentPagerAdapter0, String s) {
            return settingPanel$SettingFragmentPagerAdapter0.he(s);
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingFragmentPagerAdapter settingPanel$SettingFragmentPagerAdapter0, int v) {
        }

        @Override  // androidx.fragment.app.FragmentPagerAdapter
        public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.fragment.app.FragmentPagerAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        void aAl() {
            this.Kkkkkkkkkkkkkk("PerceptionMenuFragment", 0x7F08092E);  // drawable:setting_vision_nor_ic
        }

        void aAm() {
        }

        void aAn() {
        }

        void aAo() {
        }

        void aAp() {
            this.Kkkkkkkkkkkkkk("PayloadFragment", 0x7F0804E2);  // drawable:ic_setting_payload_nor
        }

        void aAq() {
        }

        void aAr() {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("GimbalMenuFragment", "SpeakerSettingFragment", 0x7F0804E1, 0x7F0804E2);  // drawable:ic_setting_payload_hover
        }

        void aAs() {
        }

        void aAt() {
        }

        void aAu() {
        }

        @Override  // com.dji.industry.pandora.uikit.layout.taplayout.TabAdapter, androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object0) {
            return -2;
        }

        private int he(String s) {
        }

        @Override  // com.dji.industry.pandora.uikit.layout.taplayout.TabAdapter
        public int ie(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.layout.taplayout.TabAdapter
        public TabIcon if(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.layout.taplayout.TabAdapter
        public TabTitle ig(int v) {
        }

        @Override  // com.dji.industry.pandora.uikit.layout.taplayout.TabAdapter
        public int ih(int v) {
        }

        private String nv(int v) {
        }
    }

    private static final String TAG;
    private List aoH;
    private Model dFC;
    private DJIKey dLA;
    private DJIKey dLB;
    private DJIKey[] dLC;
    private Model dLD;
    private boolean dLE;
    private boolean dLF;
    private boolean dLG;
    private int dLH;
    private String dLI;
    private RemoteControllerMode dLJ;
    private RemoteControllerMode dLK;
    public static final String dLL;
    public static final String dLM;
    public static final String dLN;
    public static final String dLO;
    public static final String dLP;
    public static final String dLQ;
    public static final String dLR;
    public static final String dLS;
    public static final String dLT;
    public static final String dLU;
    public static final String dLV;
    private PayloadDataRepository dLW;
    private TabViewPager dLX;
    private SettingFragmentPagerAdapter dLY;
    private List dLZ;
    private static final int dLu;
    private static final int dLv;
    private static final int dLw;
    private DJIKey dLx;
    private DJIKey dLy;
    private DJIKey dLz;
    private VerticalTabLayout dMa;
    private Disposable dMb;
    private String dMc;
    private FragmentManager dgu;
    private KeyPresenter dtQ;
    private DJIKey dtW;

    public SettingPanel(Context context0) {
    }

    public SettingPanel(Context context0, AttributeSet attributeSet0) {
    }

    public SettingPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ill(Boolean boolean0) throws Exception {
    }

    public boolean Kkkkkkkkkkk() {
    }

    private void Wwwwwww(int v, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    static TabViewPager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanel settingPanel0) {
    }

    static SettingFragmentPagerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanel settingPanel0) {
    }

    private void aAa() {
    }

    private void aAb() {
    }

    private void aAc() {
    }

    private void aAd() {
        this.dLZ.clear();
        this.dLZ.add(new MenuBean(this, 0x7F080878, 0x7F080879, null));  // drawable:setting_rc_hover_ic
        this.dLZ.add(new MenuBean(this, 0x7F08085E, 0x7F08085F, null));  // drawable:setting_hd_hover_ic
        this.dLZ.add(new MenuBean(this, 0x7F080857, 0x7F080858, null));  // drawable:setting_battery_hover_ic
        this.dLZ.add(new MenuBean(this, 0x7F08085C, 0x7F08085D, null));  // drawable:setting_gimbal_hover_ic
        this.dLZ.add(new MenuBean(this, 0x7F080865, 0x7F080866, null));  // drawable:setting_more_hover_ic
        this.aoH.clear();
        this.aoH.add(SettingMenuFragment.hc("RCMenuFragment"));
        this.aoH.add(SettingMenuFragment.hc("HDMenuFragment"));
        this.aoH.add(SettingMenuFragment.hc("BatteryMenuFragment"));
        this.aoH.add(SettingMenuFragment.hc("GimbalMenuFragment"));
        this.aoH.add(SettingMenuFragment.hc("CommonMenuFragment"));
    }

    private void aAe() {
    }

    private void aAf() {
    }

    private void aAg() {
    }

    private boolean aAh() {
    }

    private boolean aAi() {
        if(this.dFC == null) {
            KeyPresenter keyPresenter0 = this.dtQ;
            if(keyPresenter0 != null) {
                this.dFC = (Model)keyPresenter0.getValue(this.dLx);
            }
        }
        if(this.dFC == null) {
            return false;
        }
        switch(com.dji.industry.pilot.flightbase.setting.SettingPanel.2.cZP[this.dFC.ordinal()]) {
            case 1: 
            case 2: {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLJ) ^ 1;
            }
            case 3: {
                return true;
            }
            case 4: {
                return Boolean.TRUE.equals(this.dtQ.getValue(this.dLB));
            }
            default: {
                return false;
            }
        }
    }

    private boolean aAj() {
    }

    private boolean aAk() {
    }

    protected void azX() {
        this.dLW = PayloadDataRepository.getInstance();
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dLx = ProductKey.create("ModelName");
        this.dtW = ProductKey.create("Connection");
        this.dLC = new DJIKey[3];
        DJIKey[] arr_dJIKey = this.dLC;
        arr_dJIKey[0] = PayloadKey.create("Connection", CameraIndex.CAMERA_1.gimbalIndex());
        DJIKey[] arr_dJIKey1 = this.dLC;
        arr_dJIKey1[1] = PayloadKey.create("Connection", CameraIndex.CAMERA_2.gimbalIndex());
        DJIKey[] arr_dJIKey2 = this.dLC;
        arr_dJIKey2[2] = PayloadKey.create("Connection", CameraIndex.CAMERA_3.gimbalIndex());
        this.dLy = PayloadKey.create("payloadName", this.dLW.getPayloadIndex());
        this.dLz = AccessoryAggregationKey.createSpotlightKey("Connection");
        this.dLA = AccessoryAggregationKey.createSpeakerKey("Connection");
        this.dLB = AccessoryAggregationKey.createRTKDongleKey("Connection");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLx);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtW);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLC[0]);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLC[1]);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLC[2]);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLy);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLz);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLA);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLB);
        this.dgu = ((FragmentActivity)this.getContext()).getSupportFragmentManager();
        this.azZ();
        this.dLE = GlobalParamsManager.getInstance().bNC();
        this.dLK = GlobalParamsManager.getInstance().agy();
        this.dLJ = this.dLK;
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLJ)) {
            this.aAd();
            return;
        }
        this.aAb();
    }

    protected void azY() {

        class com.dji.industry.pilot.flightbase.setting.SettingPanel.1 implements OnPageChangeListener {
            final SettingPanel dMd;

            com.dji.industry.pilot.flightbase.setting.SettingPanel.1(SettingPanel settingPanel0) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrollStateChanged(int v) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageScrolled(int v, float f, int v1) {
            }

            @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
            public void onPageSelected(int v) {
            }
        }

    }

    private void azZ() {
    }

    private void destroy() {
    }

    public String getCurrentItemFlag() {
    }

    protected void initialize() {
    }

    public static void lambda$2Uw1Ao2VAhPrx3_JRDR9MinoMLY(SettingPanel settingPanel0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onRcModeChangeEvent(RemoteControllerMode remoteControllerMode0) {
        if(remoteControllerMode0 != null) {
            this.dLK = remoteControllerMode0;
            this.aAg();
        }
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void setCurrentItem(String s) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.SettingPanel.2 {
        static final int[] cZP;

        static {
        }
    }

}

