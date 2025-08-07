package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import dji.common.flightcontroller.FlightMode;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.RadarSectionViewHolder;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.RadarWidgetAppearances;
import dji.ui.utils.DJIUnitUtil.UnitType;
import dji.ui.utils.DJIVisualSoundPlayer;

public class RadarWidget extends DULFrameLayoutWidget {
    private FlightMode eTH;
    private RadarSectionViewHolder[] mVY;
    private ImageView mVZ;
    private boolean mWa;
    private RadarWidgetAppearances mWb;
    private DJIVisualSoundPlayer mWc;
    private static final DJIKey mWd;
    private static final DJIKey mWe;
    private static final DJIKey mWf;
    private static final DJIKey mWg;

    static {
    }

    public RadarWidget(Context context0) {
    }

    public RadarWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RadarWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Vx(int v) {
        if(KeyManager.getInstance() != null && KeyManager.getInstance().getValue(RadarWidget.mWg) != null) {
            boolean z = ((Boolean)KeyManager.getInstance().getValue(RadarWidget.mWg)).booleanValue();
            if((this.ecK()) && (z)) {
                if(this.mWc == null) {
                    this.mWc = new DJIVisualSoundPlayer();
                }
                this.mWc.Illlllllllllll(this.context, v);
            }
        }
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void destroy() {
        super.destroy();
        DJIVisualSoundPlayer dJIVisualSoundPlayer0 = this.mWc;
        if(dJIVisualSoundPlayer0 != null) {
            dJIVisualSoundPlayer0.aFy();
        }
    }

    private boolean ecK() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        int v2 = View.MeasureSpec.getSize(v);
        int v3 = View.MeasureSpec.getSize(v1);
        float f = this.dXV();
        float f1 = ((float)v3) * f;
        if((f1 < ((float)v2))) {
            v2 = (int)f1;
        }
        else {
            v3 = (int)(((float)v2) / f);
        }
        this.setMeasuredDimension(RadarWidget.resolveSize(v2, v), RadarWidget.resolveSize(v3, v1));
    }

    public static void setWidgetUnitType(UnitType dJIUnitUtil$UnitType0) {
    }
}

