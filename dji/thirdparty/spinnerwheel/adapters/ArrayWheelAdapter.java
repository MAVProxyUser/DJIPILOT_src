package dji.thirdparty.spinnerwheel.adapters;

import android.content.Context;

public class ArrayWheelAdapter extends AbstractWheelTextAdapter {
    private Object[] items;

    public ArrayWheelAdapter(Context context0, Object[] arr_object) {
    }

    @Override  // dji.thirdparty.spinnerwheel.adapters.AbstractWheelTextAdapter
    public CharSequence getItemText(int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.adapters.WheelViewAdapter
    public int getItemsCount() {
        return this.items.length;
    }
}

