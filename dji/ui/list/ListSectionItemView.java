package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListSectionItemAppearances;

public class ListSectionItemView extends BaseFrameLayout {
    private ListSectionItemAppearances mKL;

    public ListSectionItemView(Context context0) {
        super(context0, null, 0);
    }

    public ListSectionItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListSectionItemView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }
}

