package dji.ui.list;

import android.content.Context;
import android.util.AttributeSet;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ListTextCaptionItemAppearances;

public class ListTextCaptionItemView extends ListItemView {
    private ListTextCaptionItemAppearances mKQ;

    public ListTextCaptionItemView(Context context0) {
        super(context0, null, 0);
    }

    public ListTextCaptionItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListTextCaptionItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.list.ListItemView
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mKQ == null) {
            this.mKQ = new ListTextCaptionItemAppearances();
        }
        return this.mKQ;
    }
}

