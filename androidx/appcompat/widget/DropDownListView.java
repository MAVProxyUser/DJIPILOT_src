package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.widget.ListViewAutoScrollHelper;
import java.lang.reflect.Field;

class DropDownListView extends ListView {
    static class GateKeeperDrawable extends DrawableWrapper {
        private boolean oQ;

        GateKeeperDrawable(Drawable drawable0) {
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
        public void draw(Canvas canvas0) {
        }

        void setEnabled(boolean z) {
            this.oQ = z;
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
        public void setHotspot(float f, float f1) {
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
        public void setHotspotBounds(int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
        public boolean setState(int[] arr_v) {
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
        public boolean setVisible(boolean z, boolean z1) {
        }
    }

    class ResolveHoverRunnable implements Runnable {
        final DropDownListView oR;

        ResolveHoverRunnable(DropDownListView dropDownListView0) {
        }

        public void cancel() {
        }

        public void post() {
            this.oR.post(this);
        }

        @Override
        public void run() {
        }
    }

    public static final int INVALID_POSITION;
    public static final int NO_POSITION;
    private final Rect oC;
    private int oD;
    private int oE;
    private int oF;
    private int oG;
    private int oH;
    private Field oI;
    private GateKeeperDrawable oJ;
    private boolean oK;
    private boolean oL;
    private boolean oM;
    private ViewPropertyAnimatorCompat oN;
    private ListViewAutoScrollHelper oO;
    ResolveHoverRunnable oP;

    DropDownListView(Context context0, boolean z) {
    }

    private void I() {
    }

    private void J() {
        this.oM = false;
        this.setPressed(false);
        this.drawableStateChanged();
        View view0 = this.getChildAt(this.oH - this.getFirstVisiblePosition());
        if(view0 != null) {
            view0.setPressed(false);
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0 = this.oN;
        if(viewPropertyAnimatorCompat0 != null) {
            viewPropertyAnimatorCompat0.cancel();
            this.oN = null;
        }
    }

    private boolean K() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
        Drawable drawable0 = this.getSelector();
        boolean z = true;
        int v1 = drawable0 == null || v == -1 ? 0 : 1;
        if(v1 != 0) {
            drawable0.setVisible(false, false);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, view0);
        if(v1 != 0) {
            float f = this.oC.exactCenterX();
            float f1 = this.oC.exactCenterY();
            if(this.getVisibility() != 0) {
                z = false;
            }
            drawable0.setVisible(z, false);
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, f, f1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0, float f, float f1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, view0);
        Drawable drawable0 = this.getSelector();
        if(drawable0 != null && v != -1) {
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, f, f1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, float f, float f1) {
        this.oM = true;
        if(Build.VERSION.SDK_INT >= 21) {
            this.drawableHotspotChanged(f, f1);
        }
        if(!this.isPressed()) {
            this.setPressed(true);
        }
        this.layoutChildren();
        int v1 = this.oH;
        if(v1 != -1) {
            View view1 = this.getChildAt(v1 - this.getFirstVisiblePosition());
            if(view1 != null && view1 != view0 && (view1.isPressed())) {
                view1.setPressed(false);
            }
        }
        this.oH = v;
        float f2 = f - ((float)view0.getLeft());
        float f3 = f1 - ((float)view0.getTop());
        if(Build.VERSION.SDK_INT >= 21) {
            view0.drawableHotspotChanged(f2, f3);
        }
        if(!view0.isPressed()) {
            view0.setPressed(true);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, view0, f, f1);
        this.setSelectorEnabled(false);
        this.refreshDrawableState();
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v) {
    }

    @Override  // android.widget.ListView
    protected void dispatchDraw(Canvas canvas0) {
    }

    @Override  // android.widget.AbsListView
    protected void drawableStateChanged() {
        if(this.oP != null) {
            return;
        }
        super.drawableStateChanged();
        this.setSelectorEnabled(true);
        this.I();
    }

    @Override  // android.view.ViewGroup
    public boolean hasFocus() {
    }

    @Override  // android.view.View
    public boolean hasWindowFocus() {
    }

    @Override  // android.view.View
    public boolean isFocused() {
    }

    @Override  // android.view.View
    public boolean isInTouchMode() {
        return (this.oL) && (this.oK) || (super.isInTouchMode());
    }

    @Override  // android.widget.ListView
    protected void onDetachedFromWindow() {
        this.oP = null;
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.widget.AbsListView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    void setListSelectionHidden(boolean z) {
    }

    @Override  // android.widget.AbsListView
    public void setSelector(Drawable drawable0) {
    }

    private void setSelectorEnabled(boolean z) {
    }
}

