package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJIView extends View implements DJIViewAnimShowInterface, DJIViewShowInterface {
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;

    public DJIView(Context context0) {
    }

    public DJIView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animGo() {
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animShow() {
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

    class dji.publics.DJIUI.DJIView.1 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIView.1(DJIView dJIView0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
            DJIView.this.go();
            DJIView.this.animate().setListener(null);
        }
    }


    class dji.publics.DJIUI.DJIView.2 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIView.2(DJIView dJIView0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }
    }

}

