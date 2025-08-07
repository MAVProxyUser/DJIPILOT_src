package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ListView;

public class DownLoadListView extends ListView {
    public DownLoadListView(Context context0) {
    }

    public DownLoadListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
    }

    @Override  // android.widget.ListView
    protected void onMeasure(int v, int v1) {
    }
}

