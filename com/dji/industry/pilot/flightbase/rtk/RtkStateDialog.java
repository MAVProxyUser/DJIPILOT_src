package com.dji.industry.pilot.flightbase.rtk;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.domain.event.AircraftLocationEvent;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dji.common.flightcontroller.RTKState;
import dji.common.flightcontroller.ReceiverInfo;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class RtkStateDialog extends BaseDialog implements CompoundButton.OnCheckedChangeListener, KeyView {
    private DJIKey dKJ;
    FlightControllerRepository dKK;
    private boolean dKL;
    private static RtkStateDialog dKM;
    private KeyPresenter drg;
    private View dtP;
    TextView mAntannaAngle;
    TextView mBaseStationHeight;
    TextView mBaseStationLat;
    TextView mBaseStationLng;
    private CompositeDisposable mCompositeDisposable;
    TextView mConfirmBtn;
    ScrollView mContentSv;
    private Context mContext;
    ImageView mDirectionStatusImg;
    TextView mGPSNumAntennaM;
    TextView mGPSNumAntennaS;
    TextView mGPSNumBaseStation;
    ImageView mLocationStatusImg;
    TextView mNorthNumAntennaM;
    TextView mNorthNumAntennaS;
    TextView mNorthNumBaseStation;
    TextView mPilotHeight;
    TextView mPilotLat;
    TextView mPilotLng;
    LinearLayout mRtkDesc;
    ToggleButton mRtkOpenSwitch;
    TextView mSystemSatelliteTitle;

    public RtkStateDialog(Context context0) {
    }

    public RtkStateDialog(Context context0, int v) {
        super(context0, v);
        this.dKJ = FlightControllerKey.createRTKKey("RTKEnabled");
        this.initialize(context0);
        this.azH();
    }

    public RtkStateDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        super(context0, z, dialogInterface$OnCancelListener0);
        this.dKJ = FlightControllerKey.createRTKKey("RTKEnabled");
        this.initialize(context0);
        this.azH();
    }

    public static void Ooooo(Context context0) {
        if(RtkStateDialog.dKM == null) {
            RtkStateDialog.dKM = new RtkStateDialog(context0);
            RtkStateDialog.dKM.show();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKState rTKState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, ReceiverInfo receiverInfo0) {
        if(receiverInfo0.isConstellationSupported()) {
            textView0.setText("" + receiverInfo0.getSatelliteCount());
            return;
        }
        textView0.setText(this.azI());
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkStateDialog rtkStateDialog0, RTKState rTKState0) {
        rtkStateDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKState0);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKState rTKState0) {
    }

    private void azH() {
        DaggerRtkStateDialogComponent.azF().Wwwwwwwwwwwwwwww(((AppActivity)this.mContext).getAppComponent()).azG().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private String azI() {
    }

    private void azJ() {

        class com.dji.industry.pilot.flightbase.rtk.RtkStateDialog.1 implements Consumer {
            final RtkStateDialog dKN;

            com.dji.industry.pilot.flightbase.rtk.RtkStateDialog.1(RtkStateDialog rtkStateDialog0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKState rTKState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private FlightControllerDataRepository azK() {
    }

    private void dX(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
    }

    private String getString(int v) {
    }

    private void initialize(Context context0) {
    }

    public void onAircraftLocationEvent(AircraftLocationEvent aircraftLocationEvent0) {
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void onStart() {
    }

    @Override  // android.app.Dialog
    protected void onStop() {
    }

    private void setRtkSwitch(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

