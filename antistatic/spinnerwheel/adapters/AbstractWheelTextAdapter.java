package antistatic.spinnerwheel.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public abstract class AbstractWheelTextAdapter extends AbstractWheelAdapter {
    public static final int DEFAULT_TEXT_COLOR;
    public static final int DEFAULT_TEXT_SIZE;
    public static final int LABEL_COLOR;
    protected static final int NO_RESOURCE;
    public static final int TEXT_VIEW_ITEM_RESOURCE;
    protected Context context;
    protected int emptyItemResourceId;
    protected LayoutInflater inflater;
    protected int itemResourceId;
    protected int itemTextResourceId;
    private int textColor;
    private int textSize;
    private Typeface textTypeface;

    protected AbstractWheelTextAdapter(Context context0) {
    }

    protected AbstractWheelTextAdapter(Context context0, int v) {
        this(context0, v, 0);
    }

    protected AbstractWheelTextAdapter(Context context0, int v, int v1) {
    }

    protected void configureTextView(TextView textView0) {
    }

    @Override  // antistatic.spinnerwheel.adapters.AbstractWheelAdapter
    public View getEmptyItem(View view0, ViewGroup viewGroup0) {
        if(view0 == null) {
            view0 = this.getView(this.emptyItemResourceId, viewGroup0);
        }
        if((view0 instanceof TextView)) {
            this.configureTextView(((TextView)view0));
        }
        return view0;
    }

    public int getEmptyItemResource() {
    }

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public View getItem(int v, View view0, ViewGroup viewGroup0) {
    }

    public int getItemResource() {
    }

    protected abstract CharSequence getItemText(int arg1);

    public int getItemTextResource() {
    }

    public int getTextColor() {
    }

    public int getTextSize() {
    }

    private TextView getTextView(View view0, int v) {
    }

    private View getView(int v, ViewGroup viewGroup0) {
    }

    public void setEmptyItemResource(int v) {
    }

    public void setItemResource(int v) {
    }

    public void setItemTextResource(int v) {
    }

    public void setTextColor(int v) {
        this.textColor = v;
    }

    public void setTextSize(int v) {
    }

    public void setTextTypeface(Typeface typeface0) {
    }
}

