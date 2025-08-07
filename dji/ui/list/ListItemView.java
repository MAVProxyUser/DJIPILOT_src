package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListItemAppearances;

public class ListItemView extends BaseFrameLayout {
    private ListItemAppearances mKK;

    public ListItemView(Context context0) {
    }

    public ListItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListItemView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
        return false;
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }
}

