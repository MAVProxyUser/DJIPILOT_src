package com.dji.industry.pilot.filepicker.view;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class BreadCrumbs_ViewBinding implements Unbinder {
    private BreadCrumbs dqR;

    public BreadCrumbs_ViewBinding(BreadCrumbs breadCrumbs0) {
    }

    public BreadCrumbs_ViewBinding(BreadCrumbs breadCrumbs0, View view0) {
        this.dqR = breadCrumbs0;
        breadCrumbs0.mRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A0B59, "field \'mRecyclerView\'", RecyclerView.class);  // id:recycler_view
        breadCrumbs0.mCheckBox = (CheckBox)Utils.findRequiredViewAsType(view0, 0x7F0A024F, "field \'mCheckBox\'", CheckBox.class);  // id:checkbox
        breadCrumbs0.mSelectAlTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0C4E, "field \'mSelectAlTv\'", TextView.class);  // id:select_all_tv
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

