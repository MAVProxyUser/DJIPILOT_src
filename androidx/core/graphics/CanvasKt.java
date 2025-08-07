package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class CanvasKt {
    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, float f2, float f3, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(canvas0, "$this$withClip");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "block");
        int v = canvas0.save();
        canvas0.clipRect(f, f1, f2, f3);
        try {
            function10.invoke(canvas0);
        }
        catch(Throwable throwable0) {
            canvas0.restoreToCount(v);
            throw throwable0;
        }
        canvas0.restoreToCount(v);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, Function1 function10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, float f2, float f3, Function1 function10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, float f2, float f3, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, float f2, Function1 function10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, float f2, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, Function1 function10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, float f, float f1, Function1 function10, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, int v3, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Function1 function10) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(canvas0, "$this$withMatrix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(matrix0, "matrix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "block");
        int v = canvas0.save();
        canvas0.concat(matrix0);
        try {
            function10.invoke(canvas0);
        }
        catch(Throwable throwable0) {
            canvas0.restoreToCount(v);
            throw throwable0;
        }
        canvas0.restoreToCount(v);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Matrix matrix0, Function1 function10, int v, Object object0) {
        if((v & 1) != 0) {
            matrix0 = new Matrix();
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(canvas0, "$this$withMatrix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(matrix0, "matrix");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "block");
        int v1 = canvas0.save();
        canvas0.concat(matrix0);
        try {
            function10.invoke(canvas0);
        }
        catch(Throwable throwable0) {
            canvas0.restoreToCount(v1);
            throw throwable0;
        }
        canvas0.restoreToCount(v1);
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Path path0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Rect rect0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RectF rectF0, Function1 function10) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Function1 function10) {
    }
}

