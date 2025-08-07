package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListExpandableTextItemAppearance;

public class ListExpandableTextItemView extends ListItemView {
    private ListExpandableTextItemAppearance mKH;

    public ListExpandableTextItemView(Context context0) {
    }

    public ListExpandableTextItemView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    public ListExpandableTextItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.list.ListItemView
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mKH == null) {
            this.mKH = new ListExpandableTextItemAppearance();
        }
        return this.mKH;
    }
}

