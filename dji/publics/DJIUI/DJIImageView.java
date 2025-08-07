package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJIImageView extends ImageView implements DJIViewAnimShowInterface, DJIViewShowInterface {
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;

    public DJIImageView(Context context0) {
    }

    public DJIImageView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animGo() {
        this.animate().alpha(0.0f).setDuration(300L).setListener(this.animGoListener).start();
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
        if(this.getVisibility() != 0) {
            this.setVisibility(0);
        }
    }

    class dji.publics.DJIUI.DJIImageView.1 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIImageView.1(DJIImageView dJIImageView0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }


    class dji.publics.DJIUI.DJIImageView.2 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIImageView.2() {
            DJIImageView.this = dJIImageView0;
            super();
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
            DJIImageView.this.show();
        }
    }

}

