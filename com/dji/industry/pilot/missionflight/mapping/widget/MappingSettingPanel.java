package com.dji.industry.pilot.missionflight.mapping.widget;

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
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.mapkit.core.models.DJILatLng;
import com.hwangjr.rxbus.RxBus;
import java.util.ArrayList;
import java.util.List;

public class MappingSettingPanel extends LinearLayout implements MissionChangeObserver {
    public interface CloseSettingPanelListener {
        void onCloseSettingPanel();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SettingPanelType extends Enum {
        public static final enum SettingPanelType fJc;
        public static final enum SettingPanelType fJd;
        public static final enum SettingPanelType fJe;
        public static final enum SettingPanelType fJf;
        private static final SettingPanelType[] fJg;

        static {
        }

        private SettingPanelType(String s, int v) {
        }

        public static SettingPanelType valueOf(String s) {
        }

        public static SettingPanelType[] values() {
            return (SettingPanelType[])SettingPanelType.fJg.clone();
        }
    }

    private static final String TAG;
    private GestureDetector dDe;
    MappingSettingManager fFU;
    public static final int fIS;
    public static final int fIT;
    private static final int fIU;
    private static final int fIV;
    private CloseSettingPanelListener fIW;
    private List fIX;
    private final List fIY;
    private MappingCameraModel fIZ;
    View mEditNameBtn;
    MappingAdvancedSettingsView mMappingAdvancedSettingsView;
    MappingBasicSettingsView mMappingBasicSettingsView;
    MappingCameraEditView mMappingCameraEditView;
    MappingCameraListView mMappingCameraListView;
    EditText mMissionNameEdit;
    private TextWatcher rx;

    public MappingSettingPanel(Context context0) {
    }

    public MappingSettingPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MappingSettingPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    private void Wwwwwww(View view0, boolean z) {
        if(!z) {
            this.bra();
            this.bqY();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static CloseSettingPanelListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
        return mappingSettingPanel0.fIW;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType mappingSettingPanel$SettingPanelType0) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0, MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType mappingSettingPanel$SettingPanelType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType mappingSettingPanel$SettingPanelType0, MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingPanelType mappingSettingPanel$SettingPanelType0, SettingPanelType mappingSettingPanel$SettingPanelType1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0, SettingPanelType mappingSettingPanel$SettingPanelType0, MappingCameraModel mappingCameraModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingPanel mappingSettingPanel0, SettingPanelType mappingSettingPanel$SettingPanelType0, SettingPanelType mappingSettingPanel$SettingPanelType1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ah(List list0) {
    }

    private void akK() {
    }

    private String aq(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqU() {
    }

    private MappingCameraModel bqV() {
    }

    public void bqW() {
        this.mMissionNameEdit.setSelection(this.mMissionNameEdit.getText().length());
        this.mMissionNameEdit.requestFocus();
        this.bqX();
    }

    private void bqX() {
    }

    public void bqY() {
    }

    private void bqZ() {
    }

    private void bra() {
        String s = this.mMissionNameEdit.getText().toString();
        this.fFU.jS(s);
    }

    private void brb() {

        class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.5 extends GestureDetector.SimpleOnGestureListener {
            final MappingSettingPanel fJa;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.5(MappingSettingPanel mappingSettingPanel0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }
        }

    }

    private void brc() {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        this.dDe.onTouchEvent(motionEvent0);
        return super.dispatchTouchEvent(motionEvent0);
    }

    public void editMissionName() {
    }

    private List getCameraNameList() {
        List list0 = new ArrayList();
        for(Object object0: this.fIY) {
            list0.add(((MappingCameraModel)object0).getName());
        }
        return list0;
    }

    private void initListener() {

        class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.1 implements MappingBasicSettingsViewListener {
            final MappingSettingPanel fJa;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.1(MappingSettingPanel mappingSettingPanel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingBasicSettingsView$MappingBasicSettingsViewListener
            public void bqM() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingBasicSettingsView$MappingBasicSettingsViewListener
            public void bqN() {
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.2 implements MappingCameraListViewListener {
            final MappingSettingPanel fJa;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.2(MappingSettingPanel mappingSettingPanel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView$MappingCameraListViewListener
            public void bqS() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView$MappingCameraListViewListener
            public void onBack() {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView$MappingCameraListViewListener
            public void onSelect(int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraListView$MappingCameraListViewListener
            public void tf(int v) {
            }
        }


        class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.3 implements MappingCameraEditViewListener {
            final MappingSettingPanel fJa;

            com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.3(MappingSettingPanel mappingSettingPanel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView$MappingCameraEditViewListener
            public void Wwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView$MappingCameraEditViewListener
            public void Wwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditView$MappingCameraEditViewListener
            public void onBack() {
            }
        }

    }

    private void initialize() {
    }

    public static void lambda$1VLCm8_TMXCK9brRQkHXzgZgFs8(MappingSettingPanel mappingSettingPanel0, View view0, boolean z) {
        mappingSettingPanel0.Wwwwwww(view0, z);
    }

    public static void lambda$Epv1ccxsEA3_GmUJPbxA0_M8wSM(MappingSettingPanel mappingSettingPanel0) {
    }

    public static boolean lambda$Xw6k0RvYpMhnpaxLdsUQTPx-xi4(MappingSettingPanel mappingSettingPanel0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        RxBus.aWN().unregister(this);
        this.bqY();
        EditText editText0 = this.mMissionNameEdit;
        if(editText0 != null) {
            editText0.setOnEditorActionListener(null);
            this.mMissionNameEdit.setOnFocusChangeListener(null);
            this.mMissionNameEdit.removeTextChangedListener(this.rx);
        }
        MappingSettingManager mappingSettingManager0 = this.fFU;
        if(mappingSettingManager0 != null) {
            mappingSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onMappingMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setCloseSettingPanelListener(CloseSettingPanelListener mappingSettingPanel$CloseSettingPanelListener0) {
    }

    class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.4 implements TextWatcher {
        final MappingSettingPanel fJa;

        com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.4(MappingSettingPanel mappingSettingPanel0) {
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


    class com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel.6 {
        static final int[] fJb;

        static {
        }
    }

}

