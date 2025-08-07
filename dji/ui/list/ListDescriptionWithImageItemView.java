package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListDescriptionWithImageItemAppearance;

public class ListDescriptionWithImageItemView extends ListItemView {
    private ListDescriptionWithImageItemAppearance mKE;

    public ListDescriptionWithImageItemView(Context context0) {
        super(context0, null, 0);
    }

    public ListDescriptionWithImageItemView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    public ListDescriptionWithImageItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.list.ListItemView
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mKE == null) {
            this.mKE = new ListDescriptionWithImageItemAppearance();
        }
        return this.mKE;
    }
}

