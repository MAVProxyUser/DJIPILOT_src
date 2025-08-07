package com.dji.active.wm100;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.dji.active.ActivateStatusListener;
import com.dji.active.ui.MainTopViewControl;

public class FlightSafeWebView extends RelativeLayout implements ActivateStatusListener {
    public MainTopViewControl bJH;
    WebView bOq;

    public FlightSafeWebView(Context context0) {
    }

    public FlightSafeWebView(Context context0, AttributeSet attributeSet0) {
    }

    public FlightSafeWebView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FF() {
        this.bJH.Ht();
        return false;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FG() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FH() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FI() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FJ() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FK() {
        return true;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FL() {
    }

    public void Ik() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class com.dji.active.wm100.FlightSafeWebView.1 implements View.OnClickListener {
            final FlightSafeWebView bPa;

            com.dji.active.wm100.FlightSafeWebView.1(FlightSafeWebView flightSafeWebView0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // com.dji.active.ActivateStatusListener
    public void onPause() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void setMainTopViewControl(MainTopViewControl mainTopViewControl0) {
    }
}

