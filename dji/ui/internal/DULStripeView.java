package dji.ui.internal;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import dji.ui.R.color;
import dji.ui.utils.DisplayUtil;

public class DULStripeView extends View {
    private int mvA;
    private int mvB;
    private int mvC;
    private int mvD;
    private float mvE;
    private float mvF;
    final float mvp;
    final float mvq;
    final float mvr;
    final float mvs;
    final float mvt;
    final int mvu;
    final int mvv;
    private Bitmap mvw;
    private Bitmap mvx;
    private Bitmap mvy;
    private Bitmap mvz;
    private final Paint paint;

    public DULStripeView(Context context0) {
        super(context0);
        this.mvp = 9.0f;
        this.mvq = 4.0f;
        this.mvr = 6.0f;
        this.mvs = 2.0f;
        this.mvt = 1.0f;
        this.mvu = 3;
        this.mvv = 3;
        this.mvw = null;
        this.mvx = null;
        this.mvy = null;
        this.mvz = null;
        this.paint = new Paint();
        this.mvB = 3;
        this.mvC = 3;
        this.mvE = 1.0f;
        this.mvF = 1.0f;
    }

    public DULStripeView(Context context0, AttributeSet attributeSet0) {
    }

    public DULStripeView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mvp = 9.0f;
        this.mvq = 4.0f;
        this.mvr = 6.0f;
        this.mvs = 2.0f;
        this.mvt = 1.0f;
        this.mvu = 3;
        this.mvv = 3;
        this.mvw = null;
        this.mvx = null;
        this.mvy = null;
        this.mvz = null;
        this.paint = new Paint();
        this.mvB = 3;
        this.mvC = 3;
        this.mvE = 1.0f;
        this.mvF = 1.0f;
    }

    private Bitmap Kkkkkkkkkkkkkkkkkkkk(boolean z, boolean z1) {
        Bitmap bitmap0 = Bitmap.createBitmap(DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 4.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 9.0f), Bitmap.Config.ARGB_8888);
        bitmap0.eraseColor(0);
        Canvas canvas0 = new Canvas(bitmap0);
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        if(z1) {
            paint0.setColor(this.getResources().getColor(color.white));
        }
        else {
            paint0.setColor(this.getResources().getColor(color.white_half));
        }
        paint0.setStyle(Paint.Style.FILL);
        if(z) {
            canvas0.drawCircle(DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 2.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 1.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 1.0f), paint0);
            canvas0.drawRect(DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 1.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 3.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 3.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 9.0f), paint0);
            return bitmap0;
        }
        canvas0.drawRect(DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 1.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 4.5f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 3.0f), DisplayUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 9.0f), paint0);
        return bitmap0;
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Bitmap bitmap0, boolean z) {
    }

    public int getDesignedHeight() {
    }

    public int getDesignedWidth() {
    }

    public int getMaxNumberOfBarsPerUnit() {
        return this.mvC;
    }

    public int getMaxUnit() {
        return this.mvB;
    }

    public int getSelectedPosition() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setMaxNumberOfBarsPerUnit(int v) {
        this.mvC = v;
    }

    public void setMaxUnit(int v) {
    }

    public void setSelectedPosition(int v) {
        if(this.mvA != v) {
            this.mvA = v;
            this.postInvalidate();
        }
    }

    public void setZeroPosition(int v) {
    }
}

