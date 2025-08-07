package com.dji.industry.pilot.speaker.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class ImportResultView_ViewBinding implements Unbinder {
    private ImportResultView gof;

    public ImportResultView_ViewBinding(ImportResultView importResultView0) {
    }

    public ImportResultView_ViewBinding(ImportResultView importResultView0, View view0) {
        this.gof = importResultView0;
        importResultView0.mTitleView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0F84, "field \'mTitleView\'", TextView.class);  // id:title
        importResultView0.mSuccessCountView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0EE0, "field \'mSuccessCountView\'", TextView.class);  // id:success_count
        importResultView0.mIconView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A059D, "field \'mIconView\'", ImageView.class);  // id:icon
        importResultView0.mRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A0B59, "field \'mRecyclerView\'", RecyclerView.class);  // id:recycler_view
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

