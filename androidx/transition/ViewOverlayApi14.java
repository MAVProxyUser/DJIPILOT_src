package androidx.transition;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

class ViewOverlayApi14 implements ViewOverlayImpl {
    static class OverlayViewGroup extends ViewGroup {
        static class TouchInterceptor extends View {
            TouchInterceptor(Context context0) {
            }
        }

        static Method aPW;
        ViewGroup aPX;
        View aPY;
        ArrayList aPZ;
        ViewOverlayApi14 aQa;

        static {
        }

        OverlayViewGroup(Context context0, ViewGroup viewGroup0, View view0, ViewOverlayApi14 viewOverlayApi140) {
        }

        private void Wwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
            int[] arr_v1 = new int[2];
            int[] arr_v2 = new int[2];
            this.aPX.getLocationOnScreen(arr_v1);
            this.aPY.getLocationOnScreen(arr_v2);
            arr_v[0] = arr_v2[0] - arr_v1[0];
            arr_v[1] = arr_v2[1] - arr_v1[1];
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0) {
        }

        protected ViewParent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Rect rect0) {
        }

        public void add(Drawable drawable0) {
            if(this.aPZ == null) {
                this.aPZ = new ArrayList();
            }
            if(!this.aPZ.contains(drawable0)) {
                this.aPZ.add(drawable0);
                this.invalidate(drawable0.getBounds());
                drawable0.setCallback(this);
            }
        }

        public void add(View view0) {
        }

        public void clear() {
        }

        @Override  // android.view.ViewGroup
        protected void dispatchDraw(Canvas canvas0) {
        }

        @Override  // android.view.ViewGroup
        public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
            return false;
        }

        @Override  // android.view.ViewGroup
        public ViewParent invalidateChildInParent(int[] arr_v, Rect rect0) {
        }

        @Override  // android.view.View
        public void invalidateDrawable(Drawable drawable0) {
        }

        boolean isEmpty() {
        }

        @Override  // android.view.ViewGroup
        protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        }

        public void remove(Drawable drawable0) {
        }

        public void remove(View view0) {
        }

        @Override  // android.view.View
        protected boolean verifyDrawable(Drawable drawable0) {
        }
    }

    protected OverlayViewGroup aPV;

    private ViewOverlayApi14() {
    }

    ViewOverlayApi14(Context context0, ViewGroup viewGroup0, View view0) {
    }

    @Override  // androidx.transition.ViewOverlayImpl
    public void add(Drawable drawable0) {
    }

    @Override  // androidx.transition.ViewOverlayImpl
    public void clear() {
    }

    static ViewGroup f(View view0) {
        while(view0 != null) {
            if(view0.getId() == 0x1020002 && ((view0 instanceof ViewGroup))) {
                return (ViewGroup)view0;
            }
            if(!(view0.getParent() instanceof ViewGroup)) {
                continue;
            }
            view0 = (ViewGroup)view0.getParent();
        }
        return null;
    }

    static ViewOverlayApi14 g(View view0) {
    }

    boolean isEmpty() {
        return this.aPV.isEmpty();
    }

    ViewGroup qH() {
    }

    @Override  // androidx.transition.ViewOverlayImpl
    public void remove(Drawable drawable0) {
    }
}

