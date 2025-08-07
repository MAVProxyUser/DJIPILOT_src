package dji.ui.model.widget;

import dji.common.camera.SettingsDefinitions.CameraType;
import dji.ui.R.id;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.ViewAppearance;

public class ExposureSettingAppearances extends BaseWidgetAppearances {
    private CameraType jgb;
    private final ViewAppearance mLU;
    private final ViewAppearance mNs;
    private Appearance[] mNt;
    private Appearance[] mNu;

    public CameraType cWo() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
        return this.mLU;
    }

    private void init() {
        this.mNt = new Appearance[]{new ViewAppearance(487, 1250, 0x9F, 30, id.widget_camera_exposure_mode), new ViewAppearance(462, 0x507, 0xD3, 60, id.widget_camera_iso_setting), new ViewAppearance(462, 0x54C, 0xD3, 60, id.widget_camera_aperture_setting), new ViewAppearance(462, 0x592, 0xD3, 60, id.widget_camera_shutter_setting), new ViewAppearance(462, 0x5D7, 0xD3, 0x40, id.widget_camera_ev_setting), this.mNs};
        this.mNu = new Appearance[]{new ViewAppearance(487, 1250, 0x9F, 30, id.widget_camera_exposure_mode), new ViewAppearance(462, 0x511, 0xD3, 80, id.widget_camera_iso_setting), new ViewAppearance(462, 0x574, 0xD3, 80, id.widget_camera_shutter_setting), new ViewAppearance(462, 0x5D7, 0xD3, 84, id.widget_camera_ev_setting), this.mNs};
    }

    public void setCameraType(CameraType settingsDefinitions$CameraType0) {
    }
}

