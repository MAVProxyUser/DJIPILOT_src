package dji.ui.model.widget;

import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class ListSectionItemAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mMK;
    private static final ViewAppearance mML;

    static {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
        return ListSectionItemAppearances.mLY;
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
        return ListSectionItemAppearances.mLU;
    }
}

