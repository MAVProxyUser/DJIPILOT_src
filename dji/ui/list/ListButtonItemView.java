package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.CameraListButtonItemAppearances;

public class ListButtonItemView extends ListItemView {
    private CameraListButtonItemAppearances mKC;

    public ListButtonItemView(Context context0) {
    }

    public ListButtonItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListButtonItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.list.ListItemView
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mKC == null) {
            this.mKC = new CameraListButtonItemAppearances();
        }
        return this.mKC;
    }
}

