package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;

class ViewUtils {
    private static final String TAG;
    private static final ViewUtilsBase aQc;
    private static Field aQd;
    private static boolean aQe;
    private static final int aQf;
    static final Property aQg;
    static final Property aQh;

    static {
    }

    static void Kkkkkkkkkkkkkkkkk(View view0, int v) {
    }

    static void Wwwwwwwwwwwww(View view0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Matrix matrix0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Matrix matrix0) {
        ViewUtils.aQc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, matrix0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Matrix matrix0) {
        ViewUtils.aQc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, matrix0);
    }

    static ViewOverlayImpl h(View view0) {
    }

    static WindowIdImpl i(View view0) {
    }

    static float j(View view0) {
    }

    static void k(View view0) {
    }

    static void l(View view0) {
        ViewUtils.aQc.l(view0);
    }

    private static void qI() {
        if(!ViewUtils.aQe) {
            try {
                ViewUtils.aQd = View.class.getDeclaredField("mViewFlags");
                ViewUtils.aQd.setAccessible(true);
            }
            catch(NoSuchFieldException unused_ex) {
                Log.i("ViewUtils", "fetchViewFlagsField: ");
                ViewUtils.aQe = true;
                return;
            }
            ViewUtils.aQe = true;
        }
    }

    final class androidx.transition.ViewUtils.1 extends Property {
        androidx.transition.ViewUtils.1(Class class0, String s) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Float float0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
        }

        public Float m(View view0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
        }
    }


    final class androidx.transition.ViewUtils.2 extends Property {
        androidx.transition.ViewUtils.2(Class class0, String s) {
            super(class0, s);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0) {
        }

        @Override  // android.util.Property
        public Object get(Object object0) {
            return this.n(((View)object0));
        }

        public Rect n(View view0) {
        }

        @Override  // android.util.Property
        public void set(Object object0, Object object1) {
        }
    }

}

