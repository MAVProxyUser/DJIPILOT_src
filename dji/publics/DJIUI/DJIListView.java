package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ListView;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJIListView extends ListView implements DJIViewAnimShowInterface, DJIViewShowInterface {
    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;

    public DJIListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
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
}

