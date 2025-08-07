package androidx.appcompat.widget;

import android.view.MotionEvent;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnTouchListener;
import android.view.View;
import androidx.appcompat.view.menu.ShowableListMenu;

public abstract class ForwardingListener implements View.OnAttachStateChangeListener, View.OnTouchListener {
    class DisallowIntercept implements Runnable {
        final ForwardingListener pe;

        DisallowIntercept(ForwardingListener forwardingListener0) {
        }

        @Override
        public void run() {
        }
    }

    class TriggerLongPress implements Runnable {
        final ForwardingListener pe;

        TriggerLongPress(ForwardingListener forwardingListener0) {
        }

        @Override
        public void run() {
        }
    }

    private final float oT;
    private final int oU;
    private final int oV;
    final View oW;
    private Runnable oX;
    private Runnable oY;
    private boolean oZ;
    private int pb;
    private final int[] pd;

    public ForwardingListener(View view0) {
    }

    private void L() {
    }

    void M() {
    }

    protected boolean Ssssssssss() {
    }

    public abstract ShowableListMenu Sssssssssss();

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1, float f2) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
        view0.getLocationOnScreen(this.pd);
        motionEvent0.offsetLocation(((float)(-this.pd[0])), ((float)(-this.pd[1])));
        return true;
    }

    protected boolean Xxxxxxx() {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
    }
}

