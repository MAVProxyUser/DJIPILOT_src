package com.dji.industry.pilot.flightbase.setting.hd;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import io.reactivex.CompletableEmitter;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;

public class SystemHDMIOSdSettingFragment extends MenuFragment implements OnSeekBarChangeListener {
    public static final long dYS;
    private long dYf;
    SeekBarCell mBottomMarginCell;
    private CompositeDisposable mCompositeDisposable;
    SeekBarCell mLeftMarginCell;
    LinearLayout mOsdMarginLy;
    SeekBarCell mRightMarginCell;
    SeekBarCell mTopMarginCell;

    private void Kkkk(Long long0) throws Exception {
    }

    private static void Wwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        singleEmitter0.onSuccess(Long.valueOf(SharedPreferencesUtil.getLong("pref_key_system_hdmi_osd", 842150450L, false)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
        SharedPreferencesUtil.putLong("pref_key_system_hdmi_osd", this.dYf, false);
        completableEmitter0.onComplete();
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v, boolean z) {
    }

    private void aGn() {
    }

    private void aGo() {
    }

    private static void aGp() throws Exception {
    }

    private void amQ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D02B1;  // layout:setting_menu_system_hdmi_osd_setting_layout
    }

    public static void lambda$SJJMJdeOSbw1dNEyRg2QQZxkhfM() {
    }

    public static void lambda$i9Igx3o9qmZtRmt47VoVottR-SY(SystemHDMIOSdSettingFragment systemHDMIOSdSettingFragment0, CompletableEmitter completableEmitter0) {
        systemHDMIOSdSettingFragment0.Wwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$odRds6wZGwfb8P_LNsrHcLAFAYM(SingleEmitter singleEmitter0) {
    }

    public static void lambda$uNnOCRVrYD_UMms0Z40G3nAi_zs(SystemHDMIOSdSettingFragment systemHDMIOSdSettingFragment0, Long long0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
    }
}

