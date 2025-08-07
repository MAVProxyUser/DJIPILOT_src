package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJILinearLayout extends LinearLayout implements DJIViewAnimShowInterface, DJIViewShowInterface {
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;

    public DJILinearLayout(Context context0) {
        super(context0);
        this.animGoListener = new AnimatorListenerAdapter() {
            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        };
        this.animShowListener = new AnimatorListenerAdapter() {
            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        };
    }

    public DJILinearLayout(Context context0, AttributeSet attributeSet0) {
    }

    public DJILinearLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animGo() {
        this.animate().alpha(0.0f).setDuration(300L).setListener(this.animGoListener).start();
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animShow() {
        this.animate().alpha(1.0f).setDuration(300L).setListener(this.animShowListener).start();
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void go() {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void hide() {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void show() {
    }
}

