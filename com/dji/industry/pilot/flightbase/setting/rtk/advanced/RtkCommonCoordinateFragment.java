package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.cache.po.RtkCommonCoordinateEntity;
import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.RTKState;
import dji.keysdk.DJIKey;
import dji.ui.internal.RecyclerListView;
import java.util.List;

public class RtkCommonCoordinateFragment extends MenuFragment implements KeyView, OnItemClickListener {
    private KeyPresenter drg;
    private DJIKey eqV;
    RtkCommonCoordinateRepository erZ;
    private RtkCommonCoordinateAdapter esa;
    private List esb;
    private LocationCoordinate3D esc;
    Button mCommCoorAddBtn;
    RecyclerListView mCommCoorRlv;
    TextView mCommCoorTitle;
    Button mNoneCommCoorIAddBtn;
    TextView mNoneCommCoorIDescTv;
    ImageView mNoneCommCoorIv;

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkCommonCoordinateAdapter$OnItemClickListener
    public void Kkkkkkkkkk(View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkCommonCoordinateAdapter$OnItemClickListener
    public void Kkkkkkkkkkk(View view0, int v) {
    }

    private static void Kkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void Kkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCommonCoordinateEntity rtkCommonCoordinateEntity0, RtkCommonCoordinateEntity rtkCommonCoordinateEntity1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2, double f3, double f4, float f5) {
        return f == f3 && f1 == f4 ? f2 != f5 : true;
    }

    private void aMf() {
        this.mCommCoorTitle.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1117C5, new Object[]{this.esb.size()}));  // string:rtk_adv_common_coordinate_count_title "Frequent Coordinate (%s)"
    }

    private void aMg() {
    }

    private void ajs() {
    }

    private void asH() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void fn(boolean z) {
        int v = 0;
        this.mCommCoorTitle.setVisibility((z ? 0 : 8));
        this.mCommCoorAddBtn.setVisibility((z ? 0 : 8));
        this.mCommCoorRlv.setVisibility((z ? 0 : 8));
        this.mNoneCommCoorIv.setVisibility((z ? 8 : 0));
        this.mNoneCommCoorIDescTv.setVisibility((z ? 8 : 0));
        Button button0 = this.mNoneCommCoorIAddBtn;
        if(z) {
            v = 8;
        }
        button0.setVisibility(v);
        this.aMf();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initParams() {
        this.esb.clear();
        this.esb.addAll(this.erZ.loadAll());
        if(this.esb != null && this.esb.size() != 0) {
            this.fn(true);
            this.esa = new RtkCommonCoordinateAdapter(this.esb, this.esc);
            if(this.getContext() != null) {
                this.mCommCoorRlv.setLayoutManager(new LinearLayoutManager(this.getContext(), 1, false));
            }
            this.mCommCoorRlv.setAdapter(this.esa);
            this.esa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            this.aMg();
            this.asH();
            return;
        }
        this.fn(false);
    }

    public static void lambda$iXzD_a8Yqqcoc8PF-de0apydyqc(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static int lambda$jtfMUw9Vcf6LkJBMkwBS9L0V13Y(RtkCommonCoordinateFragment rtkCommonCoordinateFragment0, RtkCommonCoordinateEntity rtkCommonCoordinateEntity0, RtkCommonCoordinateEntity rtkCommonCoordinateEntity1) {
        return rtkCommonCoordinateFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkCommonCoordinateEntity0, rtkCommonCoordinateEntity1);
    }

    public static void lambda$msmrPuVcBzhzZUJcMbrc6mbD3Nw(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$qIap8PTZvuzDUA_V9y3_x1c4Z6o(RtkCommonCoordinateFragment rtkCommonCoordinateFragment0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public void onClickEvent(View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.initParams();
        return this.ceR;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    public void onGpsFormatChange(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkCommonCoordinateAdapter$OnItemClickListener
    public void onItemClick(View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.eqV)) {
            double f = ((RTKState)object0).getBaseStationLocation().getLatitude();
            double f1 = ((RTKState)object0).getBaseStationLocation().getLongitude();
            float f2 = ((float)Math.round(((RTKState)object0).getBaseStationAltitude() * 1000.0f)) / 1000.0f;
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, this.esc.getLatitude(), this.esc.getLongitude(), this.esc.getAltitude())) {
                this.esc.setLatitude(f);
                this.esc.setLongitude(f1);
                this.esc.setAltitude(f2);
                this.esa.notifyDataSetChanged();
                this.aMg();
            }
        }
    }
}

