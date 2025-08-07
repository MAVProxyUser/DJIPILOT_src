package com.dji.industry.pilot.flightbase.setting.onboard.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.domain.model.OnBoardEnableState;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.onboard.IOOnboardManager;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract.View;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigPresenter;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardProductType;
import com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardConfigView;
import com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardPortDetailsDialog;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import com.mikepenz.iconics.view.IconicsImageView;
import io.reactivex.android.schedulers.AndroidSchedulers;

public class OnBoardConfigFragment extends MenuFragment implements OnCheckedChangedListener, View {
    private static final String TAG;
    OnBoardConfigPresenter efk;
    public static final String efl;
    private SimpleDialog efm;
    private OnBoardPortDetailsDialog efn;
    private SimpleDialog efo;
    private OnBoardProductType efp;
    OnBoardConfigView mConfigContentView;
    LinearLayout mConfigLayout;
    SwitcherCell mConfigOsdkSwitch;
    SwitcherCell mConfigPpsSwitch;
    SwitcherCell mConfigSwitch;
    SwitcherCell mConfigSwitch420;
    SwitcherCell mConfigVisibleSwitch;
    IconicsImageView mHelpImageView;
    Button mLoadConfigButton;
    LinearLayout mPowerConfigLayout;
    Button mSaveConfigButton;

    private static void Wwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwww(boolean z, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mConfigOsdkSwitch, ((boolean)(((int)z) ^ 1)));
        }
    }

    private void Wwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0, String s) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, CharSequence charSequence0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z, OnBoardEnableState onBoardEnableState0) throws Exception {
        boolean z1;
        if(switcherCell0.getId() == 0x7F0A0991) {  // id:onboard_config_switch_420
            z1 = true;
        }
        else {
            z1 = false;
            if(OnBoardEnableState.SUCCESS == onBoardEnableState0 == ((int)z)) {
                z1 = true;
            }
        }
        this.mConfigContentView.setEnabled(z1);
        this.mLoadConfigButton.setEnabled(z1);
        this.mSaveConfigButton.setEnabled(z1);
        if(OnBoardEnableState.SUCCESS != onBoardEnableState0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mConfigSwitch, ((boolean)(((int)z) ^ 1)));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mConfigSwitch420, ((boolean)(((int)z) ^ 1)));
            if(OnBoardEnableState.BATTERY_NOT_READY == onBoardEnableState0) {
                if(this.efo == null) {
                    this.efo = new Builder(this.getActivity()).fY(0x7F110104).gj(0x7F1115B0).ad(true).ae(true).gs(0x7F1115AD).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.OnBoardConfigFragment._Jz8SoZCY2CSWeNGSsHC59uipeE.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.OnBoardConfigFragment.XJtDF1vmhlB5GG_IUi8ApMTCmTg.INSTANCE).QY();  // string:app_warning "Warning"
                }
                this.efo.show();
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0, String s) throws Exception {
        iOConfigOnBoard0.Www(Long.valueOf(System.currentTimeMillis()));
        iOConfigOnBoard0.setName(s);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.efk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOConfigOnBoard0).onErrorReturnItem(Boolean.valueOf(false)).subscribe(-..Lambda.OnBoardConfigFragment.1eYqKLnUv67taGfqC8xElGBSnmQ.INSTANCE));
    }

    private static void Xxxxxxxx(Boolean boolean0) throws Exception {
    }

    private static void Xxxxxxxxx(Boolean boolean0) throws Exception {
    }

    private void aIp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    public void btnOnClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$View
    public void fh(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$View
    public void fi(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$View
    public void fj(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardConfigContract$View
    public void fk(boolean z) {
    }

    private void fl(boolean z) {
        IOConfigOnBoard iOConfigOnBoard0 = IOOnboardManager.getInstance().aHT();
        iOConfigOnBoard0.js(this.efp.value());
        if(iOConfigOnBoard0 != null) {
            if(z) {
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.efk.aHZ().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OnBoardConfigFragment.gG89RPyKYwbSfsU6IvWnqjK3h2g(this, iOConfigOnBoard0)));
                return;
            }
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.efk.aHZ().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OnBoardConfigFragment.9LXL3Su04NuAWiSAdASYxD-8zIg(this, iOConfigOnBoard0)));
        }
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {
        this.mConfigSwitch.setOnCheckedChangedListener(null);
        this.mConfigSwitch.setChecked(false);
        this.mConfigSwitch.setOnCheckedChangedListener(this);
        this.mConfigOsdkSwitch.setOnCheckedChangedListener(this);
        this.mConfigPpsSwitch.setOnCheckedChangedListener(this);
        this.mConfigSwitch420.setOnCheckedChangedListener(this);
        this.mConfigVisibleSwitch.setOnCheckedChangedListener(null);
        this.mConfigVisibleSwitch.setChecked(false);
        this.mConfigVisibleSwitch.setOnCheckedChangedListener(this);
        if(!ProductTypeUtils.Kkkk(GlobalParamsManager.getInstance().bNK())) {
            this.mConfigOsdkSwitch.setVisibility(8);
            this.mConfigPpsSwitch.setVisibility(8);
            this.mConfigVisibleSwitch.setVisibility(8);
            this.mConfigSwitch420.setVisibility(8);
            this.mPowerConfigLayout.setVisibility(0);
        }
        this.mConfigContentView.setEnabled(false);
        this.mLoadConfigButton.setEnabled(false);
        this.mSaveConfigButton.setEnabled(false);
    }

    public static void lambda$1eYqKLnUv67taGfqC8xElGBSnmQ(Boolean boolean0) {
    }

    public static void lambda$9LXL3Su04NuAWiSAdASYxD-8zIg(OnBoardConfigFragment onBoardConfigFragment0, IOConfigOnBoard iOConfigOnBoard0, String s) {
    }

    public static void lambda$9k27t8ptryhDCFb67Nh32lpRUv0(OnBoardConfigFragment onBoardConfigFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$EoIQDyQ543MclDaWclRmJR4u5aY(OnBoardConfigFragment onBoardConfigFragment0, IOConfigOnBoard iOConfigOnBoard0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$IE5mMcK1dHsRJC772RaxYqeYc5o(OnBoardConfigFragment onBoardConfigFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$JesBXFaAAFJxcPHwsLkkXueVx88(MaterialDialog materialDialog0, CharSequence charSequence0) {
    }

    public static void lambda$PBO70ITBraSwTm1Sbu8a0tq5W34(OnBoardConfigFragment onBoardConfigFragment0, DialogInterface dialogInterface0) {
    }

    public static void lambda$S18a-jm-zJC0rZr8K6FQ6IHc-uU(Boolean boolean0) {
    }

    public static void lambda$UiZhExJvs7NBfwDdPXN-AFSR99E(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        OnBoardConfigFragment.Wwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$XJtDF1vmhlB5GG_IUi8ApMTCmTg(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        OnBoardConfigFragment.Wwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$_Jz8SoZCY2CSWeNGSsHC59uipeE(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ap3ULkp0Hw0Y2fVZSI_lIps3ov8(OnBoardConfigFragment onBoardConfigFragment0, boolean z, Boolean boolean0) {
    }

    public static void lambda$gG89RPyKYwbSfsU6IvWnqjK3h2g(OnBoardConfigFragment onBoardConfigFragment0, IOConfigOnBoard iOConfigOnBoard0, String s) {
    }

    public static void lambda$h9BhFmLp4vMgPX0GlA7FgYdQFs8(OnBoardConfigFragment onBoardConfigFragment0, SwitcherCell switcherCell0, boolean z, OnBoardEnableState onBoardEnableState0) {
    }

    public static void lambda$rxDZ_3Z8NIPuJVj2sGieLbH0ax0(OnBoardConfigFragment onBoardConfigFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.efk = null;
        RxBusUtil.unregister(this);
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Subscribe(tags = {@Tag("tag_io_onboard_item_head_click")}, thread = EventThread.MAIN_THREAD)
    public void onEventHeadClick(IOStatesOnBoard iOStatesOnBoard0) {
        if(iOStatesOnBoard0 == null) {
            return;
        }
        OnBoardSettingFragment onBoardSettingFragment0 = new OnBoardSettingFragment();
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("io_onboard_model_tag", iOStatesOnBoard0);
        onBoardSettingFragment0.setArguments(bundle0);
        OnBoardConfigFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getFragmentManager(), onBoardSettingFragment0, true);
    }

    public void onEventShowSaveWarning(Boolean boolean0) {
    }
}

