package dji.ui.model.widget;

import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.ImageAppearance;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class WifiSignalWidgetAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final ImageAppearance mND;
    private static final TextAppearance mQo;

    static {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
        return WifiSignalWidgetAppearances.mLU;
    }
}

