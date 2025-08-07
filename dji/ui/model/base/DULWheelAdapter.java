package dji.ui.model.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import dji.thirdparty.spinnerwheel.adapters.AbstractWheelTextAdapter;
import dji.ui.R.color;

public class DULWheelAdapter extends AbstractWheelTextAdapter {
    private Object[] aIN;
    private int cfH;
    private int eor;
    private int eot;
    private int eou;
    private int eov;
    private int mDisableColor;
    private boolean mEnable;
    private final int[] mLN;

    public DULWheelAdapter(Context context0, Object[] arr_object) {
        super(context0);
        this.mLN = new int[]{0x80000000, 0x7FFFFFFF};
        this.eor = 0;
        this.cfH = 0;
        this.eot = 0;
        this.mDisableColor = 0;
        this.eou = 0x7FFFFFFF;
        this.eov = -1;
        this.mEnable = true;
        this.aIN = arr_object;
        this.eou = arr_object.length;
        this.eor = context0.getResources().getColor(color.red);
        this.cfH = context0.getResources().getColor(color.white);
        this.mDisableColor = context0.getResources().getColor(color.white);
        this.eot = context0.getResources().getColor(color.blue_highlight);
    }

    public void Vi(int v) {
    }

    public void Vj(int v) {
        this.eot = v;
    }

    public void Wwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    public void aKU() {
    }

    public void aKV() {
    }

    public void dA(int v, int v1) {
        if(v != this.mLN[0] || v1 != this.mLN[1]) {
            this.mLN[0] = v;
            this.mLN[1] = v1;
            this.notifyDataChangedEvent();
        }
    }

    @Override  // dji.thirdparty.spinnerwheel.adapters.AbstractWheelTextAdapter
    public View getEmptyItem(View view0, ViewGroup viewGroup0) {
        return null;
    }

    @Override  // dji.thirdparty.spinnerwheel.adapters.AbstractWheelTextAdapter
    public View getItem(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.adapters.AbstractWheelTextAdapter
    public CharSequence getItemText(int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.adapters.WheelViewAdapter
    public int getItemsCount() {
    }

    private TextView getTextView(View view0, int v) {
        return (TextView)view0.findViewById(v);
    }

    private View getView(int v, ViewGroup viewGroup0) {
    }

    public void pq(int v) {
        if(this.eov != v) {
            this.eov = v;
            this.notifyDataChangedEvent();
        }
    }

    public void pr(int v) {
    }

    public void setEnable(boolean z) {
    }
}

