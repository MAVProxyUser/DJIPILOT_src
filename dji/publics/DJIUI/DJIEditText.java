package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJIEditText extends EditText implements DJIViewAnimShowInterface, DJIViewShowInterface {
    public static final int TYPEFACE_BOLD;
    public static final int TYPEFACE_DEMI;
    public static final int TYPEFACE_NBOLD;
    public static final int TYPEFACE_NLIGHT;
    public static final int TYPEFACE_NONE;
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;

    public DJIEditText(Context context0) {
    }

    public DJIEditText(Context context0, AttributeSet attributeSet0) {
    }

    public DJIEditText(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.animGoListener = new AnimatorListenerAdapter() {
            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        };
        this.animShowListener = new AnimatorListenerAdapter() {
            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                DJIEditText.this.animate().setListener(null);
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        };
        this.initTypeface(context0, attributeSet0);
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

    private void initTypeface(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void show() {
    }
}

