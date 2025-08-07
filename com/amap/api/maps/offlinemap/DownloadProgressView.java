package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;

public class DownloadProgressView extends View {
    private String a;
    private int b;
    private int c;
    private float d;
    private float e;
    private TextPaint f;
    private TextPaint g;
    private float h;
    private float i;

    public DownloadProgressView(Context context0) {
    }

    public DownloadProgressView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0xFFFF0000;
        this.c = 0xFFFF0000;
        this.d = 0.0f;
        this.e = 0.6f;
        this.a(attributeSet0, 0);
    }

    public DownloadProgressView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void a() {
    }

    private void a(AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    public void setProgress(int v) {
    }
}

