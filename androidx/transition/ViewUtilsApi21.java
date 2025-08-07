package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Method;

class ViewUtilsApi21 extends ViewUtilsApi19 {
    private static final String TAG;
    private static Method aQm;
    private static boolean aQn;
    private static Method aQo;
    private static boolean aQp;
    private static Method aQq;
    private static boolean aQr;

    @Override  // androidx.transition.ViewUtilsBase
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Matrix matrix0) {
    }

    @Override  // androidx.transition.ViewUtilsBase
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Matrix matrix0) {
    }

    @Override  // androidx.transition.ViewUtilsBase
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Matrix matrix0) {
    }

    private void qL() {
        if(!ViewUtilsApi21.aQn) {
            try {
                ViewUtilsApi21.aQm = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
                ViewUtilsApi21.aQm.setAccessible(true);
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                Log.i("ViewUtilsApi21", "Failed to retrieve transformMatrixToGlobal method", noSuchMethodException0);
                ViewUtilsApi21.aQn = true;
                return;
            }
            ViewUtilsApi21.aQn = true;
        }
    }

    private void qM() {
    }

    private void qN() {
    }
}

