package androidx.transition;

import android.graphics.Matrix;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;

class GhostViewUtils {
    static GhostViewImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ViewGroup viewGroup0, Matrix matrix0) {
        return Build.VERSION.SDK_INT < 21 ? GhostViewApi14.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, viewGroup0) : GhostViewApi21.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, viewGroup0, matrix0);
    }

    static void tooSimple(View view0) {
    }
}

