package com.dji.industry.pandora.uikit.bubbleview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

public class LeBubbleTextView extends LeBubbleView implements Runnable {
    private TextView cff;

    public LeBubbleTextView(Context context0) {
        super(context0);
    }

    public LeBubbleTextView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public LeBubbleTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1, float f1, String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    public String getBubbleText() {
        return this.cff.getText().toString();
    }

    public TextView getContentTextView() {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    public void setBubbleText(String s) {
    }
}

