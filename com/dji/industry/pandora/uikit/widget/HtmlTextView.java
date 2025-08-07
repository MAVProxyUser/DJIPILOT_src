package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.Html;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

public class HtmlTextView extends AppCompatTextView {
    public HtmlTextView(Context context0) {
    }

    public HtmlTextView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public HtmlTextView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(Build.VERSION.SDK_INT >= 24) {
            this.setText(Html.fromHtml(this.getText().toString(), 0));
            return;
        }
        this.setText(Html.fromHtml(this.getText().toString()));
    }
}

