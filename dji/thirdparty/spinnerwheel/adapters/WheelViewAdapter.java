package dji.thirdparty.spinnerwheel.adapters;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;

public interface WheelViewAdapter {
    View getEmptyItem(View arg1, ViewGroup arg2);

    View getItem(int arg1, View arg2, ViewGroup arg3);

    int getItemsCount();

    void registerDataSetObserver(DataSetObserver arg1);

    void unregisterDataSetObserver(DataSetObserver arg1);
}

