package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.rtk.item.RtkKeyValueWidget;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.util.LocationUtils;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataCenterRTKPushBaseStationStatus.BaseStationLocationState;
import java.util.Locale;

public class RtkAdvancedGpsModifyFragment extends MenuFragment implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ResultViewStatus extends Enum {
        public static final enum ResultViewStatus erA;
        private static final ResultViewStatus[] erB;
        public static final enum ResultViewStatus erw;
        public static final enum ResultViewStatus erx;
        public static final enum ResultViewStatus ery;
        public static final enum ResultViewStatus erz;

        static {
        }

        private ResultViewStatus(String s, int v) {
            super(s, v);
        }

        public static ResultViewStatus valueOf(String s) {
        }

        public static ResultViewStatus[] values() {
            return (ResultViewStatus[])ResultViewStatus.erB.clone();
        }
    }

    private KeyPresenter drg;
    Unbinder dxm;
    private DJIKey eqV;
    private boolean erm;
    private DJIKey ern;
    private DJIKey ero;
    private DJIKey erp;
    private LocationCoordinate3D erq;
    private BaseStationLocationState err;
    private LocationCoordinate3D ers;
    private static final float ert;
    public static final double eru;
    RtkKeyValueWidget mAltitudeKv;
    RtkKeyValueWidget mBsAttitude;
    RtkKeyValueWidget mBsLat;
    RtkKeyValueWidget mBsLng;
    Button mCancelBtn;
    TextView mDistanceView;
    LinearLayout mInputInfoLy;
    RtkKeyValueWidget mLatKv;
    RtkKeyValueWidget mLngKv;
    TextView mResultView;
    Button mSureBtn;

    private void Cccc(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0, double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) throws Exception {
        this.erq = locationCoordinate3D0;
        LogUtil.saveLog("RTKSettings", "fetch mRtkBsLocKey: res =" + this.erq.toString());
        this.aLW();
    }

    private double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0) {
        if((LocationUtils.checkValidGPSCoordinate(locationCoordinate3D0.getLatitude(), locationCoordinate3D0.getLongitude())) && (LocationUtils.checkValidGPSCoordinate(this.erq.getLatitude(), this.erq.getLongitude())) && this.erq.getLongitude() > 0.0 && this.erq.getLatitude() > 0.0) {
            double f = LocationUtils.gps2m(locationCoordinate3D0.getLatitude(), locationCoordinate3D0.getLongitude(), locationCoordinate3D0.getAltitude(), this.erq.getLatitude(), this.erq.getLongitude(), this.erq.getAltitude());
            LogUtil.saveLog("RTKSettings", "calc distance:  input=" + locationCoordinate3D0.toString() + ", base=" + this.erq.toString() + ", distance=" + f);
            return f;
        }
        LogUtil.saveLog("RTKSettings", "calc distance:  input=" + locationCoordinate3D0.toString() + ", base=" + this.erq.toString() + ", distance=" + -1.0 + ", error");
        return -1.0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0, double f, double f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultViewStatus rtkAdvancedGpsModifyFragment$ResultViewStatus0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultViewStatus rtkAdvancedGpsModifyFragment$ResultViewStatus0, double f) {
        int v2;
        String s;
        int v = com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkAdvancedGpsModifyFragment.1.erv[rtkAdvancedGpsModifyFragment$ResultViewStatus0.ordinal()];
        if(v == 1) {
            s = AndUtil.iY(0x7F111CBB);  // string:st_set_rtk_bs_loc_success "Saved successfully. Restart aircraft"
            v2 = AndUtil.jb(0x7F060145);  // color:green
        }
        else {
            int v1 = 0x7F0602E8;  // color:red
            switch(v) {
                case 2: {
                    if(!(f >= 0.0)) {
                        s = "";
                        v2 = 0;
                        break;
                    }
                    s = f > 50.0 ? AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111CBA, new Object[]{String.format(Locale.US, "%.3f", f)}) : AndUtil.iY(0x7F111CB9);  // string:st_set_rtk_bs_loc_failed_large_distance "Saving failed. Input coordinate 
                                                                                                                                                                   // %s m away from current coordinate (Limit: 50 m)."
                    v2 = AndUtil.jb(0x7F0602E8);  // color:red
                    break;
                }
                case 3: {
                    s = AndUtil.iY(0x7F111CBC);  // string:st_set_rtk_bs_reset_loc_success "Reset successfully. Restart aircraft"
                    v2 = AndUtil.jb(0x7F060145);  // color:green
                    break;
                }
                case 4: {
                    s = AndUtil.iY(0x7F111CB4);  // string:st_reset_rtk_bs_loc_failed "Reset failed"
                    v2 = AndUtil.jb(0x7F0602E8);  // color:red
                    break;
                }
                case 5: {
                    if((f >= 0.0)) {
                        s = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111CB1, new Object[]{String.format(Locale.US, "%.3f", f)});  // string:st_current_rtk_distance "Relative Distance %s m"
                        if(f <= 50.0) {
                            v1 = 0x7F060389;  // color:white
                        }
                        v2 = AndUtil.jb(v1);
                        break;
                    }
                    s = "";
                    v2 = 0;
                    break;
                }
                default: {
                    s = "";
                    v2 = 0;
                    break;
                }
            }
        }
        if(!TextUtils.isEmpty(s) && v2 != 0) {
            this.aMc().setText(s);
            this.aMc().setTextColor(v2);
            this.aMc().setVisibility(0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkKeyValueWidget rtkKeyValueWidget0, double f, double f1) {
        this.aLY();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, Boolean boolean0) throws Exception {
    }

    private void aLU() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.erp, new Object[0]).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.RtkAdvancedGpsModifyFragment.Q1BfPHpgAk8927lOCWMg8_kPkNU(this)));
    }

    private void aLW() {
        this.ers = new LocationCoordinate3D(this.erq.getLatitude(), this.erq.getLongitude(), this.erq.getAltitude());
        this.aMa();
        this.aLZ();
    }

    public void aLX() {
    }

    private void aLY() {
    }

    private void aLZ() {
    }

    private void aMa() {
    }

    private LocationCoordinate3D aMb() {
    }

    private TextView aMc() {
    }

    private void asD() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    public void fK(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {
    }

    public static void lambda$79lymrsQ2Vx-nlCRlhdMReciHSM(RtkAdvancedGpsModifyFragment rtkAdvancedGpsModifyFragment0, RtkKeyValueWidget rtkKeyValueWidget0, double f, double f1) {
    }

    public static void lambda$960DgutDI49xccBuAA1hWhs84-Y(RtkAdvancedGpsModifyFragment rtkAdvancedGpsModifyFragment0, LocationCoordinate3D locationCoordinate3D0, Boolean boolean0) {
    }

    public static void lambda$IW41p38_H1B6UkrD_u76CCBnSnQ(RtkAdvancedGpsModifyFragment rtkAdvancedGpsModifyFragment0, RtkKeyValueWidget rtkKeyValueWidget0, double f, double f1) {
    }

    public static void lambda$LG4FlrdtnVjuJZCcx_3VgGlhvV4(RtkAdvancedGpsModifyFragment rtkAdvancedGpsModifyFragment0, RtkKeyValueWidget rtkKeyValueWidget0, double f, double f1) {
    }

    public static void lambda$Q1BfPHpgAk8927lOCWMg8_kPkNU(RtkAdvancedGpsModifyFragment rtkAdvancedGpsModifyFragment0, Boolean boolean0) {
        rtkAdvancedGpsModifyFragment0.Cccc(boolean0);
    }

    public static void lambda$fQXATa85LKBcTIzBQrPKrON0eOE(RtkAdvancedGpsModifyFragment rtkAdvancedGpsModifyFragment0, LocationCoordinate3D locationCoordinate3D0) {
    }

    @OnClick({0x7F0A0E6C, 0x7F0A0E73})  // id:st_rtk_cancel_btn
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A0E6C: {  // id:st_rtk_cancel_btn
                if(this.erm) {
                    this.fK(false);
                    this.aLZ();
                    return;
                }
                this.fK(true);
                this.ers = this.aMb();
                return;
            }
            case 0x7F0A0E73: {  // id:st_rtk_sure_btn
                break;
            }
            default: {
                return;
            }
        }
        if(this.erm) {
            this.aLX();
            return;
        }
        this.aLU();
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.asD();
        this.initView();
        this.dxm = ButterKnife.bind(this, this.ceR);
        return this.ceR;
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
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

    class com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkAdvancedGpsModifyFragment.1 {
        static final int[] erv;

        static {
        }
    }

}

