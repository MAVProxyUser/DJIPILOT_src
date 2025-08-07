package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeButtonCell.OnValueChangedListener;
import com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeButtonCell;
import com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeDmEditCell;
import com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeEditCell.OnEditValueChangedListener;
import com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeEditCell;
import com.dji.industry.pilot.flightbase.setting.rtk.item.NumberFormatEditText;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.keysdk.DJIKey;
import java.util.Locale;

public class RtkOriginalCoordinateFragment extends MenuFragment implements TextWatcher, KeyView, OnValueChangedListener, OnEditValueChangedListener, com.dji.industry.pilot.flightbase.setting.rtk.item.NumberFormatEditText.OnValueChangedListener {
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey dwe;
    private DJIKey dwg;
    private DJIKey eqT;
    private DJIKey eqV;
    private DJIKey eqW;
    RtkCommonCoordinateRepository eqX;
    private LocationCoordinate3D era;
    private boolean erc;
    private CoordinateFragmentType esT;
    private double esU;
    private LocationCoordinate3D esV;
    private InputMode esW;
    private long esX;
    private boolean esY;
    private LocationCoordinate3D esc;
    CoordinateModeButtonCell mAltitudeBc;
    NumberFormatEditText mAltitudeDmEt;
    NumberFormatEditText mAltitudeDmsEt;
    CheckBox mCommCoorChk;
    TextView mCommCoorManagerBtn;
    TextView mCommCoorNameTv;
    EditText mCommCoorNameValueEt;
    Button mConfirmBtn;
    ConstraintLayout mCoordinateAdjustmentItemDD;
    ConstraintLayout mCoordinateAdjustmentItemDM;
    ConstraintLayout mCoordinateAdjustmentItemDMS;
    TextView mDividerTv;
    CoordinateModeButtonCell mLatitudeBc;
    CoordinateModeDmEditCell mLatitudeDmEc;
    CoordinateModeEditCell mLatitudeDmsEc;
    CoordinateModeButtonCell mLongitudeBc;
    CoordinateModeDmEditCell mLongitudeDmEc;
    CoordinateModeEditCell mLongitudeDmsEc;
    TextView mOriginalAltitude;
    View mOriginalCoordinateLayout;
    ScrollView mOriginalCoordinateScroll;
    TextView mOriginalCoordinateTv;
    TextView mOriginalLatitude;
    TextView mOriginalLongitude;
    TextView mRelativeDistanceTv;
    Button mResetBtn;
    Button mSaveBtn;
    private String mTitle;

    public RtkOriginalCoordinateFragment() {
    }

    public RtkOriginalCoordinateFragment(String s) {
        this.esT = CoordinateFragmentType.eso;
        this.esX = -1L;
        this.mTitle = s;
    }

    private void Jr() {
        if(this.getArguments() != null) {
            int v = this.getArguments().getInt(CoordinateFragmentType.getClassName(), 0);
            if(v == CoordinateFragmentType.eso.ordinal()) {
                this.esT = CoordinateFragmentType.eso;
                return;
            }
            if(v == CoordinateFragmentType.esp.ordinal()) {
                this.esT = CoordinateFragmentType.esp;
                return;
            }
            this.esT = CoordinateFragmentType.esq;
        }
    }

    private static void Kkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void Kkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        if(!this.esY) {
            ToastBox.iT(0x7F11047F);  // string:dji_check_rtk_not_used "Not used rtk fusion data"
            return;
        }
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eqT, this.esV).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.RtkOriginalCoordinateFragment.QMAawSQGwyxrdFukH5fcYEo7Cik(this, z, s)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputMode rtkCoordinateConstants$InputMode0) {
        int v2;
        int v3;
        if(rtkCoordinateConstants$InputMode0 == null) {
            return;
        }
        int v = 1;
        int v1 = 0;
        switch(com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkOriginalCoordinateFragment.1.esZ[rtkCoordinateConstants$InputMode0.ordinal()]) {
            case 1: {
                this.aMn();
                v2 = 0;
                v3 = 0;
                break;
            }
            case 2: {
                this.fM(false);
                v2 = 1;
                v = 0;
                v3 = 0;
                break;
            }
            case 3: {
                this.fM(true);
                v2 = 1;
                v = 0;
                v3 = 0;
                break;
            }
            case 4: {
                this.fN(true);
                v2 = 0;
                v = 0;
                v3 = 1;
                break;
            }
            case 5: {
                this.fN(false);
                v2 = 0;
                v = 0;
                v3 = 1;
                break;
            }
            default: {
                v2 = 0;
                v = 0;
                v3 = 0;
                break;
            }
        }
        this.mCoordinateAdjustmentItemDD.setVisibility((v == 0 ? 8 : 0));
        this.mCoordinateAdjustmentItemDMS.setVisibility((v2 == 0 ? 8 : 0));
        ConstraintLayout constraintLayout0 = this.mCoordinateAdjustmentItemDM;
        if(v3 == 0) {
            v1 = 8;
        }
        constraintLayout0.setVisibility(v1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            if(z) {
                this.eqX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-1L, s, this.esV.getLongitude(), this.esV.getLatitude(), this.esV.getAltitude());
            }
            ToastBox.iT(0x7F1119B5);  // string:setting_menu_setting_success "Saved successfully"
            if(this.getFragmentManager() != null) {
                this.getFragmentManager().popBackStack();
                return;
            }
        }
        else {
            ToastBox.iT(0x7F1119B4);  // string:setting_menu_setting_fail "Setting failed"
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, double f, double f1, float f2) {
        return locationCoordinate3D0 != null && locationCoordinate3D0.getLatitude() == f && locationCoordinate3D0.getLongitude() == f1 ? locationCoordinate3D0.getAltitude() != f2 : true;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeEditCell$OnEditValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, double f, double f1, double f2) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.item.CoordinateModeButtonCell$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateModeButtonCell coordinateModeButtonCell0, double f) {
        if(coordinateModeButtonCell0 != null && coordinateModeButtonCell0.getVisibility() == 0) {
            if(coordinateModeButtonCell0 == this.mLongitudeBc) {
                this.esV.setLongitude(f);
            }
            else if(coordinateModeButtonCell0 == this.mLatitudeBc) {
                this.esV.setLatitude(f);
            }
            else if(coordinateModeButtonCell0 == this.mAltitudeBc) {
                this.esV.setAltitude(((float)f));
            }
            this.aMt();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.item.NumberFormatEditText$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NumberFormatEditText numberFormatEditText0, double f) {
    }

    private void aMk() {
    }

    private void aMl() {
    }

    private void aMm() {
    }

    private void aMn() {
    }

    private void aMo() {
        if(this.esT == CoordinateFragmentType.eso || this.esT == CoordinateFragmentType.esp) {
            if(this.era != null) {
                int v = PreferencesUtil.getInt("pref_key_gps_format_pattern", 0);
                String[] arr_s = ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.era.getLatitude(), this.era.getLongitude(), v, true);
                this.mOriginalLatitude.setText(arr_s[0]);
                this.mOriginalLongitude.setText(arr_s[1]);
                this.mOriginalAltitude.setText(String.format(Locale.US, "%.3f", this.era.getAltitude()));
                return;
            }
            this.mOriginalLongitude.setText(0x7F111566);  // string:not_a_num "N/A"
            this.mOriginalLatitude.setText(0x7F111566);  // string:not_a_num "N/A"
            this.mOriginalAltitude.setText(0x7F111566);  // string:not_a_num "N/A"
        }
    }

    private void aMp() {
        if(this.esV == null) {
            return;
        }
        if(this.esW == null) {
            return;
        }
        switch(com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkOriginalCoordinateFragment.1.esZ[this.esW.ordinal()]) {
            case 1: {
                this.aMq();
                return;
            }
            case 2: 
            case 3: {
                this.aMr();
                return;
            }
            case 4: 
            case 5: {
                this.aMs();
                return;
            }
            default: {
                return;
            }
        }
    }

    private void aMq() {
    }

    private void aMr() {
    }

    private void aMs() {
    }

    private void aMt() {
    }

    private void aMu() {
    }

    private void aMv() {
    }

    private void aMw() {
        if(this.eqX.ahi()) {
            if((this.eqX.fe(this.mCommCoorNameValueEt.getText().toString())) || !this.eqX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-1L, this.mCommCoorNameValueEt.getText().toString(), this.esV.getLongitude(), this.esV.getLatitude(), this.esV.getAltitude())) {
                return;
            }
            if(this.getFragmentManager() != null) {
                this.getFragmentManager().popBackStack();
                return;
            }
        }
        else if(this.getContext() != null) {
            new Builder(this.getContext()).Kkkkkkkkk("").Kkkkkkk("").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.RtkOriginalCoordinateFragment.WZ_4ISsn4qGNqjmVURLjcxVdgqk.INSTANCE).QY().show();
        }
    }

    private void aMx() {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    private void ajs() {
    }

    private void asH() {
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eqV);
        if(this.esT == CoordinateFragmentType.eso) {
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwe);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eqW);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwg);
        }
        this.drg.onStart();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return StringUtil.isEmpty(this.mTitle) ? "" : this.mTitle;
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    private void fM(boolean z) {
    }

    private void fN(boolean z) {
        if(this.mCommCoorNameValueEt.getVisibility() == 0) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.mCommCoorNameValueEt.getLayoutParams();
            viewGroup$LayoutParams0.width = this.getResources().getDimensionPixelOffset(0x7F07096F);  // dimen:rtk_location_name_edit_width
        }
        this.mLongitudeDmEc.setSpinnerVisibility(z);
        this.mLatitudeDmEc.setSpinnerVisibility(z);
        this.mLongitudeDmEc.aMU();
        this.mLatitudeDmEc.aMU();
    }

    private void fO(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D02D2;  // layout:setting_ui_rtk_adv_coordinate_adjustment_layout
    }

    private void initView() {
    }

    public static void lambda$N6-7WTdPfi2fvuD4NE3DVbdJJiM(RtkOriginalCoordinateFragment rtkOriginalCoordinateFragment0, EditText editText0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$QMAawSQGwyxrdFukH5fcYEo7Cik(RtkOriginalCoordinateFragment rtkOriginalCoordinateFragment0, boolean z, String s, Boolean boolean0) {
    }

    public static void lambda$WZ_4ISsn4qGNqjmVURLjcxVdgqk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$aU5pn7oafLeOp0sbANCQgI_feiY(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        RtkOriginalCoordinateFragment.Kkkkkkkkkkkk(materialDialog0, dialogAction0);
    }

    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    public void updateGpsWidgetUI(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkOriginalCoordinateFragment.1 {
        static final int[] esZ;

        static {
        }
    }

}

