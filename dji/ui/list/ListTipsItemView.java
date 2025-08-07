package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListTipsItemAppearances;

public class ListTipsItemView extends BaseFrameLayout {
    private ListTipsItemAppearances mKS;

    public ListTipsItemView(Context context0) {
    }

    public ListTipsItemView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    public ListTipsItemView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }
}

