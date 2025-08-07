package dji.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseDynamicWidgetAppearances;
import dji.ui.model.base.BaseWidgetAppearances;
import java.util.ArrayList;

public abstract class BaseDynamicFrameLayout extends BaseFrameLayout {
    protected static final String TAG;

    public BaseDynamicFrameLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseWidgetAppearances baseWidgetAppearances0, View view0, Appearance appearance0, int v, int v1, int v2, int v3) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        BaseDynamicWidgetAppearances baseDynamicWidgetAppearances0 = (BaseDynamicWidgetAppearances)this.getWidgetAppearances();
        if(baseDynamicWidgetAppearances0 == null) {
            super.onLayout(z, v, v1, v2, v3);
            return;
        }
        Appearance[] arr_appearance = baseDynamicWidgetAppearances0.ebE();
        ArrayList arrayList0 = baseDynamicWidgetAppearances0.ebF();
        for(int v4 = 0; v4 < arrayList0.size(); ++v4) {
            Appearance appearance0 = arr_appearance[v4];
            baseDynamicWidgetAppearances0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((View)arrayList0.get(v4)), appearance0);
        }
    }

    @Override  // dji.ui.base.BaseFrameLayout
    protected void onMeasure(int v, int v1) {
    }
}

