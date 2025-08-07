package com.dji.active.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.active.R.color;
import com.dji.active.R.id;
import com.dji.active.R.layout;
import com.dji.active.R.styleable;

public class ActivateIndustryItemWidget extends LinearLayout implements View.OnClickListener {
    public interface OnSelectListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryItemWidget arg1, boolean arg2);
    }

    private ImageView bKZ;
    private TextView bLa;
    private ImageView bLb;
    private OnSelectListener bLc;

    public ActivateIndustryItemWidget(Context context0) {
        this(context0, null);
    }

    public ActivateIndustryItemWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateIndustryItemWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(layout.activate_industry_info_image, this);
        this.setOrientation(1);
        this.bKZ = (ImageView)this.findViewById(id.activate_statement_industry_icon);
        this.bLa = (TextView)this.findViewById(id.activate_statement_industry_name);
        this.bLb = (ImageView)this.findViewById(id.activate_statement_industry_triangle);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.ActivateIndustryInfo, v, 0);
        if(typedArray0.hasValue(styleable.ActivateIndustryInfo_icon)) {
            this.bKZ.setImageDrawable(typedArray0.getDrawable(styleable.ActivateIndustryInfo_icon));
        }
        if(typedArray0.hasValue(styleable.ActivateIndustryInfo_name)) {
            this.bLa.setText(typedArray0.getString(styleable.ActivateIndustryInfo_name));
        }
        typedArray0.recycle();
        this.bLa.setTextColor(this.getResources().getColor(color.active_black));
        this.setOnClickListener(this);
    }

    @Override  // android.view.View
    public boolean isSelected() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void setOnSelectListener(OnSelectListener activateIndustryItemWidget$OnSelectListener0) {
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
    }

    private void updateView(boolean z) {
    }
}

