package dji.ui.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.FunctionType;

public class ViewUtils {
    public static void Kkkkkkkkkkkkkkkkkkkkkkkkk(View view0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, String s) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1) {
        int v2;
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, arr_v, 0, 0);
        try {
            v2 = typedArray0.getInteger(v, 0);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        return v2;
    }

    public static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType functionType0, Context context0) {
    }

    public static SlidingDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, OnEventListener slidingDialog$OnEventListener0) {
    }

    public static SlidingDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, OnEventListener slidingDialog$OnEventListener0) {
        SlidingDialog slidingDialog0 = new SlidingDialog(context0);
        slidingDialog0.Us(1);
        slidingDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(slidingDialog$OnEventListener0);
        slidingDialog0.ds(8, 0).UB(8);
        slidingDialog0.Kkkkkkkkkkkk(8, "");
        slidingDialog0.BM(s);
        slidingDialog0.BO(s1);
        slidingDialog0.dYK();
        return slidingDialog0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, String s, String s1) {

        final class dji.ui.utils.ViewUtils.2 implements OnEventListener {
            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, boolean z) {
        boolean z1;
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, arr_v, 0, 0);
        try {
            z1 = typedArray0.getBoolean(v, z);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        return z1;
    }

    public static void cr(View view0) {
    }

    public static void cs(View view0) {
    }

    public static void ct(View view0) {

        final class dji.ui.utils.ViewUtils.1 implements View.OnTouchListener {
            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
                return true;
            }
        }

    }

    class dji.ui.utils.ViewUtils.3 {
        static final int[] mTL;

        static {
        }
    }

}

