package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.MissionDroneTypeOption;
import dji.common.camera.SettingsDefinitions.CameraType;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;

public class MissionSettingHomeView extends ScrollView {
    public static class DroneInfoChangeEvent {
        private boolean fUP;
        public static final int fXY;
        public static final int fXZ;
        public static final int fYa;
        public static final int fYb;
        public static final int fYc;
        public static final int fYd;
        private WaypointDroneType fYe;
        private boolean fYf;
        private int fYg;
        private CameraType fYh;
        private int fYi;
        private int fYj;
        private int type;

        public static DroneInfoChangeEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDroneType waypointDroneType0) {
        }

        public static DroneInfoChangeEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CameraType settingsDefinitions$CameraType0) {
        }

        public static DroneInfoChangeEvent ab(int v, int v1) {
        }

        public boolean bvl() {
        }

        public int bwA() {
        }

        public CameraType bwB() {
            return this.fYh;
        }

        public WaypointDroneType bww() {
        }

        public boolean bwx() {
        }

        public int bwy() {
        }

        public int bwz() {
            return this.fYi;
        }

        public int getType() {
        }

        public static DroneInfoChangeEvent jW(boolean z) {
        }

        public static DroneInfoChangeEvent jX(boolean z) {
        }

        public static DroneInfoChangeEvent uw(int v) {
            DroneInfoChangeEvent missionSettingHomeView$DroneInfoChangeEvent0 = new DroneInfoChangeEvent();
            missionSettingHomeView$DroneInfoChangeEvent0.type = 2;
            missionSettingHomeView$DroneInfoChangeEvent0.fYg = v;
            return missionSettingHomeView$DroneInfoChangeEvent0;
        }
    }

    SwitcherCell advanceSettingSwitch;
    AdjustableSpinnerCell chooseDroneSpinner;
    TextView droneHeightModeDesc;
    View droneHeightModeView;
    TabGroupWidget droneHeightTabView;
    private static final int fIU;
    private MissionDroneTypeOption fXT;
    private MissionInfoModel fXU;
    private DroneInfoModel fXV;
    private PublishSubject fXW;
    MissionDroneCameraChooseView gimbalSettingView;
    LinearLayout missionDroneHeightModeView;
    LinearLayout missionEditAdvanceSettingView;
    EditText nameText;

    public MissionSettingHomeView(Context context0) {
    }

    public MissionSettingHomeView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionSettingHomeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwww(View view0, boolean z) {
    }

    public void Wwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
        if(this.fXT.getIndex() != v1) {
            this.fXT.setIndex(v1);
            this.fXW.onNext(DroneInfoChangeEvent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointDroneType)this.fXT.getValue())));
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    static PublishSubject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionSettingHomeView missionSettingHomeView0) {
    }

    private static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, int v, int v1, Spanned spanned0, int v2, int v3) {
    }

    private void aa(int v, int v1) {
    }

    private void bwu() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionSettingHomeView.2 implements TextWatcher {
            final MissionSettingHomeView fXX;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionSettingHomeView.2(MissionSettingHomeView missionSettingHomeView0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    public void bwv() {
        this.gimbalSettingView.bvY();
    }

    public Observable getDroneInfoChangeObservable() {
    }

    public static void lambda$3Uwyyz3sg9PNxv3ed1bCZCDADhU(MissionSettingHomeView missionSettingHomeView0, View view0, boolean z) {
    }

    public static void lambda$A2MB86p8caely4lXen2BKU86ukM(MissionSettingHomeView missionSettingHomeView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$YRp7hWWus80iiOaLxIo4zqiKb3s(MissionSettingHomeView missionSettingHomeView0, int v, int v1) {
    }

    public static CharSequence lambda$nq2Rij7Jq1T903yXVjGaA6mduvs(CharSequence charSequence0, int v, int v1, Spanned spanned0, int v2, int v3) {
        return MissionSettingHomeView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, v, v1, spanned0, v2, v3);
    }

    public static boolean lambda$ybDn_lNB375uZ0tivzXt3E4HcM8(MissionSettingHomeView missionSettingHomeView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ScrollView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionSettingHomeView.1 implements CameraChangeListener {
            final MissionSettingHomeView fXX;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionSettingHomeView.1() {
                MissionSettingHomeView.this = missionSettingHomeView0;
                super();
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCameraChooseView$CameraChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CameraType settingsDefinitions$CameraType0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCameraChooseView$CameraChangeListener
            public void Z(int v, int v1) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.MissionDroneCameraChooseView$CameraChangeListener
            public void up(int v) {
            }
        }

    }
}

