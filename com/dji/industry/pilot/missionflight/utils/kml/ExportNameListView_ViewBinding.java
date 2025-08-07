package com.dji.industry.pilot.missionflight.utils.kml;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class ExportNameListView_ViewBinding implements Unbinder {
    private ExportNameListView fLK;

    public ExportNameListView_ViewBinding(ExportNameListView exportNameListView0) {
        this(exportNameListView0, exportNameListView0);
    }

    public ExportNameListView_ViewBinding(ExportNameListView exportNameListView0, View view0) {
        this.fLK = exportNameListView0;
        exportNameListView0.mNameListView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A0398, "field \'mNameListView\'", RecyclerView.class);  // id:exist_name_list
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

