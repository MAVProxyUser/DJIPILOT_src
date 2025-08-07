package androidx.core.view;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface.OnKeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window.Callback;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class KeyEventDispatcher {
    public interface Component {
        boolean superDispatchKeyEvent(KeyEvent arg1);
    }

    private static boolean XH;
    private static Method XI;
    private static boolean XJ;
    private static Field XK;

    static {
    }

    private static DialogInterface.OnKeyListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0) {
        if(!KeyEventDispatcher.XJ) {
            try {
                KeyEventDispatcher.XK = Dialog.class.getDeclaredField("mOnKeyListener");
                KeyEventDispatcher.XK.setAccessible(true);
            }
            catch(NoSuchFieldException unused_ex) {
            }
            KeyEventDispatcher.XJ = true;
        }
        Field field0 = KeyEventDispatcher.XK;
        if(field0 != null) {
            try {
                return (DialogInterface.OnKeyListener)field0.get(dialog0);
            }
            catch(IllegalAccessException unused_ex) {
                return null;
            }
        }
        return null;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionBar actionBar0, KeyEvent keyEvent0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, KeyEvent keyEvent0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0, KeyEvent keyEvent0) {
        DialogInterface.OnKeyListener dialogInterface$OnKeyListener0 = KeyEventDispatcher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dialog0);
        if(dialogInterface$OnKeyListener0 != null && (dialogInterface$OnKeyListener0.onKey(dialog0, keyEvent0.getKeyCode(), keyEvent0))) {
            return true;
        }
        Window window0 = dialog0.getWindow();
        if(window0.superDispatchKeyEvent(keyEvent0)) {
            return true;
        }
        View view0 = window0.getDecorView();
        if(ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, keyEvent0)) {
            return true;
        }
        return view0 == null ? keyEvent0.dispatch(dialog0, null, dialog0) : keyEvent0.dispatch(dialog0, view0.getKeyDispatcherState(), dialog0);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, KeyEvent keyEvent0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Component keyEventDispatcher$Component0, View view0, Window.Callback window$Callback0, KeyEvent keyEvent0) {
    }
}

