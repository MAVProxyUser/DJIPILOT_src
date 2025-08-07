package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable2.AnimationCallback;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

public interface Animatable2Compat extends Animatable {
    public static abstract class AnimationCallback {
        Animatable2.AnimationCallback aSk;

        public void onAnimationEnd(Drawable drawable0) {
        }

        public void onAnimationStart(Drawable drawable0) {
        }

        Animatable2.AnimationCallback qQ() {

            class androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback.1 extends Animatable2.AnimationCallback {
                final AnimationCallback aSl;

                androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback.1(AnimationCallback animatable2Compat$AnimationCallback0) {
                }

                @Override  // android.graphics.drawable.Animatable2$AnimationCallback
                public void onAnimationEnd(Drawable drawable0) {
                }

                @Override  // android.graphics.drawable.Animatable2$AnimationCallback
                public void onAnimationStart(Drawable drawable0) {
                }
            }

        }
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationCallback arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationCallback arg1);

    void clearAnimationCallbacks();
}

