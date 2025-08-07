package com.dji.industry.pilot.flightbase.checklist.imu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.common.flightcontroller.imu.CalibrationState;
import dji.common.flightcontroller.imu.IMUState;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class ImuCalView extends LinearLayout implements KeyView {
    public interface OnImuCalListener {
        void nb(int arg1);
    }

    private static final String TAG;
    private Model dqS;
    private KeyPresenter dtQ;
    private DJIKey dtR;
    private DJIKey dtS;
    private DJIKey dtU;
    private final LinearLayout[] dvj;
    private final TextView[] dvk;
    private int[] dvl;
    private List dvm;
    private int[] dvn;
    private DJIKey dvo;
    private DJIKey dvp;
    private DJIKey dvq;
    private OnImuCalListener dvr;
    private IMUState dvs;
    IconicsImageView mCloseImg;
    private final CompositeDisposable mCompositeDisposable;
    TextView mPrepareStartTv;
    ImageView mProcessAirImg;
    LinearLayout mProcessLy;
    LinearLayout mProcessPageLy;
    TextView mProcessPageTv;
    TextView mProcessTv;
    ProgressBar mProecessPgb;
    TextView mStatusDescTv;
    ImageView mStatusImg;
    LinearLayout mStatusLy;
    TextView mStatusOptTv;
    TextView mStatusRestartTv;

    static {
    }

    public ImuCalView(Context context0) {
    }

    public ImuCalView(Context context0, AttributeSet attributeSet0) {
    }

    public ImuCalView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllllllllllllllll(Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.asQ();
        }
    }

    private void Wwwwwwwwwwwww(int[] arr_v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) {
        if(this.dvs == null || this.dvs.getCalibrationState() != iMUState0.getCalibrationState()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iMUState0);
        }
        if(iMUState0.getCalibrationState() == CalibrationState.CALIBRATING) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iMUState0);
            this.jr(iMUState0.getCalibrationProgress());
        }
        else if(iMUState0.getCalibrationState() == CalibrationState.FAILED) {
            this.mStatusDescTv.setText("IMU Calibration Failed. Please retry.");
        }
        else if(iMUState0.getCalibrationState() == CalibrationState.SUCCESSFUL) {
            this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dvp, Integer.class).subscribeOn(Schedulers.ekK()).subscribe();
        }
        this.dvs = iMUState0;
    }

    private void amQ() {
    }

    private boolean asL() {
    }

    private void asM() {
    }

    private void asN() {
    }

    private void asO() {
    }

    private void asP() {
    }

    private void asQ() {
    }

    private int getReadyResId() {
        LogUtil.d(("mMode=" + this.dqS), new Object[0]);
        if(ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkkk(this.dqS)) {
            return 0x7F0808E6;  // drawable:setting_ui_kumquat_imucali_ready
        }
        if(this.dqS == Model.N3) {
            return 0x7F0808AE;  // drawable:setting_ui_imu_ready_n3
        }
        if(this.dqS == Model.MATRICE_600) {
            return 0x7F0808AC;  // drawable:setting_ui_imu_ready_m600
        }
        if(this.dqS == Model.MATRICE_600_PRO) {
            return 0x7F0808AD;  // drawable:setting_ui_imu_ready_m600_pro
        }
        if(this.dqS == Model.INSPIRE_2) {
            return 0x7F0808A9;  // drawable:setting_ui_imu_ready_in2
        }
        if(!ProductTypeUtils.Wwwwwwwwwwww(this.dqS) && !ProductTypeUtils.Wwwwwwwwwwwww(this.dqS)) {
            if(ProductTypeUtils.Wwwwwwwwww(this.dqS)) {
                return 0x7F0808B0;  // drawable:setting_ui_imu_ready_pm420
            }
            if(ProductTypeUtils.Wwwwwwwww(this.dqS)) {
                return 0x7F0808AB;  // drawable:setting_ui_imu_ready_m300
            }
            if(this.dqS == Model.MAVIC_2_ENTERPRISE) {
                return 0x7F0808C7;  // drawable:setting_ui_imucali_ready_wm245
            }
            if(this.dqS == Model.MAVIC_2_ENTERPRISE_DUAL) {
                return 0x7F0808C8;  // drawable:setting_ui_imucali_ready_wm246
            }
            if(this.dqS == Model.PHANTOM_4_PRO_V2) {
                return 0x7F0808AF;  // drawable:setting_ui_imu_ready_p4s
            }
            if(this.dqS == Model.MAVIC_2_ENTERPRISE_ADVANCED) {
                return 0x7F0808C9;  // drawable:setting_ui_imucali_ready_wm247
            }
            return ProductTypeUtils.Wwwwwww(this.dqS) ? 0x7F0808C7 : 0x7F0808A8;  // drawable:setting_ui_imucali_ready_wm245
        }
        return 0x7F0808AA;  // drawable:setting_ui_imu_ready_m210
    }

    private void initialize() {
    }

    private void jr(int v) {
    }

    private int mX(int v) {
    }

    private void mY(int v) {
    }

    private int mZ(int v) {
        if(ProductTypeUtils.Kkkkkkkkkkkkkkkkkkkkkk(this.dqS)) {
            return v < 0 || v >= IImuResources.duQ.length ? 0 : IImuResources.duQ[v];
        }
        if(this.dqS == Model.N3) {
            return v < 0 || v >= IImuResources.duR.length ? 0 : IImuResources.duR[v];
        }
        if(this.dqS == Model.MATRICE_600) {
            return v < 0 || v >= IImuResources.duS.length ? 0 : IImuResources.duS[v];
        }
        if(this.dqS == Model.MATRICE_600_PRO) {
            return v < 0 || v >= IImuResources.duT.length ? 0 : IImuResources.duT[v];
        }
        if(this.dqS == Model.INSPIRE_2) {
            return v < 0 || v >= IImuResources.duU.length ? 0 : IImuResources.duU[v];
        }
        if(ProductTypeUtils.Wwwwwwwww(this.dqS)) {
            return v < 0 || v >= IImuResources.duW.length ? 0 : IImuResources.duW[v];
        }
        if(ProductTypeUtils.Wwwwwwww(this.dqS)) {
            return v < 0 || v >= IImuResources.duV.length ? 0 : IImuResources.duV[v];
        }
        if(this.dqS == Model.MAVIC_2_ENTERPRISE) {
            return v < 0 || v >= IImuResources.duX.length ? 0 : IImuResources.duX[v];
        }
        if(this.dqS == Model.MAVIC_2_ENTERPRISE_DUAL) {
            return v < 0 || v >= IImuResources.duY.length ? 0 : IImuResources.duY[v];
        }
        if(ProductTypeUtils.Wwwwwww(this.dqS)) {
            return v < 0 || v >= IImuResources.duX.length ? 0 : IImuResources.duX[v];
        }
        if(this.dqS == Model.PHANTOM_4_PRO_V2) {
            return v < 0 || v >= IImuResources.duP.length ? 0 : IImuResources.duP[v];
        }
        int[] arr_v = this.dqS == Model.MAVIC_2_ENTERPRISE_ADVANCED ? IImuResources.duZ : IImuResources.duO;
        return v < 0 || v >= arr_v.length ? 0 : arr_v[v];
    }

    private void na(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A05E0, 0x7F0A05EA, 0x7F0A05ED, 0x7F0A05EE})  // id:imu_cal_close_img
    public void onClick(View view0) {
        int v = view0.getId();
        if(v == 0x7F0A05EA) {  // id:imu_cal_start_tv
            this.asM();
            return;
        }
        switch(v) {
            case 0x7F0A05E0: {  // id:imu_cal_close_img
                this.na(0);
                return;
            }
            case 0x7F0A05ED: {  // id:imu_cal_status_opt_tv
                if(this.dvs != null && this.dvs.getCalibrationState() == CalibrationState.FAILED) {
                    this.asM();
                    return;
                }
                this.na(0);
                return;
            }
            case 0x7F0A05EE: {  // id:imu_cal_status_restart_tv
                break;
            }
            default: {
                return;
            }
        }
        if(this.dqS == Model.Spark) {
            this.na(0);
            return;
        }
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dvo, new Object[0]).subscribe();
        this.na(0);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setOnImuCalListener(OnImuCalListener imuCalView$OnImuCalListener0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

