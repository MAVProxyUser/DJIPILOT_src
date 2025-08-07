package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class MappingCameraEditView extends ConstraintLayout implements MissionChangeObserver {
    public interface MappingCameraEditViewListener {
        void Wwwwwwwwwwwwww(MappingCameraModel arg1);

        void Wwwwwwwwwwwwwww(MappingCameraModel arg1);

        void onBack();
    }

    private static final String TAG;
    MappingSettingManager fFU;
    private MappingCameraEditViewListener fIj;
    private MappingCameraModel fIk;
    private List fIl;
    private MappingCameraModel fIm;
    ImageView mActionBackImg;
    MappingCameraEditorCell mFocalLength;
    MappingCameraEditorCell mImageHeight;
    MappingCameraEditorCell mImageWidth;
    MappingCameraEditorCell mNameEditor;
    MappingCameraEditorCell mSensorHeight;
    MappingCameraEditorCell mSensorWidth;
    MappingCameraEditorCell mShotInterval;

    public MappingCameraEditView(Context context0) {
    }

    public MappingCameraEditView(Context context0, AttributeSet attributeSet0) {
    }

    public MappingCameraEditView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ED() {
        this.mNameEditor.setText(this.fIk.getName());
        this.mSensorWidth.setValue(this.fIk.abb());
        this.mSensorHeight.setValue(this.fIk.abc());
        this.mFocalLength.setValue(this.fIk.getFocalLength());
        this.mImageHeight.setValue(((float)this.fIk.getImageHeight()));
        this.mImageWidth.setValue(((float)this.fIk.getImageWidth()));
        float f = this.fIk.abd();
        this.mShotInterval.setValue(f);
    }

    private void Illlll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illlllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.bqP();
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    public void Wwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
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

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditView mappingCameraEditView0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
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

    public void ap(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqO() {
        this.mNameEditor.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
        this.mSensorWidth.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
                MappingCameraEditView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fIn).Ooooooo(f);
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
        this.mSensorHeight.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            {
                MappingCameraEditView.this = mappingCameraEditView0;
                super();
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
        this.mFocalLength.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            {
                MappingCameraEditView.this = mappingCameraEditView0;
                super();
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
                MappingCameraEditView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditView.this).Oooooooo(f);
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
        this.mImageWidth.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
        this.mImageHeight.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
                MappingCameraEditView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fIn).setImageHeight(v);
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
        this.mShotInterval.setOnValueChangedListener(new OnValueChangedListener() {
            final MappingCameraEditView fIn;

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, float f) {
                MappingCameraEditView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fIn).Ooooo(f);
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, int v) {
            }

            @Override  // com.dji.industry.pilot.missionflight.mapping.widget.MappingCameraEditorCell$OnValueChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraEditorCell mappingCameraEditorCell0, String s) {
            }
        });
    }

    private void bqP() {
    }

    public void bqQ() {
    }

    private void initialize() {
    }

    private boolean jW(String s) {
    }

    public static void lambda$IfOMh4rDDaFalLonhumzrPveqzw(MappingCameraEditView mappingCameraEditView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$cQ-Y3SPh0OYJawM4XKXtSbZ0N28(MappingCameraEditView mappingCameraEditView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    private void onBack() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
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

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onMappingMissionNameChange(String s) {
    }

    private void qE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setCameraEditViewListener(MappingCameraEditViewListener mappingCameraEditView$MappingCameraEditViewListener0) {
    }
}

