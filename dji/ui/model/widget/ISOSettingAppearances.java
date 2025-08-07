package dji.ui.model.widget;

import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class ISOSettingAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mNI;
    private static final ViewAppearance mNJ;

    static {
        ISOSettingAppearances.mLU = new ViewAppearance(0, 0, 0xD3, 60, layout.widget_iso_setting);
        ISOSettingAppearances.mNI = new TextAppearance(8, 0, 16, 10, id.textview_iso_title, "ISO", "Roboto-Regular");
        ISOSettingAppearances.mNJ = new ViewAppearance(0, 14, 0xD3, 46, id.seekbar_layout);
        ISOSettingAppearances.mLY = new Appearance[]{ISOSettingAppearances.mNJ, ISOSettingAppearances.mNI};
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
        return ISOSettingAppearances.mLU;
    }
}

