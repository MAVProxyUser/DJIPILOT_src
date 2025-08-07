package dji.ui.model.widget;

import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class ListTipsItemAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mMK;
    private static final ViewAppearance mML;

    static {
        ListTipsItemAppearances.mLU = new ViewAppearance(594, 0xFFFFFF1E, 0xD4, 36, layout.list_item_view);
        ListTipsItemAppearances.mMK = new TextAppearance(604, 0xFFFFFF26, 0xD4, 36, id.list_item_title, "剔除天空区域(33%)", "Roboto-Regular");
        ListTipsItemAppearances.mML = new ViewAppearance(594, 0xFFFFFF3B, 0xD4, 1, id.list_item_divider);
        ListTipsItemAppearances.mLY = new Appearance[]{ListTipsItemAppearances.mMK};
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
    }
}

