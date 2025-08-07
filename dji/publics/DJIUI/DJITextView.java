package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJITextView extends TextView implements DJIViewAnimShowInterface, DJIViewShowInterface {
    public static Typeface BOLD;
    public static Typeface DEMI;
    public static Typeface NBOLD;
    public static Typeface NLIGHT;
    public static final int TYPEFACE_BOLD;
    public static final int TYPEFACE_DEMI;
    public static final int TYPEFACE_NBOLD;
    public static final int TYPEFACE_NLIGHT;
    public static final int TYPEFACE_NONE;
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;
    public static Typeface face;

    public DJITextView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animGo() {
    }

    @Override  // dji.publics.interfaces.DJIViewAnimShowInterface
    public void animShow() {
    }

    public static Typeface getTypface(Context context0, int v) {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void go() {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void hide() {
    }

    public static void initTypeface(Context context0) {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void show() {
        if(this.getVisibility() != 0) {
            this.setVisibility(0);
        }
    }

    class dji.publics.DJIUI.DJITextView.1 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJITextView.1(DJITextView dJITextView0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }


    class dji.publics.DJIUI.DJITextView.2 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJITextView.2(DJITextView dJITextView0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
            DJITextView.this.animate().setListener(null);
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }
    }

}

