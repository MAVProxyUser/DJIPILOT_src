package com.dji.industry.pandora.uikit.widget.cell;

import android.widget.BaseAdapter;
import java.util.LinkedHashMap;

public interface ITabSpinner {
    void Xxxx(int arg1, int arg2);

    BaseAdapter getAdapter();

    LinkedHashMap getTabKeyValueMap();

    void setAdapter(BaseAdapter arg1);

    void setContent(int arg1);

    void setOnTabListItemClickListener(OnTabListItemClickListener arg1);

    void setTabKeyValueMap(LinkedHashMap arg1);
}

