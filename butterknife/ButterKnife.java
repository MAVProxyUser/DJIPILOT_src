package butterknife;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Map;

public final class ButterKnife {
    static final Map BINDINGS;
    private static final String TAG;
    private static boolean debug;

    static {
    }

    public static Unbinder bind(Activity activity0) {
    }

    public static Unbinder bind(Dialog dialog0) {
        return ButterKnife.bind(dialog0, dialog0.getWindow().getDecorView());
    }

    public static Unbinder bind(View view0) {
        return ButterKnife.bind(view0, view0);
    }

    public static Unbinder bind(Object object0, Activity activity0) {
    }

    public static Unbinder bind(Object object0, Dialog dialog0) {
        return ButterKnife.bind(object0, dialog0.getWindow().getDecorView());
    }

    public static Unbinder bind(Object object0, View view0) {
    }

    private static Constructor findBindingConstructorForClass(Class class0) {
    }

    public static void setDebug(boolean z) {
    }
}

