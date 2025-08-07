package com.dji.industry.pilot.homepage.widget;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class XT2NotSupportDialog_ViewBinding implements Unbinder {
    private XT2NotSupportDialog eMw;

    public XT2NotSupportDialog_ViewBinding(XT2NotSupportDialog xT2NotSupportDialog0) {
    }

    public XT2NotSupportDialog_ViewBinding(XT2NotSupportDialog xT2NotSupportDialog0, View view0) {
        this.eMw = xT2NotSupportDialog0;
        xT2NotSupportDialog0.mContentTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A02DE, "field \'mContentTv\'", TextView.class);  // id:content_tv
        xT2NotSupportDialog0.mCancelTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A022B, "field \'mCancelTv\'", TextView.class);  // id:cancel_tv
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        XT2NotSupportDialog xT2NotSupportDialog0 = this.eMw;
        if(xT2NotSupportDialog0 != null) {
            this.eMw = null;
            xT2NotSupportDialog0.mContentTv = null;
            xT2NotSupportDialog0.mCancelTv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

