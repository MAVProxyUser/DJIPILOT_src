package com.bumptech.glide.request.target;

import android.graphics.Point;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import com.bumptech.glide.request.Request;
import java.lang.ref.WeakReference;
import java.util.List;

public abstract class ViewTarget extends BaseTarget {
    static class SizeDeterminer {
        static class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference bBI;

            public SizeDeterminerLayoutListener(SizeDeterminer viewTarget$SizeDeterminer0) {
            }

            @Override  // android.view.ViewTreeObserver$OnPreDrawListener
            public boolean onPreDraw() {
                if(Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called listener=" + this);
                }
                SizeDeterminer viewTarget$SizeDeterminer0 = (SizeDeterminer)this.bBI.get();
                if(viewTarget$SizeDeterminer0 != null) {
                    SizeDeterminer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewTarget$SizeDeterminer0);
                }
                return true;
            }
        }

        private static final int bBF;
        private SizeDeterminerLayoutListener bBG;
        private Point bBH;
        private final List bvq;
        private final View view;

        public SizeDeterminer(View view0) {
        }

        private void DK() {
        }

        private int DL() {
        }

        private int DM() {
        }

        private Point DN() {
        }

        private void Ll(int v, int v1) {
        }

        private int Wwwwwwwwwwwwwwww(int v, boolean z) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeDeterminer viewTarget$SizeDeterminer0) {
            viewTarget$SizeDeterminer0.DK();
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeReadyCallback sizeReadyCallback0) {
        }

        private boolean ek(int v) {
        }
    }

    private static final String TAG;
    private static boolean bBC;
    private static Integer bBD;
    private final SizeDeterminer bBE;
    protected final View view;

    static {
    }

    public ViewTarget(View view0) {
    }

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public Request DA() {
        Object object0 = this.getTag();
        if(object0 != null) {
            if((object0 instanceof Request)) {
                return (Request)object0;
            }
            throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override  // com.bumptech.glide.request.target.BaseTarget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Request request0) {
        this.setTag(request0);
    }

    @Override  // com.bumptech.glide.request.target.Target
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeReadyCallback sizeReadyCallback0) {
    }

    public static void ej(int v) {
    }

    private Object getTag() {
    }

    public View getView() {
    }

    private void setTag(Object object0) {
    }

    @Override
    public String toString() {
    }
}

