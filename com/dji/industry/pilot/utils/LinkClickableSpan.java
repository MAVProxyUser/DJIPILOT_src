package com.dji.industry.pilot.utils;

import android.content.Context;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;

public class LinkClickableSpan extends ClickableSpan {
    private WeakReference bOJ;
    private String url;

    public LinkClickableSpan(Context context0, String s) {
    }

    @Override  // android.text.style.ClickableSpan
    public void onClick(View view0) {
    }
}

