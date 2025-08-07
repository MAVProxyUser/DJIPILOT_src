package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.CameraInfoAppearances;

public abstract class CameraInfoBaseWidget extends DULFrameLayoutWidget {
    protected TextView msx;
    protected TextView msy;
    private CameraInfoAppearances msz;

    public CameraInfoBaseWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    protected abstract String getTitle();

    @Override  // dji.ui.base.BaseFrameLayout
    protected BaseWidgetAppearances getWidgetAppearances() {
        if(this.msz == null) {
            this.msz = new CameraInfoAppearances();
        }
        return this.msz;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

