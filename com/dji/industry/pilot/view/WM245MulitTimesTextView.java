package com.dji.industry.pilot.view;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.dji.industry.pilot.common.event.SimpleEvent;

public class WM245MulitTimesTextView extends AppCompatTextView {
    private static final int gKr;
    private static final long gKs;
    private TextView gKt;
    private boolean gKu;
    private Handler mHandler;

    public WM245MulitTimesTextView(Context context0) {
    }

    public WM245MulitTimesTextView(Context context0, AttributeSet attributeSet0) {
    }

    public WM245MulitTimesTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aSU() {
        this.mHandler = new Handler(new Handler.Callback() {
            final WM245MulitTimesTextView gKv;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
                if(message0.what == 0) {
                    this.gKv.setVisibility(8);
                    this.gKv.gKu = false;
                }
                return false;
            }
        });
    }

    public void init() {
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.TextView
    protected void onDraw(Canvas canvas0) {
    }

    public void onEventCameraZoomManual(SimpleEvent simpleEvent0) {
    }

    public void onEventFocalLength(SimpleEvent simpleEvent0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatTextView
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.appcompat.widget.AppCompatTextView
    public void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super.setLayoutParams(viewGroup$LayoutParams0);
        this.gKt.setLayoutParams(viewGroup$LayoutParams0);
    }
}

