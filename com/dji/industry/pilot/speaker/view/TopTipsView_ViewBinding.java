package com.dji.industry.pilot.speaker.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class TopTipsView_ViewBinding implements Unbinder {
    private TopTipsView gog;

    public TopTipsView_ViewBinding(TopTipsView topTipsView0) {
    }

    public TopTipsView_ViewBinding(TopTipsView topTipsView0, View view0) {
        this.gog = topTipsView0;
        topTipsView0.mContentTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A02D3, "field \'mContentTv\'", TextView.class);  // id:content
        topTipsView0.mIconIv = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A059D, "field \'mIconIv\'", ImageView.class);  // id:icon
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

