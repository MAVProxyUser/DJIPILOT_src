package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.core.view.ViewCompat;
import com.dji.industry.pandora.R.color;
import com.dji.industry.pandora.R.drawable;
import com.dji.industry.pandora.R.id;
import com.dji.industry.pandora.R.layout;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.dji.industry.pandora.utils.AndUtil;

public class SwitcherCell extends DividerConstraintLayout {
    public interface OnCheckedChangedListener {
        void onCheckedChanged(SwitcherCell arg1, boolean arg2);
    }

    protected TextView cpJ;
    protected TextView cpv;
    protected ToggleButton cqh;
    private OnCheckedChangedListener cqi;
    protected TextView mTitle;

    public SwitcherCell(Context context0) {
    }

    public SwitcherCell(Context context0, AttributeSet attributeSet0) {
    }

    public SwitcherCell(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        LayoutInflater.from(context0).inflate(layout.cell_switcher_layout, this, true);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.SwitcherCell, v, 0);
        this.cqh = (ToggleButton)this.findViewById(id.toggle_switcher);
        this.cpv = (TextView)this.findViewById(id.summary);
        this.mTitle = (TextView)this.findViewById(id.title);
        this.cpJ = (TextView)this.findViewById(id.desc);
        if(typedArray0.hasValue(styleable.SwitcherCell_title)) {
            this.mTitle.setText(typedArray0.getString(styleable.SwitcherCell_title));
        }
        else {
            this.mTitle.setVisibility(8);
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_titleTextSize)) {
            this.mTitle.setTextSize(0, typedArray0.getDimension(styleable.SwitcherCell_titleTextSize, 16.0f));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_titleColor)) {
            TextView textView0 = this.mTitle;
            int v1 = this.getResources().getColor(color.dic_color_c24_white_Transparent6);
            textView0.setTextColor(typedArray0.getColor(styleable.SwitcherCell_titleColor, v1));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_summary)) {
            this.cpv.setText(typedArray0.getString(styleable.SwitcherCell_summary));
        }
        else {
            this.cpv.setVisibility(8);
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_summaryTextSize)) {
            this.cpv.setTextSize(0, typedArray0.getDimension(styleable.SwitcherCell_summaryTextSize, 14.0f));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_summaryColor)) {
            TextView textView1 = this.cpv;
            int v2 = this.getResources().getColor(color.dic_color_c8_white);
            textView1.setTextColor(typedArray0.getColor(styleable.SwitcherCell_summaryColor, v2));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_desc)) {
            this.cpJ.setText(typedArray0.getString(styleable.SwitcherCell_desc));
        }
        else {
            this.cpJ.setVisibility(8);
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_descColor)) {
            TextView textView2 = this.cpJ;
            int v3 = this.getResources().getColor(color.dic_color_c24_white_Transparent6);
            textView2.setTextColor(typedArray0.getColor(styleable.SwitcherCell_descColor, v3));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_checked)) {
            this.cqh.setChecked(typedArray0.getBoolean(styleable.SwitcherCell_checked, false));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_switchToggleBg)) {
            this.cqh.setBackgroundResource(typedArray0.getResourceId(styleable.SwitcherCell_switchToggleBg, drawable.toggle_green_selector));
        }
        if(typedArray0.hasValue(styleable.SwitcherCell_layout)) {
            int v4 = typedArray0.getResourceId(styleable.SwitcherCell_layout, 0);
            if(v4 > 0) {
                this.addView(LayoutInflater.from(context0).inflate(v4, null));
            }
        }
        typedArray0.recycle();
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, false);
        this.cqh.setOnCheckedChangeListener(new -..Lambda.SwitcherCell.Mvp-MOoarfTgclBiB_Ko0ycfAV8(this));
        this.setMinHeight(((int)AndUtil.TD()));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    public void az(boolean z) {
    }

    public void dm(String s) {
    }

    public boolean isChecked() {
    }

    public static void lambda$Mvp-MOoarfTgclBiB_Ko0ycfAV8(SwitcherCell switcherCell0, CompoundButton compoundButton0, boolean z) {
        switcherCell0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compoundButton0, z);
    }

    public void setChecked(boolean z) {
    }

    public void setOnCheckedChangedListener(OnCheckedChangedListener switcherCell$OnCheckedChangedListener0) {
    }

    public void setToggleEnabled(boolean z) {
    }
}

