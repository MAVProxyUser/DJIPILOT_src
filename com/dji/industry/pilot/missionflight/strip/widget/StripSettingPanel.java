package com.dji.industry.pilot.missionflight.strip.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.mapkit.core.models.DJILatLng;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import java.util.List;

public class StripSettingPanel extends LinearLayout implements MissionChangeObserver {
    public interface CloseSettingPanelListener {
        void onCloseSettingPanel();
    }

    static enum SettingPanelType {
        BASIC,
        ADVANCED,
        CAMERA_LIST,
        CAMERA_EDIT;

    }

    private static final String TAG;
    private GestureDetector dDe;
    public static final int fIS;
    public static final int fIT;
    private static final int fIU;
    private static final int fIV;
    private List fIX;
    private final List fIY;
    private MappingCameraModel fIZ;
    StripSettingManager fJX;
    private CloseSettingPanelListener fLu;
    View mEditNameBtn;
    EditText mMissionNameEdit;
    StripAdvancedSettingsView mStripAdvancedSettingsView;
    StripBasicSettingsView mStripBasicSettingsView;
    StripCameraEditView mStripCameraEditView;
    StripCameraListView mStripCameraListView;
    private TextWatcher rx;

    public StripSettingPanel(Context context0) {
    }

    public StripSettingPanel(Context context0, AttributeSet attributeSet0) {
    }

    public StripSettingPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    private void Wwwwwww(View view0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static CloseSettingPanelListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0) {
        return stripSettingPanel0.fLu;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0) {
        return stripSettingPanel0.fIZ;
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType stripSettingPanel$SettingPanelType0) {
        switch(stripSettingPanel$SettingPanelType0) {
            case fLy: {
                this.mStripAdvancedSettingsView.setVisibility(8);
                return;
            }
            case fLz: {
                this.mStripCameraListView.setVisibility(8);
                return;
            }
            case fLA: {
                this.mStripCameraEditView.onHide();
                this.mStripCameraEditView.setVisibility(8);
                return;
            }
            default: {
                this.mStripBasicSettingsView.setVisibility(8);
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0, MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType stripSettingPanel$SettingPanelType0) {
        switch(stripSettingPanel$SettingPanelType0) {
            case fLy: {
                this.mStripAdvancedSettingsView.setVisibility(0);
                return;
            }
            case fLz: {
                this.mStripCameraListView.setVisibility(0);
                return;
            }
            case fLA: {
                this.mStripCameraEditView.bqQ();
                this.mStripCameraEditView.setVisibility(0);
                return;
            }
            default: {
                this.mStripBasicSettingsView.setVisibility(0);
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType stripSettingPanel$SettingPanelType0, MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType stripSettingPanel$SettingPanelType0, SettingPanelType stripSettingPanel$SettingPanelType1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0, SettingPanelType stripSettingPanel$SettingPanelType0, MappingCameraModel mappingCameraModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel stripSettingPanel0, SettingPanelType stripSettingPanel$SettingPanelType0, SettingPanelType stripSettingPanel$SettingPanelType1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aC(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aD(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aI(List list0) {
        if(this.mStripCameraListView != null) {
            this.fIY.clear();
            this.fIY.addAll(list0);
            this.bqU();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    private void akK() {
    }

    private String aq(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ay(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqU() {
        StripCameraListView stripCameraListView0 = this.mStripCameraListView;
        int v = this.fIY.indexOf(this.fIZ);
        stripCameraListView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fIY, v);
    }

    public void bqW() {
    }

    private void bqX() {
    }

    public void bqY() {
    }

    private void bqZ() {
    }

    private void bra() {
    }

    private void brb() {

        class com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.5 extends GestureDetector.SimpleOnGestureListener {
            final StripSettingPanel fLv;

            com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.5(StripSettingPanel stripSettingPanel0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                if(((Math.abs(f) > Math.abs(f1))) && ((Math.abs(motionEvent0.getX() - motionEvent1.getX()) > Math.abs(motionEvent0.getY() - motionEvent1.getY()))) && ((motionEvent1.getX() - motionEvent0.getX() > 200.0f)) && StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fLv) != null) {
                    StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fLv).onCloseSettingPanel();
                    return true;
                }
                return super.onFling(motionEvent0, motionEvent1, f, f1);
            }
        }

    }

    private void brc() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType.fLy, SettingPanelType.fLx);
    }

    private MappingCameraModel bsi() {
        String s = this.aq(this.getCameraNameList());
        MappingCameraModel mappingCameraModel0 = new MappingCameraModel();
        mappingCameraModel0.setName(s);
        mappingCameraModel0.Oooooooo(10.0f);
        mappingCameraModel0.Ooooooo(10.0f);
        mappingCameraModel0.Oooooo(10.0f);
        mappingCameraModel0.setImageWidth(3000);
        mappingCameraModel0.setImageHeight(3000);
        mappingCameraModel0.Ooooo(2.5f);
        return mappingCameraModel0;
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        this.dDe.onTouchEvent(motionEvent0);
        return super.dispatchTouchEvent(motionEvent0);
    }

    @OnClick({0x7F0A037C})  // id:edit_name_btn
    public void editMissionName() {
        this.bqW();
    }

    private List getCameraNameList() {
    }

    private void initListener() {

        class com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.1 implements StripBasicSettingsViewListener {
            final StripSettingPanel fLv;

            com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.1(StripSettingPanel stripSettingPanel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripBasicSettingsView$StripBasicSettingsViewListener
            public void bqM() {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripBasicSettingsView$StripBasicSettingsViewListener
            public void bqN() {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.2 implements StripCameraListViewListener {
            final StripSettingPanel fLv;

            com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.2(StripSettingPanel stripSettingPanel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView$StripCameraListViewListener
            public void bqS() {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView$StripCameraListViewListener
            public void onBack() {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView$StripCameraListViewListener
            public void onSelect(int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraListView$StripCameraListViewListener
            public void tf(int v) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.3 implements StripCameraEditViewListener {
            final StripSettingPanel fLv;

            com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.3() {
                StripSettingPanel.this = stripSettingPanel0;
                super();
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView$StripCameraEditViewListener
            public void Wwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView$StripCameraEditViewListener
            public void Wwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
                if(StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this).contains(mappingCameraModel0)) {
                    StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this).remove(mappingCameraModel0);
                }
                StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this);
                StripSettingPanel.this.fJX.Wwwwwwwwww(mappingCameraModel0);
                if(StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this).size() > 0) {
                    if(mappingCameraModel0 != null && (mappingCameraModel0.equals(StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this)))) {
                        StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this, null);
                        StripSettingPanel.this.mStripBasicSettingsView.Wwwwwww(null);
                    }
                    StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this, SettingPanelType.fLA, SettingPanelType.fLz);
                    return;
                }
                StripSettingPanel.this.mStripBasicSettingsView.Wwwwwww(null);
                StripSettingPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingPanel.this, SettingPanelType.fLA, SettingPanelType.fLx);
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView$StripCameraEditViewListener
            public void onBack() {
            }
        }

    }

    private void initialize() {
    }

    public static void lambda$IehSQc5CAzofu4Jvnw7WFSixuC8(StripSettingPanel stripSettingPanel0) {
    }

    public static void lambda$MAFXc1ezXDVQCwlIBbqe02g99yY(StripSettingPanel stripSettingPanel0, View view0, boolean z) {
    }

    public static boolean lambda$PJszWfq00sW4WkMuE_MzbjOuC8g(StripSettingPanel stripSettingPanel0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    @Subscribe(tags = {@Tag("tag_wpm_mission_name_change")}, thread = EventThread.MAIN_THREAD)
    public void onStripMissionNameChange(String s) {
        EditText editText0 = this.mMissionNameEdit;
        if(editText0 != null) {
            editText0.setText(s);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setCloseSettingPanelListener(CloseSettingPanelListener stripSettingPanel$CloseSettingPanelListener0) {
    }

    class com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.4 implements TextWatcher {
        final StripSettingPanel fLv;

        com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel.4(StripSettingPanel stripSettingPanel0) {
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

