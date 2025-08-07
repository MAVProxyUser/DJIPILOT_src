package antistatic.spinnerwheel.adapters;

import android.content.Context;

public class NumericWheelAdapter extends AbstractWheelTextAdapter {
    public static final int DEFAULT_MAX_VALUE;
    private static final int DEFAULT_MIN_VALUE;
    private String format;
    private int maxValue;
    private int minValue;

    public NumericWheelAdapter(Context context0) {
    }

    public NumericWheelAdapter(Context context0, int v, int v1) {
    }

    public NumericWheelAdapter(Context context0, int v, int v1, String s) {
    }

    @Override  // antistatic.spinnerwheel.adapters.AbstractWheelTextAdapter
    public CharSequence getItemText(int v) {
    }

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public int getItemsCount() {
    }

    public void setMaxValue(int v) {
        this.maxValue = v;
        this.notifyDataInvalidatedEvent();
    }

    public void setMinValue(int v) {
    }
}

