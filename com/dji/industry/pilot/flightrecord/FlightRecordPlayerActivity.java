package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.MarqueeTextView;
import com.dji.industry.pandora.uikit.widget.RoundImageView;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.flightbase.map.MapActionBar;
import com.dji.industry.pilot.flightbase.map.location.LocationClient;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegateWrapper.OnMapChangedListener;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.places.DJIPlacesClient;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.fr.parse.logic.FlightRecordInfoModel;
import dji.fr.parse.model.FlightRecordDetailModel;
import dji.midware.data.config.P3.ProductType;
import dji.publics.DJIUI.DJIImageView;
import dji.publics.DJIUI.DJILinearLayout;
import dji.publics.DJIUI.DJIRelativeLayout;
import dji.publics.DJIUI.DJIStateImageView;
import dji.publics.DJIUI.DJIStateTextView;
import dji.publics.DJIUI.DJITextView;
import dji.ui.widget.RemainingFlightTimeWidget;
import java.util.ArrayList;
import java.util.List;

public class FlightRecordPlayerActivity extends AppActivity implements OnMapChangedListener, View {
    static final class StickHolder {
        DJITextView eAe;
        DJITextView eAf;
        DJITextView eAg;
        DJITextView eAh;
        StickCirclePgbView eAi;
        DJIRelativeLayout eAj;
        DJIImageView eAk;
        DJIImageView eAl;
        DJIImageView eAm;
        DJIImageView eAn;
        android.view.View eyR;

        StickHolder() {
            this.eyR = null;
            this.eAe = null;
            this.eAf = null;
            this.eAg = null;
            this.eAh = null;
            this.eAi = null;
            this.eAj = null;
            this.eAk = null;
            this.eAl = null;
            this.eAm = null;
            this.eAn = null;
        }

        void go() {
        }

        void show() {
        }
    }

    private static final int MAX_CHANNEL;
    private static final int MIDDLE_VALUE;
    private static final int MIN_CHANNEL;
    private MapDelegate dFN;
    private float droneYaw;
    private int dyx;
    private int eAa;
    private DJILatLng eAb;
    private DJILatLng eAc;
    private static final int ekT;
    private static final int ekU;
    private static final int ezR;
    private static final int[] ezS;
    Presenter ezT;
    private StickHolder[] ezU;
    private boolean ezV;
    private DJIPlacesClient ezW;
    private boolean ezX;
    private int ezY;
    private int ezZ;
    private float gimbalPitch;
    private float gimbalYaw;
    private boolean isStart;
    DJIRelativeLayout mAircraftLy;
    DJITextView mAttitudeBatteryTv;
    DJITextView mAttitudeDistanceTv;
    DJIStateImageView mAttitudeGpsImg;
    DJIImageView mAttitudeGpsLevelImg;
    DJIRelativeLayout mAttitudeGpsLevelLy;
    DJITextView mAttitudeGpsNumberTv;
    DJITextView mAttitudeHeightTv;
    DJITextView mAttitudeHspeedTv;
    DJITextView mAttitudeModeTv;
    DJITextView mAttitudeVspeedTv;
    DJILinearLayout mBottomPlayly;
    DJILinearLayout mBottomly;
    DJITextView mCameraNameTv;
    IconicsImageView mCloseLy;
    DJIRelativeLayout mFlightRecordStickerLy;
    DJIImageView mFlightrecordJoystickDown;
    DJIImageView mFlightrecordJoystickLeft;
    DJIRelativeLayout mFlightrecordJoystickModeLy;
    DJIImageView mFlightrecordJoystickRight;
    DJIImageView mFlightrecordJoystickUp;
    DJITextView mFpvRcsettingCeleItemBottomTv;
    DJITextView mFpvRcsettingCeleItemLeftTv;
    StickCirclePgbView mFpvRcsettingCeleItemPgb;
    DJITextView mFpvRcsettingCeleItemRightTv;
    DJITextView mFpvRcsettingCeleItemTopTv;
    SeekBar mFpvSeekbar;
    GimbalPitchBar mGimbalPitchWidget;
    DJITextView mGpsTv;
    DJIRelativeLayout mHeadLy;
    DJIRelativeLayout mHeadMaskView;
    DJILinearLayout mInfoLinearLayout;
    DJILinearLayout mInfoLy;
    DJITextView mLastflightValueTv;
    MarqueeTextView mLastlocValueTv;
    DJILinearLayout mLoadingLy;
    DJIStateImageView mLocIv;
    MapActionBar mMapActionBar;
    FrameLayout mMapContainer;
    MarqueeTextView mNameTv;
    IconicsImageView mNextIv;
    DJIStateImageView mPlayerIv;
    RoundImageView mPortraitImg;
    IconicsImageView mPreIv;
    DJIStateImageView mRcIv;
    RemainingFlightTimeWidget mRemainingFlightTimeWidget;
    DJIStateTextView mSpeedTv;
    LinearLayout mTopLy;
    DJILinearLayout mTotalLy;
    DJITextView mTotaldisDescTv;
    DJITextView mTotaldistanceValueTv;
    DJITextView mTotaltimeDescTv;
    DJITextView mTotaltimeValueTv;
    private int speed;

    static {
    }

    private void Kkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
        this.mFpvSeekbar.setProgress(this.mFpvSeekbar.getMax());
        this.ge(true);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0, ((long)flightRecordInfoModel0.jfd), flightRecordInfoModel0.eAG, false);
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(android.view.View view0, MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMappingStyle aircraftMappingStyle0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDetailModel flightRecordDetailModel0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegateWrapper$OnMapChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapDelegate mapDelegate0) {
        this.dFN = mapDelegate0;
        this.ezT.setMap(this.dFN);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, long v, float f, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FlightRecordInfoModel flightRecordInfoModel0, long v1, float f) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDetailModel flightRecordDetailModel0) {
    }

    private void aPR() {
    }

    private void aPS() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void aPT() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void aPU() {
        this.dFN.azu();
    }

    private void aPV() {
    }

    private void aPW() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegateWrapper$OnMapChangedListener
    public void axM() {
        this.dFN.dT(false);
        this.mMapActionBar.setMap(this.dFN);
        this.mMapActionBar.setEraserVisible(false);
        this.mMapActionBar.setLocateVisible(false);
        this.mMapActionBar.setCompassVisible(false);
        Location location0 = LocationClient.getInstance().Illlllllllllllllllllll();
        if(location0 != null) {
            this.dFN.Wwwwwwwwwwwwwwwwwww(new Location2D(location0.getLatitude(), location0.getLongitude()));
        }
        this.dFN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FlightRecordPlayerActivity.Lrl4JKprZgvpubTgYqVAgWVjFF8(this));
        this.ezT.setMap(this.dFN);
        this.ezT.axM();
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void azm() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordPlayerContract$View
    public void gd(boolean z) {
    }

    private void ge(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public static void lambda$Lrl4JKprZgvpubTgYqVAgWVjFF8(FlightRecordPlayerActivity flightRecordPlayerActivity0) {
    }

    public static boolean lambda$cM3hu-JrCWTWWPUTMXKxG9feyl8(android.view.View view0, MotionEvent motionEvent0) {
        return true;
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @OnClick({0x7F0A0B4E, 0x7F0A0B51, 0x7F0A0B4C, 0x7F0A0B50})  // id:recordplayer_player
    public void onClickBottomAction(android.view.View view0) {
        switch(view0.getId()) {
            case 0x7F0A0B4C: {  // id:recordplayer_loc
                if(!this.eAb.isAvailable()) {
                    return;
                }
                this.dFN.Wwwwwwwwwwwwwwwwwww(new Location2D(this.eAb.getLatitude(), this.eAb.getLongitude()));
                return;
            }
            case 0x7F0A0B4E: {  // id:recordplayer_player
                this.ge(false);
                return;
            }
            case 0x7F0A0B50: {  // id:recordplayer_rc
                if(this.mFlightRecordStickerLy.getVisibility() != 0) {
                    this.mFlightRecordStickerLy.animShow();
                    return;
                }
                this.mFlightRecordStickerLy.animGo();
                return;
            }
            case 0x7F0A0B51: {  // id:recordplayer_speed
                this.aPW();
                return;
            }
            default: {
                return;
            }
        }
    }

    public void onClickNavigation(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.flightrecord.FlightRecordPlayerActivity.1 implements SeekBar.OnSeekBarChangeListener {
            final FlightRecordPlayerActivity eAd;

            com.dji.industry.pilot.flightrecord.FlightRecordPlayerActivity.1(FlightRecordPlayerActivity flightRecordPlayerActivity0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
                if(z) {
                    this.eAd.ezT.pO(v);
                }
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onLowMemory() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onStop() {
    }

    private int pg(int v) {
    }

    class com.dji.industry.pilot.flightrecord.FlightRecordPlayerActivity.2 {
        static final int[] ekZ;

        static {
        }
    }

}

