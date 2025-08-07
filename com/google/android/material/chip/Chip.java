package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R.attr;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.resources.TextAppearance;
import java.util.List;

public class Chip extends AppCompatCheckBox implements Delegate {
    class ChipTouchHelper extends ExploreByTouchHelper {
        ChipTouchHelper(Chip chip1) {
            super(chip1);
        }

        @Override  // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f1) {
        }

        @Override  // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List list0) {
        }

        @Override  // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int v, int v1, Bundle bundle0) {
        }

        @Override  // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForHost(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
            accessibilityNodeInfoCompat0.setCheckable(Chip.access$000(Chip.this) != null && (Chip.access$000(Chip.this).isCheckable()));
            accessibilityNodeInfoCompat0.setClassName(Chip.class.getName());
            CharSequence charSequence0 = Chip.this.getText();
            if(Build.VERSION.SDK_INT >= 23) {
                accessibilityNodeInfoCompat0.setText(charSequence0);
                return;
            }
            accessibilityNodeInfoCompat0.setContentDescription(charSequence0);
        }

        @Override  // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int v, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
            if(Chip.access$100(Chip.this)) {
                CharSequence charSequence0 = Chip.this.getCloseIconContentDescription();
                if(charSequence0 == null) {
                    CharSequence charSequence1 = Chip.this.getText();
                    Context context0 = Chip.this.getContext();
                    Object[] arr_object = new Object[1];
                    if(TextUtils.isEmpty(charSequence1)) {
                        charSequence1 = "";
                    }
                    arr_object[0] = charSequence1;
                    accessibilityNodeInfoCompat0.setContentDescription(context0.getString(0x7F1113CD, arr_object).trim());  // string:mtrl_chip_close_icon_content_description "Remove %1$s"
                }
                else {
                    accessibilityNodeInfoCompat0.setContentDescription(charSequence0);
                }
                accessibilityNodeInfoCompat0.setBoundsInParent(Chip.access$300(Chip.this));
                accessibilityNodeInfoCompat0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityActionCompat.ZP);
                accessibilityNodeInfoCompat0.setEnabled(Chip.this.isEnabled());
                return;
            }
            accessibilityNodeInfoCompat0.setContentDescription("");
            accessibilityNodeInfoCompat0.setBoundsInParent(Chip.access$400());
        }
    }

    private static final int CLOSE_ICON_VIRTUAL_ID;
    private static final Rect EMPTY_BOUNDS;
    private static final String NAMESPACE_ANDROID;
    private static final int[] SELECTED_STATE;
    private static final String TAG;
    private ChipDrawable chipDrawable;
    private boolean closeIconFocused;
    private boolean closeIconHovered;
    private boolean closeIconPressed;
    private boolean deferredCheckedValue;
    private int focusedVirtualView;
    private final FontCallback fontCallback;
    private CompoundButton.OnCheckedChangeListener onCheckedChangeListenerInternal;
    private View.OnClickListener onCloseIconClickListener;
    private final Rect rect;
    private final RectF rectF;
    private RippleDrawable ripple;
    private final ChipTouchHelper touchHelper;

    static {
    }

    public Chip(Context context0) {
    }

    public Chip(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.chipStyle);
    }

    public Chip(Context context0, AttributeSet attributeSet0, int v) {
    }

    static ChipDrawable access$000(Chip chip0) {
    }

    static boolean access$100(Chip chip0) {
    }

    static RectF access$200(Chip chip0) {
    }

    static Rect access$300(Chip chip0) {
    }

    static Rect access$400() {
    }

    private void applyChipDrawable(ChipDrawable chipDrawable0) {
    }

    private float calculateTextOffsetFromStart(ChipDrawable chipDrawable0) {
    }

    private int[] createCloseIconDrawableState() {
    }

    @Override  // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    @Override  // android.widget.CompoundButton
    protected void drawableStateChanged() {
    }

    private void ensureFocus() {
    }

    public Drawable getCheckedIcon() {
        return this.chipDrawable == null ? null : this.chipDrawable.getCheckedIcon();
    }

    public ColorStateList getChipBackgroundColor() {
    }

    public float getChipCornerRadius() {
    }

    public Drawable getChipDrawable() {
        return this.chipDrawable;
    }

    public float getChipEndPadding() {
    }

    public Drawable getChipIcon() {
    }

    public float getChipIconSize() {
    }

    public ColorStateList getChipIconTint() {
    }

    public float getChipMinHeight() {
    }

    public float getChipStartPadding() {
    }

    public ColorStateList getChipStrokeColor() {
    }

    public float getChipStrokeWidth() {
    }

    @Deprecated
    public CharSequence getChipText() {
        return this.getText();
    }

    public Drawable getCloseIcon() {
    }

    public CharSequence getCloseIconContentDescription() {
    }

    public float getCloseIconEndPadding() {
    }

    public float getCloseIconSize() {
    }

    public float getCloseIconStartPadding() {
    }

    public ColorStateList getCloseIconTint() {
    }

    private RectF getCloseIconTouchBounds() {
    }

    private Rect getCloseIconTouchBoundsInt() {
    }

    @Override  // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
    }

    @Override  // android.widget.TextView
    public void getFocusedRect(Rect rect0) {
    }

    public MotionSpec getHideMotionSpec() {
    }

    public float getIconEndPadding() {
    }

    public float getIconStartPadding() {
        return this.chipDrawable == null ? 0.0f : this.chipDrawable.getIconStartPadding();
    }

    public ColorStateList getRippleColor() {
    }

    public MotionSpec getShowMotionSpec() {
    }

    @Override  // android.widget.TextView
    public CharSequence getText() {
    }

    private TextAppearance getTextAppearance() {
        return this.chipDrawable == null ? null : this.chipDrawable.getTextAppearance();
    }

    public float getTextEndPadding() {
    }

    public float getTextStartPadding() {
    }

    private boolean handleAccessibilityExit(MotionEvent motionEvent0) {
    }

    private boolean hasCloseIcon() {
    }

    private void initOutlineProvider() {

        class com.google.android.material.chip.Chip.2 extends ViewOutlineProvider {
            com.google.android.material.chip.Chip.2() {
                Chip.this = chip0;
                super();
            }

            @Override  // android.view.ViewOutlineProvider
            public void getOutline(View view0, Outline outline0) {
            }
        }

    }

    public boolean isCheckable() {
    }

    public boolean isCheckedIconEnabled() {
    }

    public boolean isCheckedIconVisible() {
    }

    @Deprecated
    public boolean isChipIconEnabled() {
        return this.isChipIconVisible();
    }

    public boolean isChipIconVisible() {
        return this.chipDrawable != null && (this.chipDrawable.isChipIconVisible());
    }

    public boolean isCloseIconEnabled() {
    }

    public boolean isCloseIconVisible() {
    }

    private boolean moveFocus(boolean z) {
    }

    @Override  // com.google.android.material.chip.ChipDrawable$Delegate
    public void onChipDrawableSizeChange() {
    }

    @Override  // android.widget.CompoundButton
    protected int[] onCreateDrawableState(int v) {
    }

    @Override  // android.widget.CompoundButton
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.widget.TextView
    protected void onFocusChanged(boolean z, int v, Rect rect0) {
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
        switch(motionEvent0.getActionMasked()) {
            case 7: {
                this.setCloseIconHovered(this.getCloseIconTouchBounds().contains(motionEvent0.getX(), motionEvent0.getY()));
                return super.onHoverEvent(motionEvent0);
            }
            case 10: {
                this.setCloseIconHovered(false);
                return super.onHoverEvent(motionEvent0);
            }
            default: {
                return super.onHoverEvent(motionEvent0);
            }
        }
    }

    @Override  // android.widget.TextView
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.widget.Button
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent0, int v) {
    }

    @Override  // android.widget.TextView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public boolean performCloseIconClick() {
    }

    @Override  // android.view.View
    public void setBackground(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
        throw new UnsupportedOperationException("Do not set the background color; Chip manages its own background drawable.");
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        if(drawable0 != this.chipDrawable && drawable0 != this.ripple) {
            throw new UnsupportedOperationException("Do not set the background drawable; Chip manages its own background drawable.");
        }
        super.setBackgroundDrawable(drawable0);
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setCheckable(boolean z) {
    }

    public void setCheckableResource(int v) {
    }

    @Override  // android.widget.CompoundButton
    public void setChecked(boolean z) {
    }

    public void setCheckedIcon(Drawable drawable0) {
    }

    public void setCheckedIconEnabled(boolean z) {
    }

    public void setCheckedIconEnabledResource(int v) {
    }

    public void setCheckedIconResource(int v) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setCheckedIconResource(v);
        }
    }

    public void setCheckedIconVisible(int v) {
    }

    public void setCheckedIconVisible(boolean z) {
    }

    public void setChipBackgroundColor(ColorStateList colorStateList0) {
    }

    public void setChipBackgroundColorResource(int v) {
    }

    public void setChipCornerRadius(float f) {
    }

    public void setChipCornerRadiusResource(int v) {
    }

    public void setChipDrawable(ChipDrawable chipDrawable0) {
    }

    public void setChipEndPadding(float f) {
    }

    public void setChipEndPaddingResource(int v) {
    }

    public void setChipIcon(Drawable drawable0) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setChipIcon(drawable0);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        this.setChipIconVisible(z);
    }

    public void setChipIconEnabledResource(int v) {
    }

    public void setChipIconResource(int v) {
    }

    public void setChipIconSize(float f) {
    }

    public void setChipIconSizeResource(int v) {
    }

    public void setChipIconTint(ColorStateList colorStateList0) {
    }

    public void setChipIconTintResource(int v) {
    }

    public void setChipIconVisible(int v) {
    }

    public void setChipIconVisible(boolean z) {
    }

    public void setChipMinHeight(float f) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setChipMinHeight(f);
        }
    }

    public void setChipMinHeightResource(int v) {
    }

    public void setChipStartPadding(float f) {
    }

    public void setChipStartPaddingResource(int v) {
    }

    public void setChipStrokeColor(ColorStateList colorStateList0) {
    }

    public void setChipStrokeColorResource(int v) {
    }

    public void setChipStrokeWidth(float f) {
    }

    public void setChipStrokeWidthResource(int v) {
    }

    public void setChipText(CharSequence charSequence0) {
    }

    public void setChipTextResource(int v) {
    }

    public void setCloseIcon(Drawable drawable0) {
    }

    public void setCloseIconContentDescription(CharSequence charSequence0) {
    }

    public void setCloseIconEnabled(boolean z) {
    }

    @Deprecated
    public void setCloseIconEnabledResource(int v) {
        this.setCloseIconVisible(v);
    }

    public void setCloseIconEndPadding(float f) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setCloseIconEndPadding(f);
        }
    }

    public void setCloseIconEndPaddingResource(int v) {
    }

    private void setCloseIconFocused(boolean z) {
    }

    private void setCloseIconHovered(boolean z) {
    }

    private void setCloseIconPressed(boolean z) {
    }

    public void setCloseIconResource(int v) {
    }

    public void setCloseIconSize(float f) {
    }

    public void setCloseIconSizeResource(int v) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setCloseIconSizeResource(v);
        }
    }

    public void setCloseIconStartPadding(float f) {
    }

    public void setCloseIconStartPaddingResource(int v) {
    }

    public void setCloseIconTint(ColorStateList colorStateList0) {
    }

    public void setCloseIconTintResource(int v) {
    }

    public void setCloseIconVisible(int v) {
    }

    public void setCloseIconVisible(boolean z) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setCloseIconVisible(z);
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    @Override  // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt textUtils$TruncateAt0) {
        if(this.chipDrawable == null) {
            return;
        }
        if(textUtils$TruncateAt0 != TextUtils.TruncateAt.MARQUEE) {
            super.setEllipsize(textUtils$TruncateAt0);
            ChipDrawable chipDrawable0 = this.chipDrawable;
            if(chipDrawable0 != null) {
                chipDrawable0.setEllipsize(textUtils$TruncateAt0);
            }
            return;
        }
        throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
    }

    private void setFocusedVirtualView(int v) {
    }

    @Override  // android.widget.TextView
    public void setGravity(int v) {
    }

    public void setHideMotionSpec(MotionSpec motionSpec0) {
    }

    public void setHideMotionSpecResource(int v) {
    }

    public void setIconEndPadding(float f) {
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setIconEndPadding(f);
        }
    }

    public void setIconEndPaddingResource(int v) {
    }

    public void setIconStartPadding(float f) {
    }

    public void setIconStartPaddingResource(int v) {
    }

    @Override  // android.widget.TextView
    public void setLines(int v) {
    }

    @Override  // android.widget.TextView
    public void setMaxLines(int v) {
    }

    @Override  // android.widget.TextView
    public void setMaxWidth(int v) {
    }

    @Override  // android.widget.TextView
    public void setMinLines(int v) {
    }

    void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    public void setOnCloseIconClickListener(View.OnClickListener view$OnClickListener0) {
    }

    public void setRippleColor(ColorStateList colorStateList0) {
    }

    public void setRippleColorResource(int v) {
    }

    public void setShowMotionSpec(MotionSpec motionSpec0) {
    }

    public void setShowMotionSpecResource(int v) {
    }

    @Override  // android.widget.TextView
    public void setSingleLine(boolean z) {
    }

    @Override  // android.widget.TextView
    public void setText(CharSequence charSequence0, TextView.BufferType textView$BufferType0) {
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(int v) {
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
        super.setTextAppearance(context0, v);
        ChipDrawable chipDrawable0 = this.chipDrawable;
        if(chipDrawable0 != null) {
            chipDrawable0.setTextAppearanceResource(v);
        }
        if(this.getTextAppearance() != null) {
            this.getTextAppearance().updateMeasureState(context0, this.getPaint(), this.fontCallback);
            this.updateTextPaintDrawState(this.getTextAppearance());
        }
    }

    public void setTextAppearance(TextAppearance textAppearance0) {
    }

    public void setTextAppearanceResource(int v) {
    }

    public void setTextEndPadding(float f) {
    }

    public void setTextEndPaddingResource(int v) {
    }

    public void setTextStartPadding(float f) {
    }

    public void setTextStartPaddingResource(int v) {
    }

    private void unapplyChipDrawable(ChipDrawable chipDrawable0) {
        if(chipDrawable0 != null) {
            chipDrawable0.setDelegate(null);
        }
    }

    private void updatePaddingInternal() {
    }

    private void updateTextPaintDrawState(TextAppearance textAppearance0) {
    }

    private void validateAttributes(AttributeSet attributeSet0) {
    }

    class com.google.android.material.chip.Chip.1 extends FontCallback {
        com.google.android.material.chip.Chip.1(Chip chip0) {
        }

        @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
        public void onFontRetrievalFailed(int v) {
        }

        @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
        public void onFontRetrieved(Typeface typeface0) {
        }
    }

}

