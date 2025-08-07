package antistatic.spinnerwheel.adapters;

import android.content.Context;

public class ArrayWheelAdapter extends AbstractWheelTextAdapter {
    private Object[] items;

    public ArrayWheelAdapter(Context context0, Object[] arr_object) {
    }

    @Override  // antistatic.spinnerwheel.adapters.AbstractWheelTextAdapter
    public CharSequence getItemText(int v) {
    }

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public int getItemsCount() {
        return this.items.length;
    }
}

