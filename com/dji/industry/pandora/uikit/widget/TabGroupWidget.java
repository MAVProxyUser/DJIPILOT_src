package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RadioButton;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import com.dji.industry.pandora.R.color;
import com.dji.industry.pandora.utils.AndUtil;
import java.util.List;

public class TabGroupWidget extends RadioGroup implements RadioGroup.OnCheckedChangeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CoverStyle extends Enum {
        public static final enum CoverStyle BLUE;
        public static final enum CoverStyle WHITE;
        private static final CoverStyle[] coW;

        static {
        }

        private CoverStyle(String s, int v) {
        }

        public static CoverStyle valueOf(String s) {
        }

        public static CoverStyle[] values() {
        }
    }

    public interface OnTabChangeListener {
        void onTabChanged(int arg1, int arg2);
    }

    private int aVs;
    private int coR;
    private int coS;
    private boolean coT;
    private List coU;
    private OnTabChangeListener coV;
    private int mTextSize;
    private int yQ;

    public TabGroupWidget(Context context0) {
    }

    public TabGroupWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Ti() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0, boolean z) {
        if(z) {
            if(this.coR == CoverStyle.BLUE.ordinal()) {
                radioButton0.setTextColor(AndUtil.jb(color.dic_color_c8_white));
                return;
            }
            if(this.coR == CoverStyle.WHITE.ordinal()) {
                radioButton0.setTextColor(AndUtil.jb(color.dic_color_c4_black));
                return;
            }
        }
        else {
            radioButton0.setTextColor(this.aVs);
        }
    }

    public int getCheckedIndex() {
    }

    @Override  // android.widget.RadioGroup$OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup0, int v) {
        int v1 = this.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            RadioButton radioButton0 = (RadioButton)this.getChildAt(v2);
            if(radioButton0.getId() == v) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(radioButton0, true);
                int v3 = this.coS;
                if(v2 == v3) {
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RadioButton)this.getChildAt(v3)), false);
                OnTabChangeListener tabGroupWidget$OnTabChangeListener0 = this.coV;
                if(tabGroupWidget$OnTabChangeListener0 != null) {
                    tabGroupWidget$OnTabChangeListener0.onTabChanged(this.coS, v2);
                }
                this.coS = v2;
                return;
            }
        }
    }

    @Override  // android.widget.LinearLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(z) {
            int v4 = this.getWidth() - this.getPaddingLeft() - this.getPaddingRight();
            if(this.coT) {
                int v5 = v4 / this.coU.size();
                for(int v6 = 0; v6 < this.getChildCount(); ++v6) {
                    View view0 = this.getChildAt(v6);
                    LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)view0.getLayoutParams();
                    linearLayout$LayoutParams0.width = v5;
                    view0.setLayoutParams(linearLayout$LayoutParams0);
                }
            }
        }
    }

    public void setCheckedIndex(int v) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setItems(List list0) {
    }

    public void setItems(String[] arr_s) {
    }

    @Override  // android.widget.RadioGroup
    public void setOnCheckedChangeListener(RadioGroup.OnCheckedChangeListener radioGroup$OnCheckedChangeListener0) {
    }

    public void setOnTabChangeListener(OnTabChangeListener tabGroupWidget$OnTabChangeListener0) {
    }
}

