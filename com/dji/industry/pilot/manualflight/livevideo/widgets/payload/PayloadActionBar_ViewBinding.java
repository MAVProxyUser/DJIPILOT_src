package com.dji.industry.pilot.manualflight.livevideo.widgets.payload;

import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class PayloadActionBar_ViewBinding implements Unbinder {
    private PayloadActionBar fml;

    public PayloadActionBar_ViewBinding(PayloadActionBar payloadActionBar0) {
    }

    public PayloadActionBar_ViewBinding(PayloadActionBar payloadActionBar0, View view0) {
        this.fml = payloadActionBar0;
        payloadActionBar0.mPayLoadLayout = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A09F1, "field \'mPayLoadLayout\'", LinearLayout.class);  // id:payload_actionbar_content
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

