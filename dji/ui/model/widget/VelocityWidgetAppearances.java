package dji.ui.model.widget;

import dji.ui.R.id;
import dji.ui.R.layout;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class VelocityWidgetAppearances extends BaseWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final Appearance[] mLY;
    private static final TextAppearance mMb;
    private static final TextAppearance mMn;
    private static final TextAppearance mNb;
    private static final ViewAppearance mQn;

    static {
        VelocityWidgetAppearances.mLU = new ViewAppearance(0x471, -411, 71, 16, layout.widget_metric);
        VelocityWidgetAppearances.mQn = new ViewAppearance(0x471, -409, 8, 12, id.imageview_metrics_icon);
        VelocityWidgetAppearances.mMb = new TextAppearance(0x479, -408, 19, 11, id.textview_metrics_title, "H.S:", "Roboto-Regular");
        VelocityWidgetAppearances.mMn = new TextAppearance(0x48C, -411, 25, 14, id.textview_metrics_value, "99.9", "Roboto-Regular");
        VelocityWidgetAppearances.mNb = new TextAppearance(0x4A5, -408, 19, 11, id.textview_metrics_unit, "M/S", "Roboto-Regular");
        VelocityWidgetAppearances.mLY = new Appearance[]{VelocityWidgetAppearances.mQn, VelocityWidgetAppearances.mMb, VelocityWidgetAppearances.mMn, VelocityWidgetAppearances.mNb};
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseWidgetAppearances
    public ViewAppearance ebz() {
    }
}

