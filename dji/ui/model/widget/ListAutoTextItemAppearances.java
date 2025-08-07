package dji.ui.model.widget;

import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class ListAutoTextItemAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mMK;
    private static final ViewAppearance mML;

    static {
        ListAutoTextItemAppearances.mLU = new ViewAppearance(594, 0xFFFFFF1E, 0xD4, 42, layout.list_item_view);
        ListAutoTextItemAppearances.mMK = new TextAppearance(604, 0xFFFFFF1E, 200, 42, id.list_item_title, "Reset Camera Settings", "Roboto-Regular");
        ListAutoTextItemAppearances.mML = new ViewAppearance(594, 0xFFFFFF47, 0xD4, 1, id.list_item_divider);
        ListAutoTextItemAppearances.mLY = new Appearance[]{ListAutoTextItemAppearances.mMK, ListAutoTextItemAppearances.mML};
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
    }
}

