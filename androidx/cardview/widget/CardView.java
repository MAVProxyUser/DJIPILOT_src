package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.R.attr;
import androidx.cardview.R.color;
import androidx.cardview.R.style;
import androidx.cardview.R.styleable;

public class CardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR;
    private static final CardViewImpl IMPL;
    private final CardViewDelegate mCardViewDelegate;
    private boolean mCompatPadding;
    final Rect mContentPadding;
    private boolean mPreventCornerOverlap;
    final Rect mShadowBounds;
    int mUserSetMinHeight;
    int mUserSetMinWidth;

    static {
    }

    public CardView(Context context0) {
    }

    public CardView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.cardViewStyle);
    }

    public CardView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        ColorStateList colorStateList0;
        this.mContentPadding = new Rect();
        this.mShadowBounds = new Rect();
        this.mCardViewDelegate = new CardViewDelegate() {
            private Drawable va;
            final CardView vb;

            @Override  // androidx.cardview.widget.CardViewDelegate
            public void Wwwwwwwwwwwwwwwww(Drawable drawable0) {
                this.va = drawable0;
                this.vb.setBackgroundDrawable(drawable0);
            }

            @Override  // androidx.cardview.widget.CardViewDelegate
            public void Wwwwwwwwwwwwwwwwwww(int v, int v1) {
                if(v > this.vb.mUserSetMinWidth) {
                    CardView.access$101(this.vb, v);
                }
                if(v1 > this.vb.mUserSetMinHeight) {
                    CardView.access$201(this.vb, v1);
                }
            }

            @Override  // androidx.cardview.widget.CardViewDelegate
            public Drawable aN() {
            }

            @Override  // androidx.cardview.widget.CardViewDelegate
            public View aO() {
            }

            @Override  // androidx.cardview.widget.CardViewDelegate
            public boolean getPreventCornerOverlap() {
                return this.vb.getPreventCornerOverlap();
            }

            @Override  // androidx.cardview.widget.CardViewDelegate
            public boolean getUseCompatPadding() {
            }

            @Override  // androidx.cardview.widget.CardViewDelegate
            public void setShadowPadding(int v, int v1, int v2, int v3) {
                this.vb.mShadowBounds.set(v, v1, v2, v3);
                CardView.access$001(this.vb, v + this.vb.mContentPadding.left, v1 + this.vb.mContentPadding.top, v2 + this.vb.mContentPadding.right, v3 + this.vb.mContentPadding.bottom);
            }
        };
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.CardView, v, style.CardView);
        if(typedArray0.hasValue(styleable.CardView_cardBackgroundColor)) {
            colorStateList0 = typedArray0.getColorStateList(styleable.CardView_cardBackgroundColor);
        }
        else {
            TypedArray typedArray1 = this.getContext().obtainStyledAttributes(CardView.COLOR_BACKGROUND_ATTR);
            int v1 = typedArray1.getColor(0, 0);
            typedArray1.recycle();
            float[] arr_f = new float[3];
            Color.colorToHSV(v1, arr_f);
            colorStateList0 = ColorStateList.valueOf((arr_f[2] > 0.5f ? this.getResources().getColor(color.cardview_light_background) : this.getResources().getColor(color.cardview_dark_background)));
        }
        float f = typedArray0.getDimension(styleable.CardView_cardCornerRadius, 0.0f);
        float f1 = typedArray0.getDimension(styleable.CardView_cardElevation, 0.0f);
        float f2 = typedArray0.getDimension(styleable.CardView_cardMaxElevation, 0.0f);
        this.mCompatPadding = typedArray0.getBoolean(styleable.CardView_cardUseCompatPadding, false);
        this.mPreventCornerOverlap = typedArray0.getBoolean(styleable.CardView_cardPreventCornerOverlap, true);
        int v2 = typedArray0.getDimensionPixelSize(styleable.CardView_contentPadding, 0);
        this.mContentPadding.left = typedArray0.getDimensionPixelSize(styleable.CardView_contentPaddingLeft, v2);
        this.mContentPadding.top = typedArray0.getDimensionPixelSize(styleable.CardView_contentPaddingTop, v2);
        this.mContentPadding.right = typedArray0.getDimensionPixelSize(styleable.CardView_contentPaddingRight, v2);
        this.mContentPadding.bottom = typedArray0.getDimensionPixelSize(styleable.CardView_contentPaddingBottom, v2);
        this.mUserSetMinWidth = typedArray0.getDimensionPixelSize(styleable.CardView_android_minWidth, 0);
        this.mUserSetMinHeight = typedArray0.getDimensionPixelSize(styleable.CardView_android_minHeight, 0);
        typedArray0.recycle();
        CardView.IMPL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCardViewDelegate, context0, colorStateList0, f, f1, (f1 > f2 ? f1 : f2));
    }

    static void access$001(CardView cardView0, int v, int v1, int v2, int v3) {
    }

    static void access$101(CardView cardView0, int v) {
    }

    static void access$201(CardView cardView0, int v) {
        cardView0.super.setMinimumHeight(v);
    }

    public ColorStateList getCardBackgroundColor() {
    }

    public float getCardElevation() {
    }

    public int getContentPaddingBottom() {
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
    }

    public int getContentPaddingTop() {
    }

    public float getMaxCardElevation() {
    }

    public boolean getPreventCornerOverlap() {
    }

    public float getRadius() {
    }

    public boolean getUseCompatPadding() {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    public void setCardBackgroundColor(int v) {
        ColorStateList colorStateList0 = ColorStateList.valueOf(v);
        CardView.IMPL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCardViewDelegate, colorStateList0);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList0) {
    }

    public void setCardElevation(float f) {
    }

    public void setContentPadding(int v, int v1, int v2, int v3) {
    }

    public void setMaxCardElevation(float f) {
    }

    @Override  // android.view.View
    public void setMinimumHeight(int v) {
    }

    @Override  // android.view.View
    public void setMinimumWidth(int v) {
        this.mUserSetMinWidth = v;
        super.setMinimumWidth(v);
    }

    @Override  // android.view.View
    public void setPadding(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public void setPaddingRelative(int v, int v1, int v2, int v3) {
    }

    public void setPreventCornerOverlap(boolean z) {
    }

    public void setRadius(float f) {
    }

    public void setUseCompatPadding(boolean z) {
        if(this.mCompatPadding != z) {
            this.mCompatPadding = z;
            CardView.IMPL.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCardViewDelegate);
        }
    }
}

