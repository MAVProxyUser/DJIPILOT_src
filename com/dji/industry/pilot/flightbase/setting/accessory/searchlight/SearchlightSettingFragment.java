package com.dji.industry.pilot.flightbase.setting.accessory.searchlight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class SearchlightSettingFragment extends MenuFragment implements OnSeekBarChangeListener, OnCheckedChangedListener, KeyView {
    private CompositeDisposable cCd;
    private DJIKey dMl;
    private DJIKey dMm;
    private DJIKey dMn;
    private boolean dMo;
    private int dMp;
    private boolean dMq;
    private List dMr;
    private KeyPresenter drg;
    private boolean dzK;
    SeekBarCell mBrightnessCell;
    SwitcherCell mEnableSwitchCell;

    private void Illlllllll(Integer integer0) {
    }

    private static Boolean Kkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue() && this.dMr.size() == 0) {
            this.mBrightnessCell.setProgress(v);
        }
        this.dMq = false;
        this.aAw();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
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

    private void aAw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "Spotlight Settings";
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D02AD;  // layout:setting_menu_searchlight_layout
    }

    public static Boolean lambda$OPMFZkT7_AoEOjTEaZVkNgW0JVQ(Throwable throwable0) {
        return SearchlightSettingFragment.Kkkkkkkkkkkkkkkk(throwable0);
    }

    public static void lambda$gqoO6TChleYiJRlMKB8PtLqyUGk(SearchlightSettingFragment searchlightSettingFragment0, int v, Boolean boolean0) {
    }

    public static void lambda$rsSaygZN6nauVxAVBeDMPqjzk4E(SearchlightSettingFragment searchlightSettingFragment0, boolean z, Boolean boolean0) {
        searchlightSettingFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, boolean0);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

