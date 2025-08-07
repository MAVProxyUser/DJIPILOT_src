package com.dji.industry.pilot.flightbase.setting.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.keysdk.DJIKey;
import io.reactivex.ObservableSource;

public class CommonMenuFragment extends MenuFragment implements OnItemSelectedListener, OnCheckedChangedListener, KeyView, View {
    private static final String TAG;
    private DJIKey dFr;
    Presenter dQd;
    private DJIKey dQv;
    private String dQw;
    private long dQx;
    private KeyPresenter drg;
    SwitcherCell mECSBeepingCell;
    SwitcherCell mHdMapSwitchCell;
    TextCell mLedTextCell;
    TextCell mRenameCell;
    SwitcherCell mShowGPSSwitchCell;
    SwitcherCell mShowRouteSwitchCell;
    SpinnerCell mSpinnerCell;

    private void O000000(Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0) throws Exception {
    }

    private boolean aBD() {
    }

    private void aBE() {
    }

    private void aBF() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.CommonMenuContract$View
    public void eb(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initKeyListener() {
    }

    public static void lambda$HEfjUzsdzQHYFMTT47ZS8nF4NTI(CommonMenuFragment commonMenuFragment0, Boolean boolean0) {
    }

    public static void lambda$X3PkRzCa1ZEavqbQjQEvUZmoHVI(CommonMenuFragment commonMenuFragment0, boolean z, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.dQd = null;
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
        this.dQd.onStop();
        super.onDestroyView();
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        if(spinnerCell0.getId() == 0x7F0A0CB8 && v != v1) {  // id:setting_menu_common_map_spinner
            this.dQd.nF(v1);
            this.aBF();
        }
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
        super.onStart();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

