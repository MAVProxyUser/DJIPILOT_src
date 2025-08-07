package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;

public class SwipeListView extends ListView {
    class MoveHandler extends Handler {
        int aBC;
        int aBE;
        int gWi;
        private boolean gWj;
        final SwipeListView gWk;
        View view;

        MoveHandler() {
            this.gWi = 0;
            this.gWj = false;
        }

        private void bSP() {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private final String TAG;
    private float faw;
    private float fax;
    private Boolean gWc;
    private View gWd;
    private View gWe;
    private int gWf;
    private final int gWg;
    private boolean gWh;
    private final int mDuration;

    public SwipeListView(Context context0) {
    }

    public SwipeListView(Context context0, AttributeSet attributeSet0) {
    }

    public SwipeListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Illlllllllllllllllll(float f, float f1) {
        if(((Math.abs(f) > 30.0f)) && ((Math.abs(f) > Math.abs(f1) * 2.0f))) {
            this.gWc = Boolean.valueOf(true);
            return true;
        }
        if(((Math.abs(f1) > 30.0f)) && ((Math.abs(f1) > Math.abs(f) * 2.0f))) {
            this.gWc = Boolean.valueOf(false);
            return true;
        }
        return false;
    }

    private boolean aG(float f) {
        return f < ((float)(this.getWidth() - this.gWf));
    }

    private void bP(View view0) {
    }

    private void bQ(View view0) {
    }

    private void bSN() {
        View view0 = this.gWe;
        if(view0 != null) {
            view0.setPressed(false);
        }
        this.setPressed(false);
        this.refreshDrawableState();
    }

    public void bSO() {
    }

    public int getRightViewWidth() {
    }

    @Override  // android.widget.AbsListView
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    public void setRightViewWidth(int v) {
    }
}

