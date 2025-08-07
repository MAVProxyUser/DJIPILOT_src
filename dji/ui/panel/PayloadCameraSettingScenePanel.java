package dji.ui.panel;

import dji.ui.model.base.ViewAppearance;
import dji.ui.model.widget.AdvancedSettingAppearances;

public class PayloadCameraSettingScenePanel extends AdvancedSettingAppearances {
    private static final ViewAppearance mLU;

    static {
    }

    @Override  // dji.ui.model.widget.AdvancedSettingAppearances
    public ViewAppearance ebz() {
        return PayloadCameraSettingScenePanel.mLU;
    }
}

