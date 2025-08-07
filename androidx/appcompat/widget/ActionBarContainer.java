package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

public class ActionBarContainer extends FrameLayout {
    Drawable iz;
    private boolean jF;
    private View jG;
    private View jH;
    private View jI;
    Drawable jJ;
    Drawable jK;
    boolean jL;
    boolean jM;
    private int mHeight;

    public ActionBarContainer(Context context0) {
    }

    public ActionBarContainer(Context context0, AttributeSet attributeSet0) {
    }

    private int Wwwwwwwwwwwwwwwwwww(View view0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwww(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    public View getTabContainer() {
    }

    @Override  // android.view.ViewGroup
    public void jumpDrawablesToCurrentState() {
    }

    @Override  // android.view.View
    public void onFinishInflate() {
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        return (this.jF) || (super.onInterceptTouchEvent(motionEvent0));
    }

    @Override  // android.widget.FrameLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        super.onTouchEvent(motionEvent0);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable0) {
        Drawable drawable1 = this.iz;
        if(drawable1 != null) {
            drawable1.setCallback(null);
            this.unscheduleDrawable(this.iz);
        }
        this.iz = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
            View view0 = this.jH;
            if(view0 != null) {
                this.iz.setBounds(view0.getLeft(), this.jH.getTop(), this.jH.getRight(), this.jH.getBottom());
            }
        }
        boolean z = true;
        if(!this.jL) {
            if(this.iz != null || this.jJ != null) {
                z = false;
            }
        }
        else if(this.jK != null) {
            z = false;
        }
        this.setWillNotDraw(z);
        this.invalidate();
    }

    public void setSplitBackground(Drawable drawable0) {
        Drawable drawable1 = this.jK;
        if(drawable1 != null) {
            drawable1.setCallback(null);
            this.unscheduleDrawable(this.jK);
        }
        this.jK = drawable0;
        boolean z = false;
        if(drawable0 != null) {
            drawable0.setCallback(this);
            if(this.jL) {
                Drawable drawable2 = this.jK;
                if(drawable2 != null) {
                    drawable2.setBounds(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
                }
            }
        }
        if(!this.jL) {
            if(this.iz == null && this.jJ == null) {
                z = true;
            }
        }
        else if(this.jK == null) {
            z = true;
        }
        this.setWillNotDraw(z);
        this.invalidate();
    }

    public void setStackedBackground(Drawable drawable0) {
        Drawable drawable1 = this.jJ;
        if(drawable1 != null) {
            drawable1.setCallback(null);
            this.unscheduleDrawable(this.jJ);
        }
        this.jJ = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
            if(this.jM) {
                Drawable drawable2 = this.jJ;
                if(drawable2 != null) {
                    drawable2.setBounds(this.jG.getLeft(), this.jG.getTop(), this.jG.getRight(), this.jG.getBottom());
                }
            }
        }
        boolean z = true;
        if(!this.jL) {
            if(this.iz != null || this.jJ != null) {
                z = false;
            }
        }
        else if(this.jK != null) {
            z = false;
        }
        this.setWillNotDraw(z);
        this.invalidate();
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView0) {
    }

    public void setTransitioning(boolean z) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        boolean z = v == 0;
        Drawable drawable0 = this.iz;
        if(drawable0 != null) {
            drawable0.setVisible(z, false);
        }
        Drawable drawable1 = this.jJ;
        if(drawable1 != null) {
            drawable1.setVisible(z, false);
        }
        Drawable drawable2 = this.jK;
        if(drawable2 != null) {
            drawable2.setVisible(z, false);
        }
    }

    @Override  // android.view.ViewGroup
    public ActionMode startActionModeForChild(View view0, ActionMode.Callback actionMode$Callback0) {
    }

    @Override  // android.view.ViewGroup
    public ActionMode startActionModeForChild(View view0, ActionMode.Callback actionMode$Callback0, int v) {
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }
}

