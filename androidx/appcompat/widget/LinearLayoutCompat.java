package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.R.styleable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

public class LinearLayoutCompat extends ViewGroup {
    public @interface DividerMode {
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;
        public float weight;

        public LayoutParams(int v, int v1) {
            super(v, v1);
            this.gravity = -1;
            this.weight = 0.0f;
        }

        public LayoutParams(int v, int v1, float f) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            this.gravity = -1;
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.LinearLayoutCompat_Layout);
            this.weight = typedArray0.getFloat(styleable.LinearLayoutCompat_Layout_android_layout_weight, 0.0f);
            this.gravity = typedArray0.getInt(styleable.LinearLayoutCompat_Layout_android_layout_gravity, -1);
            typedArray0.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LayoutParams linearLayoutCompat$LayoutParams0) {
        }
    }

    public @interface OrientationMode {
    }

    public static final int HORIZONTAL;
    private static final int INDEX_BOTTOM;
    private static final int INDEX_CENTER_VERTICAL;
    private static final int INDEX_FILL;
    private static final int INDEX_TOP;
    public static final int SHOW_DIVIDER_BEGINNING;
    public static final int SHOW_DIVIDER_END;
    public static final int SHOW_DIVIDER_MIDDLE;
    public static final int SHOW_DIVIDER_NONE;
    public static final int VERTICAL;
    private static final int VERTICAL_GRAVITY_COUNT;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    public LinearLayoutCompat(Context context0) {
    }

    public LinearLayoutCompat(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public LinearLayoutCompat(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    void drawDividersHorizontal(Canvas canvas0) {
    }

    void drawDividersVertical(Canvas canvas0) {
    }

    void drawHorizontalDivider(Canvas canvas0, int v) {
        this.mDivider.setBounds(this.getPaddingLeft() + this.mDividerPadding, v, this.getWidth() - this.getPaddingRight() - this.mDividerPadding, this.mDividerHeight + v);
        this.mDivider.draw(canvas0);
    }

    void drawVerticalDivider(Canvas canvas0, int v) {
    }

    private void forceUniformHeight(int v, int v1) {
    }

    private void forceUniformWidth(int v, int v1) {
        int v2 = View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0x40000000);
        for(int v3 = 0; v3 < v; ++v3) {
            View view0 = this.getVirtualChildAt(v3);
            if(view0.getVisibility() != 8) {
                LayoutParams linearLayoutCompat$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                if(linearLayoutCompat$LayoutParams0.width == -1) {
                    int v4 = linearLayoutCompat$LayoutParams0.height;
                    linearLayoutCompat$LayoutParams0.height = view0.getMeasuredHeight();
                    this.measureChildWithMargins(view0, v2, 0, v1, 0);
                    linearLayoutCompat$LayoutParams0.height = v4;
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    protected LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new LayoutParams(this.getContext(), attributeSet0);
    }

    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new LayoutParams(viewGroup$LayoutParams0);
    }

    @Override  // android.view.View
    public int getBaseline() {
    }

    public int getBaselineAlignedChildIndex() {
    }

    int getChildrenSkipCount(View view0, int v) {
        return 0;
    }

    public Drawable getDividerDrawable() {
    }

    public int getDividerPadding() {
    }

    public int getDividerWidth() {
    }

    public int getGravity() {
    }

    int getLocationOffset(View view0) {
    }

    int getNextLocationOffset(View view0) {
    }

    public int getOrientation() {
    }

    public int getShowDividers() {
    }

    View getVirtualChildAt(int v) {
        return this.getChildAt(v);
    }

    int getVirtualChildCount() {
        return this.getChildCount();
    }

    public float getWeightSum() {
    }

    protected boolean hasDividerBeforeChildAt(int v) {
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    void layoutHorizontal(int v, int v1, int v2, int v3) {
    }

    void layoutVertical(int v, int v1, int v2, int v3) {
        int v14;
        int v16;
        int v15;
        int v10;
        int v4 = this.getPaddingLeft();
        int v5 = v2 - v;
        int v6 = v5 - this.getPaddingRight();
        int v7 = v5 - v4 - this.getPaddingRight();
        int v8 = this.getVirtualChildCount();
        int v9 = this.mGravity & 0x800007;
        switch(this.mGravity & 0x70) {
            case 16: {
                v10 = this.getPaddingTop() + (v3 - v1 - this.mTotalLength) / 2;
                break;
            }
            case 80: {
                v10 = this.getPaddingTop() + v3 - v1 - this.mTotalLength;
                break;
            }
            default: {
                v10 = this.getPaddingTop();
            }
        }
        for(int v11 = 0; v11 < v8; ++v11) {
            View view0 = this.getVirtualChildAt(v11);
            if(view0 == null) {
                v10 = v10;
            }
            else if(view0.getVisibility() != 8) {
                int v12 = view0.getMeasuredWidth();
                int v13 = view0.getMeasuredHeight();
                LayoutParams linearLayoutCompat$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                switch(GravityCompat.getAbsoluteGravity((linearLayoutCompat$LayoutParams0.gravity >= 0 ? linearLayoutCompat$LayoutParams0.gravity : v9), ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this)) & 7) {
                    case 1: {
                        v15 = (v7 - v12) / 2 + v4 + linearLayoutCompat$LayoutParams0.leftMargin;
                        v16 = linearLayoutCompat$LayoutParams0.rightMargin;
                        v14 = v15 - v16;
                        break;
                    }
                    case 5: {
                        v15 = v6 - v12;
                        v16 = linearLayoutCompat$LayoutParams0.rightMargin;
                        v14 = v15 - v16;
                        break;
                    }
                    default: {
                        v14 = linearLayoutCompat$LayoutParams0.leftMargin + v4;
                    }
                }
                if(this.hasDividerBeforeChildAt(v11)) {
                    v10 += this.mDividerHeight;
                }
                int v17 = v10 + linearLayoutCompat$LayoutParams0.topMargin;
                this.setChildFrame(view0, v14, v17, v12, v13);
                v11 = v11;
                v10 = v17 + (v13 + linearLayoutCompat$LayoutParams0.bottomMargin);
            }
        }
    }

    void measureChildBeforeLayout(View view0, int v, int v1, int v2, int v3, int v4) {
    }

    void measureHorizontal(int v, int v1) {
        float f5;
        int v46;
        int v43;
        int v36;
        int v35;
        int v34;
        int v32;
        int v29;
        int v27;
        int v18;
        int v16;
        View view1;
        int v15;
        boolean z3;
        boolean z2;
        this.mTotalLength = 0;
        int v2 = this.getVirtualChildCount();
        int v3 = View.MeasureSpec.getMode(v);
        int v4 = View.MeasureSpec.getMode(v1);
        if(this.mMaxAscent == null || this.mMaxDescent == null) {
            this.mMaxAscent = new int[4];
            this.mMaxDescent = new int[4];
        }
        int[] arr_v = this.mMaxAscent;
        int[] arr_v1 = this.mMaxDescent;
        arr_v[3] = -1;
        arr_v[2] = -1;
        arr_v[1] = -1;
        arr_v[0] = -1;
        arr_v1[3] = -1;
        arr_v1[2] = -1;
        arr_v1[1] = -1;
        arr_v1[0] = -1;
        boolean z = this.mBaselineAligned;
        boolean z1 = this.mUseLargestChild;
        int v5 = v3 == 0x40000000 ? 1 : 0;
        float f = 0.0f;
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        int v12 = 0;
        int v13 = 1;
        int v14 = 0;
        while(v6 < v2) {
            View view0 = this.getVirtualChildAt(v6);
            if(view0 == null) {
                this.mTotalLength = this.mTotalLength;
                z2 = z1;
                z3 = z;
            }
            else {
                if(view0.getVisibility() == 8) {
                    v6 = v6;
                    z2 = z1;
                    z3 = z;
                    goto label_113;
                }
                if(this.hasDividerBeforeChildAt(v6)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                LayoutParams linearLayoutCompat$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                float f1 = f + linearLayoutCompat$LayoutParams0.weight;
                if(v3 == 0x40000000 && linearLayoutCompat$LayoutParams0.width == 0 && ((linearLayoutCompat$LayoutParams0.weight > 0.0f))) {
                    if(v5 == 0) {
                        this.mTotalLength = Math.max(this.mTotalLength, linearLayoutCompat$LayoutParams0.leftMargin + this.mTotalLength + linearLayoutCompat$LayoutParams0.rightMargin);
                    }
                    else {
                        this.mTotalLength += linearLayoutCompat$LayoutParams0.leftMargin + linearLayoutCompat$LayoutParams0.rightMargin;
                    }
                    if(z) {
                        view0.measure(0, 0);
                        v15 = v6;
                        z2 = z1;
                        z3 = z;
                        view1 = view0;
                    }
                    else {
                        v15 = v6;
                        z2 = z1;
                        z3 = z;
                        view1 = view0;
                        v11 = 1;
                    }
                }
                else {
                    if(linearLayoutCompat$LayoutParams0.width == 0 && ((linearLayoutCompat$LayoutParams0.weight > 0.0f))) {
                        linearLayoutCompat$LayoutParams0.width = -2;
                        v16 = 0;
                    }
                    else {
                        v16 = 0x80000000;
                    }
                    v15 = v6;
                    z2 = z1;
                    z3 = z;
                    this.measureChildBeforeLayout(view0, v15, v, (f1 == 0.0f ? this.mTotalLength : 0), v1, 0);
                    if(v16 != 0x80000000) {
                        linearLayoutCompat$LayoutParams0.width = v16;
                    }
                    int v17 = view0.getMeasuredWidth();
                    if(v5 == 0) {
                        view1 = view0;
                        this.mTotalLength = Math.max(this.mTotalLength, this.mTotalLength + v17 + linearLayoutCompat$LayoutParams0.leftMargin + linearLayoutCompat$LayoutParams0.rightMargin);
                    }
                    else {
                        view1 = view0;
                        this.mTotalLength += linearLayoutCompat$LayoutParams0.leftMargin + v17 + linearLayoutCompat$LayoutParams0.rightMargin;
                    }
                    if(z2) {
                        v7 = Math.max(v17, v7);
                    }
                }
                if(v4 != 0x40000000 && linearLayoutCompat$LayoutParams0.height == -1) {
                    v18 = 1;
                    v14 = 1;
                }
                else {
                    v18 = 0;
                }
                int v19 = linearLayoutCompat$LayoutParams0.topMargin + linearLayoutCompat$LayoutParams0.bottomMargin;
                int v20 = view1.getMeasuredHeight() + v19;
                int v21 = View.combineMeasuredStates(v12, view1.getMeasuredState());
                if(z3) {
                    int v22 = view1.getBaseline();
                    if(v22 != -1) {
                        int v23 = (((linearLayoutCompat$LayoutParams0.gravity >= 0 ? linearLayoutCompat$LayoutParams0.gravity : this.mGravity) & 0x70) >> 4 & -2) >> 1;
                        arr_v[v23] = Math.max(arr_v[v23], v22);
                        arr_v1[v23] = Math.max(arr_v1[v23], v20 - v22);
                    }
                }
                int v24 = Math.max(v8, v20);
                int v25 = v13 == 0 || linearLayoutCompat$LayoutParams0.height != -1 ? 0 : 1;
                if((linearLayoutCompat$LayoutParams0.weight > 0.0f)) {
                    if(v18 == 0) {
                        v19 = v20;
                    }
                    v10 = Math.max(v10, v19);
                }
                else {
                    if(v18 != 0) {
                        v20 = v19;
                    }
                    v9 = Math.max(v9, v20);
                    v10 = v10;
                }
                v8 = v24;
                v12 = v21;
                v13 = v25;
                v6 = v15;
                f = f1;
            }
        label_113:
            ++v6;
            arr_v1 = arr_v1;
            z1 = z2;
            z = z3;
        }
        int v26 = v8;
        if(this.mTotalLength > 0 && (this.hasDividerBeforeChildAt(v2))) {
            this.mTotalLength += this.mDividerWidth;
        }
        if(arr_v[1] == -1 && arr_v[0] == -1 && arr_v[2] == -1 && arr_v[3] == -1) {
            v27 = v12;
        }
        else {
            v27 = v12;
            v26 = Math.max(v26, Math.max(arr_v[3], Math.max(arr_v[0], Math.max(arr_v[1], arr_v[2]))) + Math.max(arr_v1[3], Math.max(arr_v1[0], Math.max(arr_v1[1], arr_v1[2]))));
        }
        if(z1) {
            switch(v3) {
                case 0x80000000: 
                case 0: {
                    this.mTotalLength = 0;
                    int v28 = 0;
                    while(v28 < v2) {
                        View view2 = this.getVirtualChildAt(v28);
                        if(view2 == null) {
                            this.mTotalLength = this.mTotalLength;
                            v29 = v26;
                        }
                        else if(view2.getVisibility() == 8) {
                            v28 = v28;
                            v29 = v26;
                        }
                        else {
                            LayoutParams linearLayoutCompat$LayoutParams1 = (LayoutParams)view2.getLayoutParams();
                            if(v5 == 0) {
                                v29 = v26;
                                this.mTotalLength = Math.max(this.mTotalLength, this.mTotalLength + v7 + linearLayoutCompat$LayoutParams1.leftMargin + linearLayoutCompat$LayoutParams1.rightMargin);
                            }
                            else {
                                this.mTotalLength += linearLayoutCompat$LayoutParams1.leftMargin + v7 + linearLayoutCompat$LayoutParams1.rightMargin;
                                v29 = v26;
                            }
                        }
                        ++v28;
                        v26 = v29;
                    }
                }
            }
        }
        this.mTotalLength += this.getPaddingLeft() + this.getPaddingRight();
        int v30 = View.resolveSizeAndState(Math.max(this.mTotalLength, this.getSuggestedMinimumWidth()), v, 0);
        int v31 = (0xFFFFFF & v30) - this.mTotalLength;
        if(v11 == 0 && (v31 == 0 || f <= 0.0f)) {
            v32 = Math.max(v9, v10);
            if((z1) && v3 != 0x40000000) {
                for(int v33 = 0; v33 < v2; ++v33) {
                    View view3 = this.getVirtualChildAt(v33);
                    if(view3 != null && view3.getVisibility() != 8 && ((((LayoutParams)view3.getLayoutParams()).weight > 0.0f))) {
                        view3.measure(View.MeasureSpec.makeMeasureSpec(v7, 0x40000000), View.MeasureSpec.makeMeasureSpec(view3.getMeasuredHeight(), 0x40000000));
                    }
                }
            }
            v34 = v1;
            v35 = v2;
            v36 = v26;
        }
        else {
            float f2 = this.mWeightSum;
            if((f2 > 0.0f)) {
                f = f2;
            }
            arr_v[3] = -1;
            arr_v[2] = -1;
            arr_v[1] = -1;
            arr_v[0] = -1;
            arr_v1[3] = -1;
            arr_v1[2] = -1;
            arr_v1[1] = -1;
            arr_v1[0] = -1;
            this.mTotalLength = 0;
            int v37 = v9;
            int v38 = v27;
            int v39 = -1;
            float f3 = f;
            int v40 = 0;
            while(v40 < v2) {
                View view4 = this.getVirtualChildAt(v40);
                if(view4 != null && view4.getVisibility() != 8) {
                    LayoutParams linearLayoutCompat$LayoutParams2 = (LayoutParams)view4.getLayoutParams();
                    float f4 = linearLayoutCompat$LayoutParams2.weight;
                    if((f4 > 0.0f)) {
                        int v41 = (int)(((float)v31) * f4 / f3);
                        int v42 = v31 - v41;
                        v43 = v2;
                        int v44 = LinearLayoutCompat.getChildMeasureSpec(v1, this.getPaddingTop() + this.getPaddingBottom() + linearLayoutCompat$LayoutParams2.topMargin + linearLayoutCompat$LayoutParams2.bottomMargin, linearLayoutCompat$LayoutParams2.height);
                        if(linearLayoutCompat$LayoutParams2.width == 0 && v3 == 0x40000000) {
                            if(v41 <= 0) {
                                v41 = 0;
                            }
                            view4.measure(View.MeasureSpec.makeMeasureSpec(v41, 0x40000000), v44);
                        }
                        else {
                            int v45 = view4.getMeasuredWidth() + v41;
                            if(v45 < 0) {
                                v45 = 0;
                            }
                            view4.measure(View.MeasureSpec.makeMeasureSpec(v45, 0x40000000), v44);
                        }
                        v38 = View.combineMeasuredStates(v38, view4.getMeasuredState() & 0xFF000000);
                        f3 -= f4;
                        v46 = v42;
                    }
                    else {
                        v46 = v31;
                        v43 = v2;
                    }
                    if(v5 == 0) {
                        int v47 = this.mTotalLength;
                        f5 = f3;
                        this.mTotalLength = Math.max(v47, view4.getMeasuredWidth() + v47 + linearLayoutCompat$LayoutParams2.leftMargin + linearLayoutCompat$LayoutParams2.rightMargin);
                    }
                    else {
                        this.mTotalLength += view4.getMeasuredWidth() + linearLayoutCompat$LayoutParams2.leftMargin + linearLayoutCompat$LayoutParams2.rightMargin;
                        f5 = f3;
                    }
                    int v48 = v4 == 0x40000000 || linearLayoutCompat$LayoutParams2.height != -1 ? 0 : 1;
                    int v49 = linearLayoutCompat$LayoutParams2.topMargin + linearLayoutCompat$LayoutParams2.bottomMargin;
                    int v50 = view4.getMeasuredHeight() + v49;
                    v39 = Math.max(v39, v50);
                    if(v48 == 0) {
                        v49 = v50;
                    }
                    int v51 = Math.max(v37, v49);
                    int v52 = v13 == 0 || linearLayoutCompat$LayoutParams2.height != -1 ? 0 : 1;
                    if(z) {
                        int v53 = view4.getBaseline();
                        if(v53 != -1) {
                            int v54 = (((linearLayoutCompat$LayoutParams2.gravity >= 0 ? linearLayoutCompat$LayoutParams2.gravity : this.mGravity) & 0x70) >> 4 & -2) >> 1;
                            arr_v[v54] = Math.max(arr_v[v54], v53);
                            arr_v1[v54] = Math.max(arr_v1[v54], v50 - v53);
                        }
                    }
                    v37 = v51;
                    v13 = v52;
                    f3 = f5;
                }
                else {
                    v46 = v31;
                    v43 = v2;
                }
                ++v40;
                v31 = v46;
                v2 = v43;
            }
            v34 = v1;
            v35 = v2;
            this.mTotalLength += this.getPaddingLeft() + this.getPaddingRight();
            v36 = arr_v[1] != -1 || arr_v[0] != -1 || arr_v[2] != -1 || arr_v[3] != -1 ? Math.max(v39, Math.max(arr_v[3], Math.max(arr_v[0], Math.max(arr_v[1], arr_v[2]))) + Math.max(arr_v1[3], Math.max(arr_v1[0], Math.max(arr_v1[1], arr_v1[2])))) : v39;
            v27 = v38;
            v32 = v37;
        }
        if(v13 != 0 || v4 == 0x40000000) {
            v32 = v36;
        }
        this.setMeasuredDimension(v30 | v27 & 0xFF000000, View.resolveSizeAndState(Math.max(v32 + (this.getPaddingTop() + this.getPaddingBottom()), this.getSuggestedMinimumHeight()), v34, v27 << 16));
        if(v14 != 0) {
            this.forceUniformHeight(v35, v);
        }
    }

    int measureNullChild(int v) {
    }

    void measureVertical(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        if(this.mDivider == null) {
            return;
        }
        if(this.mOrientation == 1) {
            this.drawDividersVertical(canvas0);
            return;
        }
        this.drawDividersHorizontal(canvas0);
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName(LinearLayoutCompat.class.getName());
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        if(this.mOrientation == 1) {
            this.layoutVertical(v, v1, v2, v3);
            return;
        }
        this.layoutHorizontal(v, v1, v2, v3);
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        if(this.mOrientation == 1) {
            this.measureVertical(v, v1);
            return;
        }
        this.measureHorizontal(v, v1);
    }

    public void setBaselineAligned(boolean z) {
    }

    public void setBaselineAlignedChildIndex(int v) {
        if(v >= 0 && v < this.getChildCount()) {
            this.mBaselineAlignedChildIndex = v;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + this.getChildCount() + ")");
    }

    private void setChildFrame(View view0, int v, int v1, int v2, int v3) {
    }

    public void setDividerDrawable(Drawable drawable0) {
    }

    public void setDividerPadding(int v) {
        this.mDividerPadding = v;
    }

    public void setGravity(int v) {
        if(this.mGravity != v) {
            if((0x800007 & v) == 0) {
                v |= 0x800003;
            }
            if((v & 0x70) == 0) {
                v |= 0x30;
            }
            this.mGravity = v;
            this.requestLayout();
        }
    }

    public void setHorizontalGravity(int v) {
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
    }

    public void setOrientation(int v) {
    }

    public void setShowDividers(int v) {
    }

    public void setVerticalGravity(int v) {
    }

    public void setWeightSum(float f) {
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
    }
}

