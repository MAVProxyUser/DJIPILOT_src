package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import com.dji.industry.pandora.R.color;
import java.util.Collection;

public class SpinnerWidget extends Spinner implements AdapterView.OnItemSelectedListener {
    ArrayAdapter coE;
    private int coF;
    private AdapterView.OnItemSelectedListener coG;

    public SpinnerWidget(Context context0) {
    }

    public SpinnerWidget(Context context0, int v) {
        this(context0, null, 0, v);
    }

    public SpinnerWidget(Context context0, AttributeSet attributeSet0) {
    }

    public SpinnerWidget(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, 1);
    }

    public SpinnerWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerWidget spinnerWidget0) {
    }

    public void de(String s) {
    }

    public String getCurrentEntry() {
    }

    public void iL(int v) {
    }

    public String iM(int v) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class com.dji.industry.pandora.uikit.widget.SpinnerWidget.1 extends ArrayAdapter {
            final SpinnerWidget coH;

            com.dji.industry.pandora.uikit.widget.SpinnerWidget.1(SpinnerWidget spinnerWidget0, Context context0, int v) {
            }

            private boolean Wwwwwwwwwwwwwwwwww(TextView textView0) {
            }

            @Override  // android.widget.ArrayAdapter
            public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
                View view1 = (TextView)super.getDropDownView(v, view0, viewGroup0);
                if(view1 != null) {
                    if(v != 0 && (this.Wwwwwwwwwwwwwwwwww(((TextView)view1)))) {
                        Drawable drawable0 = ((TextView)view1).getCompoundDrawables()[2].mutate();
                        drawable0.setAlpha(0);
                        ((TextView)view1).setCompoundDrawables(null, null, drawable0, null);
                    }
                    if(SpinnerWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.coH) == v) {
                        ((TextView)view1).setTextColor(this.getContext().getResources().getColor(color.dic_color_c10_sea_blue));
                        return view1;
                    }
                    ((TextView)view1).setTextColor(-1);
                }
                return view1;
            }

            @Override  // android.widget.ArrayAdapter
            public View getView(int v, View view0, ViewGroup viewGroup0) {
                View view1 = super.getView(v, view0, viewGroup0);
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
                viewGroup$LayoutParams0.width = this.coH.getMeasuredWidth();
                return view1;
            }
        }

    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    public void setEntries(Collection collection0) {
    }

    @Override  // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        this.coG = adapterView$OnItemSelectedListener0;
    }
}

