package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.graphics.drawable.DrawableCompat;

class DrawableContainer extends Drawable implements Drawable.Callback {
    static class BlockInvalidateCallback implements Drawable.Callback {
        private Drawable.Callback eC;

        public Drawable.Callback IIllllll() {
            Drawable.Callback drawable$Callback0 = this.eC;
            this.eC = null;
            return drawable$Callback0;
        }

        public BlockInvalidateCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable.Callback drawable$Callback0) {
        }

        @Override  // android.graphics.drawable.Drawable$Callback
        public void invalidateDrawable(Drawable drawable0) {
        }

        @Override  // android.graphics.drawable.Drawable$Callback
        public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        }

        @Override  // android.graphics.drawable.Drawable$Callback
        public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        }
    }

    static abstract class DrawableContainerState extends Drawable.ConstantState {
        final DrawableContainer eD;
        Resources eE;
        int eF;
        int eG;
        SparseArray eH;
        Drawable[] eI;
        int eJ;
        boolean eK;
        boolean eL;
        Rect eM;
        boolean eN;
        boolean eO;
        int eP;
        int eQ;
        int eR;
        int eS;
        boolean eT;
        int eU;
        boolean eV;
        boolean eW;
        boolean eX;
        boolean eY;
        boolean eZ;
        boolean eb;
        int fa;
        int fb;
        int fc;
        boolean fd;
        boolean fe;
        boolean ff;
        boolean fg;
        int mChangingConfigurations;
        ColorFilter mColorFilter;
        ColorStateList mTintList;
        PorterDuff.Mode mTintMode;

        DrawableContainerState(DrawableContainerState drawableContainer$DrawableContainerState0, DrawableContainer drawableContainer0, Resources resources0) {
        }

        private void IIllll() {
            SparseArray sparseArray0 = this.eH;
            if(sparseArray0 != null) {
                int v = sparseArray0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    int v2 = this.eH.keyAt(v1);
                    Drawable.ConstantState drawable$ConstantState0 = (Drawable.ConstantState)this.eH.valueAt(v1);
                    Drawable[] arr_drawable = this.eI;
                    arr_drawable[v2] = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable$ConstantState0.newDrawable(this.eE));
                }
                this.eH = null;
            }
        }

        void IIlllll() {
        }

        void IIlllllllll() {
        }

        final void Illl() {
        }

        private Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
        }

        final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
            int v2 = this.eJ;
            Drawable[] arr_drawable = this.eI;
            boolean z = false;
            for(int v3 = 0; v3 < v2; ++v3) {
                if(arr_drawable[v3] != null) {
                    boolean z1 = Build.VERSION.SDK_INT < 23 ? false : arr_drawable[v3].setLayoutDirection(v);
                    if(v3 == v1) {
                        z = z1;
                    }
                }
            }
            this.fa = v;
            return z;
        }

        final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
        }

        public final int addChild(Drawable drawable0) {
        }

        final void applyTheme(Resources.Theme resources$Theme0) {
            if(resources$Theme0 != null) {
                this.IIllll();
                int v = this.eJ;
                Drawable[] arr_drawable = this.eI;
                for(int v1 = 0; v1 < v; ++v1) {
                    if(arr_drawable[v1] != null && (arr_drawable[v1].canApplyTheme())) {
                        arr_drawable[v1].applyTheme(resources$Theme0);
                        this.eG |= arr_drawable[v1].getChangingConfigurations();
                    }
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources$Theme0.getResources());
            }
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public boolean canApplyTheme() {
            int v = this.eJ;
            Drawable[] arr_drawable = this.eI;
            for(int v1 = 0; v1 < v; ++v1) {
                Drawable drawable0 = arr_drawable[v1];
                if(drawable0 == null) {
                    Drawable.ConstantState drawable$ConstantState0 = (Drawable.ConstantState)this.eH.get(v1);
                    if(drawable$ConstantState0 != null && (drawable$ConstantState0.canApplyTheme())) {
                        return true;
                    }
                }
                else if(drawable0.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        public boolean canConstantState() {
        }

        protected void computeConstantSize() {
        }

        final int getCapacity() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        public final Drawable getChild(int v) {
        }

        public final int getChildCount() {
        }

        public final int getConstantHeight() {
        }

        public final int getConstantMinimumHeight() {
        }

        public final int getConstantMinimumWidth() {
            if(!this.eO) {
                this.computeConstantSize();
            }
            return this.eR;
        }

        public final Rect getConstantPadding() {
        }

        public final int getConstantWidth() {
            if(!this.eO) {
                this.computeConstantSize();
            }
            return this.eP;
        }

        public final int getEnterFadeDuration() {
        }

        public final int getExitFadeDuration() {
        }

        public final int getOpacity() {
        }

        public void growArray(int v, int v1) {
        }

        public final boolean isConstantSize() {
        }

        public final boolean isStateful() {
        }

        public final void setConstantSize(boolean z) {
        }

        public final void setEnterFadeDuration(int v) {
        }

        public final void setExitFadeDuration(int v) {
        }

        public final void setVariablePadding(boolean z) {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private BlockInvalidateCallback eA;
    private boolean eb;
    private static final boolean ep;
    private DrawableContainerState eq;
    private Rect er;
    private Drawable et;
    private Drawable eu;
    private int ev;
    private int ew;
    private Runnable ex;
    private long ey;
    private long ez;
    private int mAlpha;
    private boolean mHasAlpha;

    private boolean IIlllllll() {
    }

    DrawableContainerState Il() {
    }

    void Illl() {
    }

    void Wwwwwwwwwwwwwwwww(boolean z) {
        int v3;
        int v = 1;
        this.mHasAlpha = true;
        long v1 = SystemClock.uptimeMillis();
        Drawable drawable0 = this.et;
        if(drawable0 == null) {
            this.ey = 0L;
            v3 = 0;
        }
        else {
            long v2 = this.ey;
            if(v2 == 0L) {
                v3 = 0;
            }
            else if(v2 <= v1) {
                drawable0.setAlpha(this.mAlpha);
                this.ey = 0L;
                v3 = 0;
            }
            else {
                this.et.setAlpha((0xFF - ((int)((v2 - v1) * 0xFFL)) / this.eq.fb) * this.mAlpha / 0xFF);
                v3 = 1;
            }
        }
        Drawable drawable1 = this.eu;
        if(drawable1 == null) {
            this.ez = 0L;
            v = v3;
        }
        else {
            long v4 = this.ez;
            if(v4 == 0L) {
                v = v3;
            }
            else if(v4 <= v1) {
                drawable1.setVisible(false, false);
                this.eu = null;
                this.ew = -1;
                this.ez = 0L;
                v = v3;
            }
            else {
                this.eu.setAlpha(((int)((v4 - v1) * 0xFFL)) / this.eq.fc * this.mAlpha / 0xFF);
            }
        }
        if((z) && v != 0) {
            this.scheduleSelf(this.ex, v1 + 16L);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
        this.eq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawableContainerState drawableContainer$DrawableContainerState0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme resources$Theme0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        Drawable drawable0 = this.et;
        if(drawable0 != null) {
            drawable0.draw(canvas0);
        }
        Drawable drawable1 = this.eu;
        if(drawable1 != null) {
            drawable1.draw(canvas0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
    }

    @Override  // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
    }

    int getCurrentIndex() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect0) {
        Rect rect1 = this.er;
        if(rect1 != null) {
            rect0.set(rect1);
            return;
        }
        super.getHotspotBounds(rect0);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if(this.eq.isConstantSize()) {
            return this.eq.getConstantWidth();
        }
        return this.et == null ? -1 : this.et.getIntrinsicWidth();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void getOutline(Outline outline0) {
        Drawable drawable0 = this.et;
        if(drawable0 != null) {
            drawable0.getOutline(outline0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int v) {
        int v1 = this.getCurrentIndex();
        return this.eq.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1);
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        if(drawable0 == this.et && this.getCallback() != null) {
            this.getCallback().scheduleDrawable(this, runnable0, v);
        }
    }

    boolean selectDrawable(int v) {

        class androidx.appcompat.graphics.drawable.DrawableContainer.1 implements Runnable {
            final DrawableContainer eB;

            androidx.appcompat.graphics.drawable.DrawableContainer.1(DrawableContainer drawableContainer0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        if(!this.mHasAlpha || this.mAlpha != v) {
            this.mHasAlpha = true;
            this.mAlpha = v;
            Drawable drawable0 = this.et;
            if(drawable0 != null) {
                if(this.ey == 0L) {
                    drawable0.setAlpha(v);
                    return;
                }
                this.Wwwwwwwwwwwwwwwww(false);
            }
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if(this.eq.fd != z) {
            DrawableContainerState drawableContainer$DrawableContainerState0 = this.eq;
            drawableContainer$DrawableContainerState0.fd = z;
            Drawable drawable0 = this.et;
            if(drawable0 != null) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, drawableContainer$DrawableContainerState0.fd);
            }
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.eq.fe = true;
        if(this.eq.mColorFilter != colorFilter0) {
            this.eq.mColorFilter = colorFilter0;
            Drawable drawable0 = this.et;
            if(drawable0 != null) {
                drawable0.setColorFilter(colorFilter0);
            }
        }
    }

    void setCurrentIndex(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
    }

    public void setEnterFadeDuration(int v) {
        this.eq.fb = v;
    }

    public void setExitFadeDuration(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f1) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
        Rect rect0 = this.er;
        if(rect0 == null) {
            this.er = new Rect(v, v1, v2, v3);
        }
        else {
            rect0.set(v, v1, v2, v3);
        }
        Drawable drawable0 = this.et;
        if(drawable0 != null) {
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, v, v1, v2, v3);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
    }
}

