package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pandora.R.drawable;
import com.dji.industry.pandora.R.layout;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.layout.RoundedLinearLayout;
import com.dji.industry.pandora.utils.AndUtil;
import java.util.ArrayList;
import java.util.List;

public class TabModeWidget extends RoundedLinearLayout implements View.OnClickListener {
    public interface OnTabChangeListener {
        void onTabChanged(int arg1, int arg2);
    }

    public class TabBuilder {
        int background;
        String coZ;
        final TabModeWidget cpa;
        int textColor;
        int textSize;

        public TextView Tj() {
            TextView textView0 = (TextView)LayoutInflater.from(TabModeWidget.this.getContext()).inflate(layout.widget_tab_item, null);
            textView0.setText(this.coZ);
            textView0.setTextColor(this.textColor);
            textView0.setBackgroundColor(this.background);
            return textView0;
        }

        public TabBuilder df(String s) {
        }

        public TabBuilder iP(int v) {
        }

        public TabBuilder iQ(int v) {
        }

        public TabBuilder iR(int v) {
        }
    }

    private int aVs;
    private boolean coT;
    private List coU;
    private int coX;
    private OnTabChangeListener coY;
    private int mTextSize;

    public TabModeWidget(Context context0) {
    }

    public TabModeWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public TabModeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void G(View view0) {
    }

    private void Ti() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        this.setBackgroundResource(drawable.selector_white_round_rect);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.TabModeWidget, v, 0);
        this.coX = typedArray0.getInt(styleable.TabModeWidget_select, 0);
        int v2 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 9.0f);
        this.mTextSize = typedArray0.getDimensionPixelSize(styleable.TabModeWidget_textSize, v2);
        this.aVs = typedArray0.getColor(styleable.TabModeWidget_textColor, -1);
        this.coT = typedArray0.getBoolean(styleable.TabModeWidget_fixedSize, false);
        this.coU = new ArrayList();
        if(typedArray0.hasValue(styleable.TabModeWidget_tabs)) {
            CharSequence[] arr_charSequence = typedArray0.getTextArray(styleable.TabModeWidget_tabs);
            if(arr_charSequence != null && arr_charSequence.length > 0) {
                for(int v1 = 0; v1 < arr_charSequence.length; ++v1) {
                    this.coU.add(arr_charSequence[v1].toString());
                }
                this.Ti();
            }
        }
        typedArray0.recycle();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
    }

    public int getCurrentTab() {
    }

    public int getTabSize() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void setCurrentTab(int v) {
    }

    public void setOnTabChangeListener(OnTabChangeListener tabModeWidget$OnTabChangeListener0) {
        this.coY = tabModeWidget$OnTabChangeListener0;
    }
}

