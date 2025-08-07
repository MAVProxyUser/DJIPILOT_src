package androidx.core.view;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.View;

public class DragStartHelper {
    public interface OnDragStartListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, DragStartHelper arg2);
    }

    private final OnDragStartListener Xb;
    private boolean Xc;
    private final View.OnLongClickListener Xd;
    private final View.OnTouchListener Xe;
    private int mLastTouchX;
    private int mLastTouchY;
    private final View mView;

    public DragStartHelper(View view0, OnDragStartListener dragStartHelper$OnDragStartListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public void detach() {
        this.mView.setOnLongClickListener(null);
        this.mView.setOnTouchListener(null);
    }

    public void hj() {
    }

    public boolean onLongClick(View view0) {
    }

    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    class androidx.core.view.DragStartHelper.1 implements View.OnLongClickListener {
        final DragStartHelper Xf;

        androidx.core.view.DragStartHelper.1(DragStartHelper dragStartHelper0) {
        }

        @Override  // android.view.View$OnLongClickListener
        public boolean onLongClick(View view0) {
            return this.Xf.onLongClick(view0);
        }
    }


    class androidx.core.view.DragStartHelper.2 implements View.OnTouchListener {
        final DragStartHelper Xf;

        androidx.core.view.DragStartHelper.2() {
            DragStartHelper.this = dragStartHelper0;
            super();
        }

        @Override  // android.view.View$OnTouchListener
        public boolean onTouch(View view0, MotionEvent motionEvent0) {
            return DragStartHelper.this.onTouch(view0, motionEvent0);
        }
    }

}

