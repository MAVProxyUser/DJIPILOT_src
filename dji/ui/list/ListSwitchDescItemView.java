package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListSwitchDescItemAppearances;

public class ListSwitchDescItemView extends ListItemView {
    private ListSwitchDescItemAppearances mKO;

    public ListSwitchDescItemView(Context context0) {
    }

    public ListSwitchDescItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListSwitchDescItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.list.ListItemView
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mKO == null) {
            this.mKO = new ListSwitchDescItemAppearances();
        }
        return this.mKO;
    }
}

