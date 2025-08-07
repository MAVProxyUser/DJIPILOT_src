package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJIImageButton extends ImageButton implements DJIViewAnimShowInterface, DJIViewShowInterface {
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;

    public DJIImageButton(Context context0) {
    }

    public DJIImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public DJIImageButton(Context context0, AttributeSet attributeSet0, int v) {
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
        if(this.getVisibility() != 4) {
            this.setVisibility(4);
        }
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void show() {
    }

    class dji.publics.DJIUI.DJIImageButton.1 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIImageButton.1(DJIImageButton dJIImageButton0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }


    class dji.publics.DJIUI.DJIImageButton.2 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIImageButton.2(DJIImageButton dJIImageButton0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }
    }

}

