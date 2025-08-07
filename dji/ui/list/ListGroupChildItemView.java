package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListGroupChildItemAppearances;

public class ListGroupChildItemView extends BaseFrameLayout {
    private BaseWidgetAppearances msQ;

    public ListGroupChildItemView(Context context0) {
        this(context0, null, 0);
    }

    public ListGroupChildItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListGroupChildItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.msQ == null) {
            this.msQ = new ListGroupChildItemAppearances();
        }
        return this.msQ;
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onMeasure(int v, int v1) {
    }
}

