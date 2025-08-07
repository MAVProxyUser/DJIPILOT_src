package dji.ui.model.widget;

import dji.ui.model.base.Appearance;
import dji.ui.model.base.BaseDynamicWidgetAppearances;
import dji.ui.model.base.ImageAppearance;
import dji.ui.model.base.TextAppearance;
import dji.ui.model.base.ViewAppearance;

public class BatteryWidgetAppearances extends BaseDynamicWidgetAppearances {
    private static final ViewAppearance mLU;
    private static final ImageAppearance mMm;
    private static final TextAppearance mMn;
    private static final TextAppearance mMo;
    private static final ImageAppearance mMp;
    private static final TextAppearance mMq;
    private static final TextAppearance mMr;
    private static final TextAppearance mMs;
    private static final TextAppearance mMt;
    private static final Appearance[][] mMu;
    private float mMv;

    static {
    }

    @Override  // dji.ui.model.base.BaseDynamicWidgetAppearances
    public void dD(float f) {
        if(this.mMv == 0.0f) {
            this.mMv = f;
        }
    }

    @Override  // dji.ui.model.base.BaseDynamicWidgetAppearances
    public float ebA() {
    }

    @Override  // dji.ui.model.base.BaseDynamicWidgetAppearances
    public ViewAppearance ebB() {
    }

    @Override  // dji.ui.model.base.BaseDynamicWidgetAppearances
    public Appearance[] ebE() {
    }

    @Override  // dji.ui.model.base.BaseDynamicWidgetAppearances
    public Appearance[][] ebH() {
    }

    @Override  // dji.ui.model.base.BaseDynamicWidgetAppearances
    public ViewAppearance ebz() {
    }
}

