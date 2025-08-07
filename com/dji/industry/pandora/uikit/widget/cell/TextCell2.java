package com.dji.industry.pandora.uikit.widget.cell;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.view.IconicsImageView;

public class TextCell2 extends DividerConstraintLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ArrowDirection extends Enum {
        public static final enum ArrowDirection Bottom;
        public static final enum ArrowDirection Left;
        public static final enum ArrowDirection Right;
        public static final enum ArrowDirection Top;
        public static final enum ArrowDirection Unknown;
        private static final ArrowDirection[] cqE;
        private int value;

        static {
        }

        private ArrowDirection(String s, int v, int v1) {
        }

        public static ArrowDirection find(int v) {
        }

        public int getValue() {
        }

        public static ArrowDirection valueOf(String s) {
        }

        public static ArrowDirection[] values() {
        }
    }

    protected TextView cpv;
    protected IconicsImageView cqj;
    protected ImageView cqz;
    protected TextView mContent;
    protected ImageView mIcon;
    protected TextView mTitle;

    public TextCell2(Context context0) {
    }

    public TextCell2(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public TextCell2(Context context0, AttributeSet attributeSet0, int v) {
    }

    public TextCell2(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void setContent(String s) {
        if(!TextUtils.isEmpty(s)) {
            this.mContent.setText(s);
            this.mContent.setVisibility(0);
            return;
        }
        this.mContent.setVisibility(4);
    }

    public void setContentColor(int v) {
        this.mContent.setTextColor(v);
    }

    public void setIcon(int v) {
    }

    public void setInfoImageVisibility(int v) {
        this.cqz.setVisibility(v);
    }

    public void setInfoOnClickListener(View.OnClickListener view$OnClickListener0) {
        ImageView imageView0 = this.cqz;
        if(imageView0 != null) {
            imageView0.setOnClickListener(view$OnClickListener0);
        }
    }

    public void setRightImage(IconicsDrawable iconicsDrawable0) {
    }

    public void setRightImageBackground(Drawable drawable0) {
    }

    public void setRightImageDirection(ArrowDirection textCell2$ArrowDirection0) {
    }

    public void setRightImageVisibility(int v) {
    }

    public void setSummary(String s) {
    }

    public void setSummaryColor(int v) {
    }

    public void setTitle(String s) {
    }

    class com.dji.industry.pandora.uikit.widget.cell.TextCell2.1 {
        static final int[] cqD;

        static {
        }
    }

}

