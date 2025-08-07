package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.view.IconicsImageView;
import org.parboiled.common.StringUtils;

public class TextCell extends DividerConstraintLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ArrowDirection extends Enum {
        public static final enum ArrowDirection Bottom;
        public static final enum ArrowDirection Left;
        public static final enum ArrowDirection Right;
        public static final enum ArrowDirection Top;
        public static final enum ArrowDirection Unknown;
        private static final ArrowDirection[] cqC;
        private int value;

        static {
        }

        private ArrowDirection(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public static ArrowDirection find(int v) {
        }

        public int getValue() {
            return this.value;
        }

        public static ArrowDirection valueOf(String s) {
        }

        public static ArrowDirection[] values() {
        }
    }

    protected TextView cpv;
    protected TextView cqA;
    protected IconicsImageView cqj;
    protected ImageView cqz;
    protected TextView mContent;
    protected ImageView mIcon;
    protected TextView mTitle;

    public TextCell(Context context0) {
    }

    public TextCell(Context context0, AttributeSet attributeSet0) {
    }

    public TextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    public TextCell(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void setContent(String s) {
    }

    public void setContentColor(int v) {
    }

    public void setIcon(int v) {
        this.mIcon.setVisibility(0);
        this.mIcon.setImageResource(v);
    }

    public void setInfoImageVisibility(int v) {
    }

    public void setInfoOnClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setRightImage(IconicsDrawable iconicsDrawable0) {
    }

    public void setRightImageBackground(Drawable drawable0) {
    }

    public void setRightImageDirection(ArrowDirection textCell$ArrowDirection0) {
    }

    public void setRightImageVisibility(int v) {
    }

    public void setSummary(String s) {
        if(StringUtils.isEmpty(s)) {
            this.cpv.setVisibility(8);
            return;
        }
        this.cpv.setVisibility(0);
        this.cpv.setText(s);
    }

    public void setSummaryColor(int v) {
        if(v != 0) {
            this.cpv.setTextColor(v);
        }
    }

    public void setTitle(String s) {
    }

    class com.dji.industry.pandora.uikit.widget.cell.TextCell.1 {
        static final int[] cqB;

        static {
        }
    }

}

