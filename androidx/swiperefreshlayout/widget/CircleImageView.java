package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation.AnimationListener;
import android.widget.ImageView;

class CircleImageView extends ImageView {
    class OvalShadow extends OvalShape {
        private RadialGradient aKk;
        private Paint aKl;
        final CircleImageView aKm;

        OvalShadow(CircleImageView circleImageView0, int v) {
        }

        private void cj(int v) {
        }

        @Override  // android.graphics.drawable.shapes.OvalShape
        public void draw(Canvas canvas0, Paint paint0) {
        }

        @Override  // android.graphics.drawable.shapes.RectShape
        protected void onResize(float f, float f1) {
        }
    }

    private static final int aKc;
    private static final int aKd;
    private static final float aKe;
    private static final float aKf;
    private static final float aKg;
    private static final int aKh;
    private Animation.AnimationListener aKi;
    int aKj;

    CircleImageView(Context context0, int v) {
    }

    public void ci(int v) {
    }

    @Override  // android.view.View
    public void onAnimationEnd() {
    }

    @Override  // android.view.View
    public void onAnimationStart() {
    }

    @Override  // android.widget.ImageView
    protected void onMeasure(int v, int v1) {
    }

    private boolean pW() {
    }

    public void setAnimationListener(Animation.AnimationListener animation$AnimationListener0) {
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
    }
}

