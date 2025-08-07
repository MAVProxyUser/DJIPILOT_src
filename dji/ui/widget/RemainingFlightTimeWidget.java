package dji.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import java.util.Locale;

public class RemainingFlightTimeWidget extends DULFrameLayoutWidget {
    private static final String TAG;
    private boolean isConnected;
    private boolean isFlying;
    private float mWA;
    private float mWB;
    private float mWC;
    private float mWD;
    private float mWE;
    private float mWF;
    private float mWG;
    private float mWH;
    private String mWI;
    private boolean mWJ;
    private boolean mWK;
    private Rect mWL;
    private Rect mWM;
    private float mWN;
    public static final DJIKey mWh;
    public static final DJIKey mWi;
    public static final DJIKey mWj;
    public static final DJIKey mWk;
    public static final DJIKey mWl;
    public static final DJIKey mWm;
    public static final DJIKey mWn;
    public static final DJIKey mWo;
    private Paint mWp;
    private Paint mWq;
    private Paint mWr;
    private Paint mWs;
    private Paint mWt;
    private Paint mWu;
    private Paint mWv;
    private Paint mWw;
    private static final String mWx;
    private static final String mWy;
    private static final String mWz;
    private float textWidth;

    static {
    }

    public RemainingFlightTimeWidget(Context context0) {
    }

    public RemainingFlightTimeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RemainingFlightTimeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkk(Canvas canvas0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(RemainingFlightTimeWidget.mWi)) {
            if(((float)(((int)(((Integer)object0))))) != this.mWB) {
                this.mWK = true;
                this.mWB = (float)(((int)(((Integer)object0))));
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWj)) {
            if(((float)(((int)(((Integer)object0))))) != this.mWA) {
                this.mWK = true;
                this.mWA = (float)(((int)(((Integer)object0))));
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWk)) {
            if(((float)(((int)(((Integer)object0))))) != this.mWC) {
                this.mWK = true;
                this.mWC = (float)(((int)(((Integer)object0))));
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWl)) {
            if(((float)(((int)(((Integer)object0))))) != this.mWD) {
                this.mWK = true;
                this.mWD = (float)(((int)(((Integer)object0))));
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWm)) {
            if(((float)(((int)(((Integer)object0))))) != this.mWE) {
                this.mWK = true;
                this.mWE = (float)(((int)(((Integer)object0))));
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWn)) {
            String s = String.format(Locale.US, "%02d:%02d", ((int)(((int)(((Integer)object0))) / 60)), ((int)(((int)(((Integer)object0))) % 60)));
            this.mWK = true;
            if(!s.equals(this.mWI) && (this.isFlying)) {
                this.mWI = s;
                return;
            }
            if(!this.mWJ) {
                this.mWI = "--:--";
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWh)) {
            if(((Boolean)object0).booleanValue() != this.isConnected) {
                this.mWK = true;
                this.isConnected = ((Boolean)object0).booleanValue();
                return;
            }
        }
        else if(dJIKey0.equals(RemainingFlightTimeWidget.mWo)) {
            this.isFlying = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void anG() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }
}

