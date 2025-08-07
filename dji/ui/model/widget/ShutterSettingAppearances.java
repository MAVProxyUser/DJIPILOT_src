package dji.ui.model.widget;

import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class ShutterSettingAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mPl;
    private static final ViewAppearance mPm;
    private static final ViewAppearance mPn;
    private static final ViewAppearance mPo;

    static {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
        return ShutterSettingAppearances.mLY;
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
        return ShutterSettingAppearances.mLU;
    }
}

