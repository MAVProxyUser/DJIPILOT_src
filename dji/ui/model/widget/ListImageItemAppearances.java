package dji.ui.model.widget;

import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class ListImageItemAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mMK;
    private static final ViewAppearance mML;
    private static final ViewAppearance mOk;

    static {
        ListImageItemAppearances.mLU = new ViewAppearance(594, 0xFFFFFF1E, 0xD4, 42, layout.list_item_view);
        ListImageItemAppearances.mOk = new ViewAppearance(613, -220, 30, 30, id.list_item_title_icon);
        ListImageItemAppearances.mMK = new TextAppearance(651, 0xFFFFFF2A, 100, 18, id.list_item_title, "Radiometric JPEG", "Roboto-Regular");
        ListImageItemAppearances.mML = new ViewAppearance(594, 0xFFFFFF47, 0xD4, 1, id.list_item_divider);
        ListImageItemAppearances.mLY = new Appearance[]{ListImageItemAppearances.mOk, ListImageItemAppearances.mMK, ListImageItemAppearances.mML};
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
        return ListImageItemAppearances.mLU;
    }
}

