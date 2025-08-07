package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListCheckBoxItemAppearances;

public class ListCheckBoxItemView extends ListItemView {
    private ListCheckBoxItemAppearances mKD;

    public ListCheckBoxItemView(Context context0) {
        super(context0, null, 0);
    }

    public ListCheckBoxItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListCheckBoxItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.list.ListItemView
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mKD == null) {
            this.mKD = new ListCheckBoxItemAppearances();
        }
        return this.mKD;
    }
}

