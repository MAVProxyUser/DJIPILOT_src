package com.google.android.material.chip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup.OnHierarchyChangeListener;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import com.google.android.material.R.attr;
import com.google.android.material.internal.FlowLayout;

public class ChipGroup extends FlowLayout {
    class CheckedStateTracker implements CompoundButton.OnCheckedChangeListener {
        private CheckedStateTracker(ChipGroup chipGroup0) {
        }

        CheckedStateTracker(com.google.android.material.chip.ChipGroup.1 chipGroup$10) {
        }

        @Override  // android.widget.CompoundButton$OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int v, int v1) {
            super(v, v1);
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }
    }

    public interface OnCheckedChangeListener {
        void onCheckedChanged(ChipGroup arg1, int arg2);
    }

    class PassThroughHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        private ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener;

        private PassThroughHierarchyChangeListener() {
        }

        PassThroughHierarchyChangeListener(com.google.android.material.chip.ChipGroup.1 chipGroup$10) {
        }

        static ViewGroup.OnHierarchyChangeListener access$202(PassThroughHierarchyChangeListener chipGroup$PassThroughHierarchyChangeListener0, ViewGroup.OnHierarchyChangeListener viewGroup$OnHierarchyChangeListener0) {
        }

        @Override  // android.view.ViewGroup$OnHierarchyChangeListener
        public void onChildViewAdded(View view0, View view1) {
        }

        @Override  // android.view.ViewGroup$OnHierarchyChangeListener
        public void onChildViewRemoved(View view0, View view1) {
        }
    }

    private int checkedId;
    private final CheckedStateTracker checkedStateTracker;
    private int chipSpacingHorizontal;
    private int chipSpacingVertical;
    private OnCheckedChangeListener onCheckedChangeListener;
    private PassThroughHierarchyChangeListener passThroughListener;
    private boolean protectFromCheckedChange;
    private boolean singleSelection;

    public ChipGroup(Context context0) {
        this(context0, null);
    }

    public ChipGroup(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.chipGroupStyle);
    }

    public ChipGroup(Context context0, AttributeSet attributeSet0, int v) {
    }

    static boolean access$300(ChipGroup chipGroup0) {
        return chipGroup0.protectFromCheckedChange;
    }

    static int access$400(ChipGroup chipGroup0) {
    }

    static boolean access$500(ChipGroup chipGroup0) {
        return chipGroup0.singleSelection;
    }

    static void access$600(ChipGroup chipGroup0, int v, boolean z) {
    }

    static void access$700(ChipGroup chipGroup0, int v) {
    }

    static CheckedStateTracker access$800(ChipGroup chipGroup0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public void check(int v) {
        int v1 = this.checkedId;
        if(v == v1) {
            return;
        }
        if(v1 != -1 && (this.singleSelection)) {
            this.setCheckedStateForView(v1, false);
        }
        if(v != -1) {
            this.setCheckedStateForView(v, true);
        }
        this.setCheckedId(v);
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return (super.checkLayoutParams(viewGroup$LayoutParams0)) && ((viewGroup$LayoutParams0 instanceof LayoutParams));
    }

    public void clearCheck() {
        this.protectFromCheckedChange = true;
        for(int v = 0; v < this.getChildCount(); ++v) {
            View view0 = this.getChildAt(v);
            if((view0 instanceof Chip)) {
                ((Chip)view0).setChecked(false);
            }
        }
        this.protectFromCheckedChange = false;
        this.setCheckedId(-1);
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public int getCheckedChipId() {
        return this.singleSelection ? this.checkedId : -1;
    }

    public int getChipSpacingHorizontal() {
        return this.chipSpacingHorizontal;
    }

    public int getChipSpacingVertical() {
    }

    public boolean isSingleSelection() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    private void setCheckedId(int v) {
    }

    private void setCheckedStateForView(int v, boolean z) {
    }

    public void setChipSpacing(int v) {
    }

    public void setChipSpacingHorizontal(int v) {
    }

    public void setChipSpacingHorizontalResource(int v) {
        this.setChipSpacingHorizontal(this.getResources().getDimensionPixelOffset(v));
    }

    public void setChipSpacingResource(int v) {
        this.setChipSpacing(this.getResources().getDimensionPixelOffset(v));
    }

    public void setChipSpacingVertical(int v) {
    }

    public void setChipSpacingVerticalResource(int v) {
    }

    public void setDividerDrawableHorizontal(Drawable drawable0) {
    }

    public void setDividerDrawableVertical(Drawable drawable0) {
    }

    @Deprecated
    public void setFlexWrap(int v) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener chipGroup$OnCheckedChangeListener0) {
    }

    @Override  // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener viewGroup$OnHierarchyChangeListener0) {
    }

    public void setShowDividerHorizontal(int v) {
    }

    public void setShowDividerVertical(int v) {
    }

    public void setSingleLine(int v) {
    }

    public void setSingleSelection(int v) {
    }

    public void setSingleSelection(boolean z) {
    }

    class com.google.android.material.chip.ChipGroup.1 {
    }

}

