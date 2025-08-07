package dji.publics.DJIUI;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import dji.publics.interfaces.DJIViewAnimShowInterface;
import dji.publics.interfaces.DJIViewShowInterface;

public class DJIRelativeLayout extends RelativeLayout implements DJIViewAnimShowInterface, DJIViewShowInterface {
    public interface OnResizeListener {
        void onResizeChanged(int arg1, int arg2, int arg3, int arg4);
    }

    private AnimatorListenerAdapter animGoListener;
    private AnimatorListenerAdapter animShowListener;
    private OnResizeListener resizeListener;

    public DJIRelativeLayout(Context context0) {
    }

    public DJIRelativeLayout(Context context0, AttributeSet attributeSet0) {
    }

    public DJIRelativeLayout(Context context0, AttributeSet attributeSet0, int v) {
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

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setOnResizeListener(OnResizeListener dJIRelativeLayout$OnResizeListener0) {
    }

    @Override  // dji.publics.interfaces.DJIViewShowInterface
    public void show() {
    }

    class dji.publics.DJIUI.DJIRelativeLayout.1 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIRelativeLayout.1(DJIRelativeLayout dJIRelativeLayout0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }


    class dji.publics.DJIUI.DJIRelativeLayout.2 extends AnimatorListenerAdapter {
        dji.publics.DJIUI.DJIRelativeLayout.2(DJIRelativeLayout dJIRelativeLayout0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
            DJIRelativeLayout.this.show();
        }
    }

}

