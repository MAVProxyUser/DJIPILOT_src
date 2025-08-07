package com.dji.industry.pilot.flightbase.setting.perception;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.FeatureState;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.VisionStateWidget;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import java.text.DecimalFormat;

public class PerceptionMenuFragment extends MenuFragment implements OnCheckedChangedListener, KeyView, View {
    private final String TAG;
    private DJIKey dLx;
    private Model dqS;
    private KeyPresenter drg;
    private boolean dtA;
    Unbinder dxm;
    private String dyA;
    private static DecimalFormat dys;
    Presenter ehA;
    private static int ehy;
    private static int ehz;
    TextView mAvoidanceAngle;
    TextView mAvoidanceSpeed;
    ImageView mAvoidanceSpeedImg;
    SwitcherCell mAvoidanceSwitchCell;
    SwitcherCell mBackHomeAvoidSwitchCell;
    SwitcherCell mDownwardsSwitchCell;
    android.view.View mLandProtectDesc;
    SwitcherCell mLandProtectSwitchCell;
    VisionStateWidget mPerceptionStateCell;
    android.view.View mPrecisionLandingDesc;
    SwitcherCell mPrecisionLandingSwitchCell;
    LinearLayout mPrecisionLandingView;
    android.view.View mRadarDescView;
    SwitcherCell mRadarSwitcherCell;
    TextView mUpwardsDesc;
    android.view.View mUpwardsDescLayout;
    SwitcherCell mUpwardsSwitchCell;

    static {
    }

    private void Wwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mPrecisionLandingSwitchCell, z == boolean0.booleanValue());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureState featureState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuFragment perceptionMenuFragment0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuFragment perceptionMenuFragment0, SwitcherCell switcherCell0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuFragment perceptionMenuFragment0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, OnClickListener commonAlertDialog$OnClickListener0) {
    }

    private void aIP() {
    }

    private void ajs() {
    }

    private void atD() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void eX(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void eY(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void eZ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void fa(boolean z) {
        this.mPrecisionLandingSwitchCell.setOnCheckedChangedListener(null);
        this.mPrecisionLandingSwitchCell.setChecked(z);
        this.mPrecisionLandingSwitchCell.setOnCheckedChangedListener(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void fs(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void ft(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuContract$View
    public void fu(boolean z) {
    }

    private void fv(boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.ehA.fr(z).subscribe(new -..Lambda.PerceptionMenuFragment.CYdQbNeRBx_uYCF-N9mTfOHEj_Y(this, z)));
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$0tAJ_1Kn7O8nEecIfnYtK93dN14(PerceptionMenuFragment perceptionMenuFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$3C1bd0SGkX8G9riMcJ36m9_0Xqs(PerceptionMenuFragment perceptionMenuFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$CYdQbNeRBx_uYCF-N9mTfOHEj_Y(PerceptionMenuFragment perceptionMenuFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$ER5ntR-x0EOL2pxtgzBA7XtyXBc(PerceptionMenuFragment perceptionMenuFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$Rn5NBLHcnObojjFevPe271U4rN0(PerceptionMenuFragment perceptionMenuFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$e6KaYXPBjvZoqKw_KnU4NqHe5eQ(PerceptionMenuFragment perceptionMenuFragment0, boolean z, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuFragment.1 implements OnClickListener {
            final SwitcherCell ehB;
            final PerceptionMenuFragment ehC;

            com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuFragment.1(PerceptionMenuFragment perceptionMenuFragment0, SwitcherCell switcherCell0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuFragment.2 implements OnClickListener {
            final SwitcherCell ehB;
            final PerceptionMenuFragment ehC;

            com.dji.industry.pilot.flightbase.setting.perception.PerceptionMenuFragment.2(SwitcherCell switcherCell0) {
                PerceptionMenuFragment.this = perceptionMenuFragment0;
                this.ehB = switcherCell0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                PerceptionMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuFragment.this, false);
            }
        }

    }

    public void onClickEvent(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.ehA = null;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Subscribe(tags = {@Tag("tag_on_unit_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventUnitChanged(Integer integer0) {
        this.atD();
        this.aIP();
    }

    private void setDownwardVisionSystem(boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.ehA.bz(z).subscribe(new -..Lambda.PerceptionMenuFragment.3C1bd0SGkX8G9riMcJ36m9_0Xqs(this, z)));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dLx)) {
            this.dqS = (Model)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

