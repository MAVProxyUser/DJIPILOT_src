package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.LocationUtils;
import dji.keysdk.DJIKey;
import java.util.List;

public class RtkAdvancedFragment extends MenuFragment implements KeyView, OnItemClickListener {
    private SimpleDialog dUG;
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey dwg;
    private DJIKey eqT;
    private DJIKey eqU;
    private DJIKey eqV;
    private DJIKey eqW;
    RtkCommonCoordinateRepository eqX;
    private List eqY;
    private List eqZ;
    private LocationCoordinate3D era;
    private RtkCommonCoordinateDialogAdapter erb;
    private boolean erc;
    TextView mAltitudeValue;
    TextView mCommCoorAdjustBtn;
    TextView mCommCoorDescTv;
    RelativeLayout mCommCoorLayout;
    TextView mLatitudeValue;
    Button mLocationCoorAdjustBtn;
    Button mLocationCoorResetBtn;
    TextView mLongitudeValue;
    TextCell mPasswordModify;

    private void Cccc(Boolean boolean0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private void Kkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkChkCommonCoordinateEntity rtkChkCommonCoordinateEntity0, RtkChkCommonCoordinateEntity rtkChkCommonCoordinateEntity1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkCommonCoordinateDialogAdapter$OnItemClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateDialogHolder rtkCommonCoordinateDialogAdapter$RtkCommonCoordinateDialogHolder0, int v) {
    }

    private List Zzzzz(List list0) {
    }

    private void aGy() {
    }

    private void aLP() {
    }

    private void aLQ() {
        this.eqZ.clear();
        for(Object object0: this.eqY) {
            RtkChkCommonCoordinateEntity rtkChkCommonCoordinateEntity0 = (RtkChkCommonCoordinateEntity)object0;
            double f = ConvertUtil.QQO(this.era.getAltitude());
            double f1 = LocationUtils.gps2m(this.era.getLatitude(), this.era.getLongitude(), f, rtkChkCommonCoordinateEntity0.getLatitude(), rtkChkCommonCoordinateEntity0.getLongitude(), ConvertUtil.QQO(rtkChkCommonCoordinateEntity0.getAltitude()));
            if(!(f1 <= RtkCoordinateConstants.esm) || !(f1 > RtkCoordinateConstants.esn)) {
                continue;
            }
            this.eqZ.add(new RtkChkCommonCoordinateEntity(rtkChkCommonCoordinateEntity0.getName(), rtkChkCommonCoordinateEntity0.getLongitude(), rtkChkCommonCoordinateEntity0.getLatitude(), rtkChkCommonCoordinateEntity0.getAltitude()));
        }
        if(this.eqZ.size() > 0) {
            this.mCommCoorLayout.setVisibility(0);
            this.mCommCoorDescTv.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1117D2, new Object[]{this.eqZ.size()}));  // string:rtk_adv_gps_location_common_coordinates "%s sets of frequent coordinates 
                                                                                                                             // within 15 m. Positioning can be adjusted to frequent coordinates"
        }
        else {
            this.mCommCoorLayout.setVisibility(8);
        }
        if(this.dUG != null && (this.dUG.isShowing())) {
            if(this.eqZ.size() > 0) {
                this.aLR();
                ((RtkChkCommonCoordinateEntity)this.eqZ.get(0)).p(true);
                this.erb.notifyDataSetChanged();
                return;
            }
            this.dUG.dismiss();
        }
    }

    private void aLR() {
    }

    private void aLS() {
    }

    private void aLT() {
        if(!this.erc) {
            this.era = null;
            this.aLP();
        }
        this.fJ(this.erc);
    }

    private void aLU() {
    }

    private int aLV() {
        for(int v = 0; v < this.eqZ.size(); ++v) {
            if(((RtkChkCommonCoordinateEntity)this.eqZ.get(v)).In()) {
                return v;
            }
        }
        return -1;
    }

    private void asH() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void fJ(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$58WXDXX_kUpfsnTigM1IoaY2QkQ(RtkAdvancedFragment rtkAdvancedFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        rtkAdvancedFragment0.Kkkkkkkkkkkkkkkkkk(materialDialog0, dialogAction0);
    }

    public static void lambda$IjvqH3OOwCZ3wcPBXLNoVJrdnuk(RtkAdvancedFragment rtkAdvancedFragment0, Boolean boolean0) {
    }

    public static void lambda$Pe2Pw-JT5pQWQ7TutgdsE3P5mJE(MaterialDialog materialDialog0, Boolean boolean0) {
        RtkAdvancedFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(materialDialog0, boolean0);
    }

    public static int lambda$_CSlrR6lo7qfWuO8qSBL_9o6iko(RtkAdvancedFragment rtkAdvancedFragment0, RtkChkCommonCoordinateEntity rtkChkCommonCoordinateEntity0, RtkChkCommonCoordinateEntity rtkChkCommonCoordinateEntity1) {
    }

    public static void lambda$bmsQvTTaszOfriHsVL4IiljTul0(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    void onAdvanceClick(View view0) {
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

    public void onGpsFormatChange(Integer integer0) {
    }

    public void onPasswdChange(String s) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

