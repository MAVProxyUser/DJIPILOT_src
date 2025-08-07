package dji.ui.model.widget;

import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.ViewAppearance;

public class ListSegmentedItemAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final ViewAppearance mML;
    private static final ViewAppearance mOq;

    static {
        ListSegmentedItemAppearances.mLU = new ViewAppearance(594, 0xFFFFFF1E, 0xD4, 52, layout.list_item_view);
        ListSegmentedItemAppearances.mOq = new ViewAppearance(604, 0xFFFFFF2A, 0xC0, 28, id.list_item_segmented);
        ListSegmentedItemAppearances.mML = new ViewAppearance(594, 0xFFFFFF51, 0xD4, 1, id.list_item_divider);
        ListSegmentedItemAppearances.mLY = new Appearance[]{ListSegmentedItemAppearances.mOq, ListSegmentedItemAppearances.mML};
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
        return ListSegmentedItemAppearances.mLY;
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
    }
}

