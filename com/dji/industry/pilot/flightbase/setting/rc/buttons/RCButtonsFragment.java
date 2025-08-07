package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell.OnTabListItemClickListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter.OnListViewItemClickListener;
import com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter.RcCustomRcKey;
import com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter;
import com.google.android.material.tabs.TabLayout.Tab;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import java.util.LinkedHashMap;
import java.util.List;

public class RCButtonsFragment extends MenuFragment implements OnItemSelectedListener, OnTabListItemClickListener, OnListViewItemClickListener, View {
    private static final String TAG;
    TextView addbtn;
    private SimpleDialog eim;
    private LinkedHashMap ejF;
    RCButtonsPresenter ekd;
    private RcKeyMapAdapter eke;
    private RcCustomItemAdapter ekf;
    ListView listView;
    TabSpinnerCell m5dDownSpinner;
    TabSpinnerCell m5dLeftSpinner;
    TabSpinnerCell m5dRightSpinner;
    TabSpinnerCell m5dUpSpinner;
    TabSpinnerCell mC1Spinner;
    TabSpinnerCell mC2Spinner;
    Button resetBtn;
    SpinnerCell userSelectSpinner;
    private List users;

    private void E(android.view.View view0) {
    }

    private void IS() {
    }

    private static void Illllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private static void O0000000(Boolean boolean0) throws Exception {
    }

    private static void Www(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListView listView0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.buttons.RCButtonsContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    private ButtonAction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, android.view.View view0, CustomizableButton professionalRC$CustomizableButton0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, RcKeyMapItem rcKeyMap$RcKeyMapItem0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter$OnListViewItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, android.view.View view0, int v1, RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell$OnTabListItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, android.view.View view0, android.view.View view1, int v1, long v2) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.RcCustomItemAdapter$OnListViewItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, int v, RcCustomRcKey rcCustomItemAdapter$RcCustomRcKey0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.buttons.RCButtonsContract$View
    public void Zzzzzzz(List list0) {
    }

    private void aJs() {
        TabSpinnerCell tabSpinnerCell0 = this.mC1Spinner;
        if(tabSpinnerCell0 != null) {
            tabSpinnerCell0.setOnTabListItemClickListener(null);
        }
        TabSpinnerCell tabSpinnerCell1 = this.mC2Spinner;
        if(tabSpinnerCell1 != null) {
            tabSpinnerCell1.setOnTabListItemClickListener(null);
        }
        TabSpinnerCell tabSpinnerCell2 = this.m5dUpSpinner;
        if(tabSpinnerCell2 != null) {
            tabSpinnerCell2.setOnTabListItemClickListener(null);
        }
        TabSpinnerCell tabSpinnerCell3 = this.m5dDownSpinner;
        if(tabSpinnerCell3 != null) {
            tabSpinnerCell3.setOnTabListItemClickListener(null);
        }
        TabSpinnerCell tabSpinnerCell4 = this.m5dLeftSpinner;
        if(tabSpinnerCell4 != null) {
            tabSpinnerCell4.setOnTabListItemClickListener(null);
        }
        TabSpinnerCell tabSpinnerCell5 = this.m5dRightSpinner;
        if(tabSpinnerCell5 != null) {
            tabSpinnerCell5.setOnTabListItemClickListener(null);
        }
        RcCustomItemAdapter rcCustomItemAdapter0 = this.ekf;
        if(rcCustomItemAdapter0 != null) {
            rcCustomItemAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            this.ekf = null;
        }
    }

    private void aKa() {
    }

    private LinkedHashMap aKb() {
    }

    private void auz() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.buttons.RCButtonsContract$View
    public void fA(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D02A5;  // layout:setting_menu_rc_buttons_layout
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.buttons.RCButtonsContract$View
    public void hW(String s) {
    }

    public void initView() {
    }

    public static void lambda$Q7RCPZMJhd1erXXhSPUpSFSbMDk(RCButtonsFragment rCButtonsFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        rCButtonsFragment0.Wwww(materialDialog0, dialogAction0);
    }

    public static void lambda$T_zvifsJwbd7za6kfrX7LCtfev8(android.view.View view0, RcKeyMapItem rcKeyMap$RcKeyMapItem0, Boolean boolean0) {
    }

    public static void lambda$jZyKPNa37BcFOEmB-FxpPbtSwfc(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$w64uAs0JYlVkYos0v7F-yFoTeSE(RCButtonsFragment rCButtonsFragment0, android.view.View view0) {
    }

    public static void lambda$wmJ_U1eSGQFq08vd7WuAgIDu97Y(Boolean boolean0) {
    }

    public static void lambda$x0SMzyHrFLDDDWxVvx0cxAyYoRQ(Throwable throwable0) {
        RCButtonsFragment.Illllllllllllllllllll(throwable0);
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onPause() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell$OnTabListItemClickListener
    public void onTabSelected(Tab tabLayout$Tab0) {
    }
}

