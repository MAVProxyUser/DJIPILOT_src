package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ExpandableListView;
import android.widget.LinearLayout.LayoutParams;

public class CityExpandView extends ExpandableListView {
    public CityExpandView(Context context0) {
        this(context0, null);
    }

    public CityExpandView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, -1);
        this.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
    }

    @Override  // android.widget.ListView
    protected void onMeasure(int v, int v1) {
    }
}

