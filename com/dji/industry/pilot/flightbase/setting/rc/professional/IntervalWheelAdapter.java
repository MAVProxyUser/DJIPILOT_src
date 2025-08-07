package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import antistatic.spinnerwheel.adapters.AbstractWheelTextAdapter;

public class IntervalWheelAdapter extends AbstractWheelTextAdapter {
    private Object[] aIN;
    private int cfH;
    private final int[] eoq;
    private int eor;
    private int eot;
    private int eou;
    private int eov;
    private int mDisableColor;
    private boolean mEnable;

    public IntervalWheelAdapter(Context context0, Object[] arr_object) {
    }

    public void Wwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    public void aKU() {
    }

    public void aKV() {
        if(this.eoq[0] != 0x80000000 || this.eoq[1] != 0x7FFFFFFF) {
            this.eoq[0] = 0x80000000;
            this.eoq[1] = 0x7FFFFFFF;
            this.notifyDataChangedEvent();
        }
    }

    public int aKW() {
    }

    public void e(int v, int v1) {
    }

    @Override  // antistatic.spinnerwheel.adapters.AbstractWheelTextAdapter
    public View getEmptyItem(View view0, ViewGroup viewGroup0) {
    }

    @Override  // antistatic.spinnerwheel.adapters.AbstractWheelTextAdapter
    public View getItem(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // antistatic.spinnerwheel.adapters.AbstractWheelTextAdapter
    public CharSequence getItemText(int v) {
    }

    @Override  // antistatic.spinnerwheel.adapters.WheelViewAdapter
    public int getItemsCount() {
    }

    private TextView getTextView(View view0, int v) {
    }

    private View getView(int v, ViewGroup viewGroup0) {
    }

    public void pq(int v) {
    }

    public void pr(int v) {
    }

    public void setEnable(boolean z) {
    }
}

