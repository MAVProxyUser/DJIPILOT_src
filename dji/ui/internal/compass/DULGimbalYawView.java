package dji.ui.internal.compass;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class DULGimbalYawView extends View {
    private float dyw;
    private int eBC;
    private final RectF eCO;
    private static final int mIS;
    private static final int mIT;
    private static final int mIU;
    private static final int mIV;
    private static final long mIW;
    private int mIX;
    private int mIY;
    private int mIZ;
    private int mJa;
    private boolean mJb;
    private float mJc;
    private float mJd;
    private float mJe;
    private float mJf;
    private float mJg;
    private Paint mPaint;

    public DULGimbalYawView(Context context0) {
        super(context0);
        this.mPaint = null;
        this.eCO = new RectF();
        this.eBC = 0;
        this.mIX = 0;
        this.mIY = 0;
        this.mIZ = 0;
        this.mJa = 0;
        this.mJb = false;
        this.dyw = 0.0f;
        this.mJc = 0.0f;
        this.mJd = 0.0f;
        this.mJe = 0.0f;
        this.mJf = 0.0f;
        this.mJg = 0.0f;
        if(this.isInEditMode()) {
            return;
        }
        this.aKm();
    }

    public DULGimbalYawView(Context context0, AttributeSet attributeSet0) {
    }

    public DULGimbalYawView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aKm() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    public void setYaw(float f) {
    }
}

