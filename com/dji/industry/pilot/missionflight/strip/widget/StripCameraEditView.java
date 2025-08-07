package com.dji.industry.pilot.missionflight.strip.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class StripCameraEditView extends ConstraintLayout implements MissionChangeObserver {
    public interface StripCameraEditViewListener {
        void Wwwwwwwwwwwwww(MappingCameraModel arg1);

        void Wwwwwwwwwwwwwww(MappingCameraModel arg1);

        void onBack();
    }

    private static final String TAG;
    private MappingCameraModel fIk;
    private List fIl;
    private MappingCameraModel fIm;
    StripSettingManager fJX;
    private StripCameraEditViewListener fLd;
    ImageView mActionBackImg;
    StripCameraEditorCell mFocalLength;
    StripCameraEditorCell mImageHeight;
    StripCameraEditorCell mImageWidth;
    StripCameraEditorCell mNameEditor;
    StripCameraEditorCell mSensorHeight;
    StripCameraEditorCell mSensorWidth;
    StripCameraEditorCell mShotInterval;

    public StripCameraEditView(Context context0) {
    }

    public StripCameraEditView(Context context0, AttributeSet attributeSet0) {
    }

    public StripCameraEditView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ED() {
    }

    private void Illlll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illlllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.bqP();
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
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

    public void Wwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        this.fIm = mappingCameraModel0 == null ? null : mappingCameraModel0.abf();
        this.fIk = mappingCameraModel0;
        this.ED();
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditView stripCameraEditView0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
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
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    public void ap(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ay(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqO() {

        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.1 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.1(StripCameraEditView stripCameraEditView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.2 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.2(StripCameraEditView stripCameraEditView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.3 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.3(StripCameraEditView stripCameraEditView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.4 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.4(StripCameraEditView stripCameraEditView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.5 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.5(StripCameraEditView stripCameraEditView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
                StripCameraEditView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fLe).setImageWidth(v);
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.6 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.6(StripCameraEditView stripCameraEditView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
                StripCameraEditView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fLe).setImageHeight(v);
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }


        class com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.7 implements OnValueChangedListener {
            final StripCameraEditView fLe;

            com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditView.7() {
                StripCameraEditView.this = stripCameraEditView0;
                super();
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.strip.widget.StripCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraEditorCell stripCameraEditorCell0, String s) {
            }
        }

    }

    private void bqP() {
        this.clearFocus();
        if(this.jW(this.fIk.getName())) {
            StripCameraEditViewListener stripCameraEditView$StripCameraEditViewListener0 = this.fLd;
            if(stripCameraEditView$StripCameraEditViewListener0 != null) {
                stripCameraEditView$StripCameraEditViewListener0.Wwwwwwwwwwwwww(this.fIk);
            }
        }
    }

    public void bqQ() {
    }

    private void initialize() {
    }

    private boolean jW(String s) {
    }

    public static void lambda$csKWfcdE71Zs751Fisks4r-M8Hg(StripCameraEditView stripCameraEditView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        stripCameraEditView0.Illllll(materialDialog0, dialogAction0);
    }

    public static void lambda$h9bwfU6zAYfxebgBq3eTALYDnbg(StripCameraEditView stripCameraEditView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$wCx-m-obYEePSoW3LmKFgupvDus(StripCameraEditView stripCameraEditView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    private void onBack() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    public void onClick(View view0) {
    }

    private void onDelete() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onHide() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    private void qE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setCameraEditViewListener(StripCameraEditViewListener stripCameraEditView$StripCameraEditViewListener0) {
    }
}

