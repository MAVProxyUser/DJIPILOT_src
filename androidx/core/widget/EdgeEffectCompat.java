package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.widget.EdgeEffect;

public final class EdgeEffectCompat {
    private EdgeEffect aca;

    @Deprecated
    public EdgeEffectCompat(Context context0) {
        this.aca = new EdgeEffect(context0);
    }

    public boolean Kkkkkkkkkkkkkkkkkk(float f) {
    }

    public boolean Wwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEffect edgeEffect0, float f, float f1) {
        if(Build.VERSION.SDK_INT >= 21) {
            edgeEffect0.onPull(f, f1);
            return;
        }
        edgeEffect0.onPull(f);
    }

    @Deprecated
    public boolean draw(Canvas canvas0) {
        return this.aca.draw(canvas0);
    }

    public void finish() {
    }

    public boolean isFinished() {
    }

    @Deprecated
    public boolean iz() {
        this.aca.onRelease();
        return this.aca.isFinished();
    }

    public void setSize(int v, int v1) {
    }

    public boolean tooSimple(int v) {
    }
}

