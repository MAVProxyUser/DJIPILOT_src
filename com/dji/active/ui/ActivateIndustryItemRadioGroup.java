package com.dji.active.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.widget.RadioGroup;
import com.dji.active.R.dimen;

public class ActivateIndustryItemRadioGroup extends RadioGroup {
    private int yC;

    public ActivateIndustryItemRadioGroup(Context context0) {
        super(context0);
        this.yC = this.getResources().getDimensionPixelSize(dimen.activate_industry_sub_item_margin);
    }

    public ActivateIndustryItemRadioGroup(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.widget.LinearLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getChildCount();
        int v5 = v2 - v;
        int v7 = 0;
        int v8 = 0;
        for(int v6 = 0; v6 < v4; ++v6) {
            View view0 = this.getChildAt(v6);
            if(view0.getVisibility() != 8) {
                int v9 = view0.getMeasuredWidth();
                int v10 = view0.getMeasuredHeight();
                v7 = v7 == 0 ? v9 : v7 + (this.yC + v9);
                int v11 = (this.yC + v10) * v8 + v10;
                if(v7 > v5) {
                    if(v6 != 0) {
                        ++v8;
                    }
                    if(v9 >= v5) {
                        v9 = v5;
                    }
                    v11 = (this.yC + v10) * v8 + v10;
                    v7 = v9;
                }
                view0.layout(v7 - v9, v11 - v10, v7, v11);
            }
        }
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getSize(v);
        int v3 = this.getChildCount();
        int v5 = 0;
        int v6 = 0;
        int v7 = 0;
        for(int v4 = 0; v4 < v3; ++v4) {
            View view0 = this.getChildAt(v4);
            if(view0.getVisibility() != 8) {
                view0.measure(0, 0);
                int v8 = view0.getMeasuredWidth();
                int v9 = view0.getMeasuredHeight();
                v6 = v6 == 0 ? v8 : v6 + (this.yC + v8);
                int v10 = (this.yC + v9) * v7 + v9;
                if(v6 > v2) {
                    if(v4 != 0) {
                        ++v7;
                    }
                    if(v8 >= v2) {
                        v8 = v2;
                    }
                    v6 = v8;
                    v5 = (this.yC + v9) * v7 + v9;
                }
                else {
                    v5 = v10;
                }
            }
        }
        this.setMeasuredDimension(v2, v5);
    }
}

