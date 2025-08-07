package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint.Align;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.text.BidiFormatter;
import com.google.android.material.R.attr;
import com.google.android.material.R.style;
import com.google.android.material.R.styleable;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.xmlpull.v1.XmlPullParserException;

public class ChipDrawable extends Drawable implements Drawable.Callback, TintAwareDrawable {
    public interface Delegate {
        void onChipDrawableSizeChange();
    }

    private static final boolean DEBUG;
    private static final int[] DEFAULT_STATE;
    private static final String NAMESPACE_APP;
    private int alpha;
    private boolean checkable;
    private Drawable checkedIcon;
    private boolean checkedIconVisible;
    private ColorStateList chipBackgroundColor;
    private float chipCornerRadius;
    private float chipEndPadding;
    private Drawable chipIcon;
    private float chipIconSize;
    private ColorStateList chipIconTint;
    private boolean chipIconVisible;
    private float chipMinHeight;
    private final Paint chipPaint;
    private float chipStartPadding;
    private ColorStateList chipStrokeColor;
    private float chipStrokeWidth;
    private Drawable closeIcon;
    private CharSequence closeIconContentDescription;
    private float closeIconEndPadding;
    private float closeIconSize;
    private float closeIconStartPadding;
    private int[] closeIconStateSet;
    private ColorStateList closeIconTint;
    private boolean closeIconVisible;
    private ColorFilter colorFilter;
    private ColorStateList compatRippleColor;
    private final Context context;
    private boolean currentChecked;
    private int currentChipBackgroundColor;
    private int currentChipStrokeColor;
    private int currentCompatRippleColor;
    private int currentTextColor;
    private int currentTint;
    private final Paint debugPaint;
    private WeakReference delegate;
    private final FontCallback fontCallback;
    private final Paint.FontMetrics fontMetrics;
    private MotionSpec hideMotionSpec;
    private float iconEndPadding;
    private float iconStartPadding;
    private int maxWidth;
    private final PointF pointF;
    private CharSequence rawText;
    private final RectF rectF;
    private ColorStateList rippleColor;
    private boolean shouldDrawText;
    private MotionSpec showMotionSpec;
    private TextAppearance textAppearance;
    private float textEndPadding;
    private final TextPaint textPaint;
    private float textStartPadding;
    private float textWidth;
    private boolean textWidthDirty;
    private ColorStateList tint;
    private PorterDuffColorFilter tintFilter;
    private PorterDuff.Mode tintMode;
    private TextUtils.TruncateAt truncateAt;
    private CharSequence unicodeWrappedText;
    private boolean useCompatRipple;

    static {
    }

    private ChipDrawable(Context context0) {
    }

    static boolean access$002(ChipDrawable chipDrawable0, boolean z) {
    }

    private void applyChildDrawable(Drawable drawable0) {
    }

    private void calculateChipIconBounds(Rect rect0, RectF rectF0) {
        rectF0.setEmpty();
        if((this.showsChipIcon()) || (this.showsCheckedIcon())) {
            float f = this.chipStartPadding + this.iconStartPadding;
            if(DrawableCompat.Wwwwwww(this) == 0) {
                rectF0.left = ((float)rect0.left) + f;
                rectF0.right = rectF0.left + this.chipIconSize;
            }
            else {
                rectF0.right = ((float)rect0.right) - f;
                rectF0.left = rectF0.right - this.chipIconSize;
            }
            rectF0.top = rect0.exactCenterY() - this.chipIconSize / 2.0f;
            rectF0.bottom = rectF0.top + this.chipIconSize;
        }
    }

    float calculateChipIconWidth() {
    }

    private void calculateChipTouchBounds(Rect rect0, RectF rectF0) {
    }

    private void calculateCloseIconBounds(Rect rect0, RectF rectF0) {
        rectF0.setEmpty();
        if(this.showsCloseIcon()) {
            float f = this.chipEndPadding + this.closeIconEndPadding;
            if(DrawableCompat.Wwwwwww(this) == 0) {
                rectF0.right = ((float)rect0.right) - f;
                rectF0.left = rectF0.right - this.closeIconSize;
            }
            else {
                rectF0.left = ((float)rect0.left) + f;
                rectF0.right = rectF0.left + this.closeIconSize;
            }
            rectF0.top = rect0.exactCenterY() - this.closeIconSize / 2.0f;
            rectF0.bottom = rectF0.top + this.closeIconSize;
        }
    }

    private void calculateCloseIconTouchBounds(Rect rect0, RectF rectF0) {
    }

    private float calculateCloseIconWidth() {
    }

    private void calculateTextBounds(Rect rect0, RectF rectF0) {
    }

    private float calculateTextCenterFromBaseline() {
        this.textPaint.getFontMetrics(this.fontMetrics);
        return (this.fontMetrics.descent + this.fontMetrics.ascent) / 2.0f;
    }

    Paint.Align calculateTextOriginAndAlignment(Rect rect0, PointF pointF0) {
    }

    private float calculateTextWidth(CharSequence charSequence0) {
    }

    private boolean canShowCheckedIcon() {
    }

    public static ChipDrawable createFromAttributes(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public static ChipDrawable createFromResource(Context context0, int v) {
        try {
            XmlResourceParser xmlResourceParser0 = context0.getResources().getXml(v);
        alab1:
            while(true) {
                int v1 = xmlResourceParser0.next();
                switch(v1) {
                    case 1: 
                    case 2: {
                        break alab1;
                    }
                }
            }
            if(v1 == 2) {
                if(TextUtils.equals(xmlResourceParser0.getName(), "chip")) {
                    AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
                    int v2 = attributeSet0.getStyleAttribute();
                    if(v2 == 0) {
                        v2 = style.Widget_MaterialComponents_Chip_Entry;
                    }
                    return ChipDrawable.createFromAttributes(context0, attributeSet0, attr.chipStandaloneStyle, v2);
                }
                throw new XmlPullParserException("Must have a <chip> start tag");
            }
            throw new XmlPullParserException("No start tag found");
        }
        catch(IOException | XmlPullParserException xmlPullParserException0) {
            Resources.NotFoundException resources$NotFoundException0 = new Resources.NotFoundException("Can\'t load chip resource ID #0x" + Integer.toHexString(v));
            resources$NotFoundException0.initCause(xmlPullParserException0);
            throw resources$NotFoundException0;
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    private void drawCheckedIcon(Canvas canvas0, Rect rect0) {
    }

    private void drawChipBackground(Canvas canvas0, Rect rect0) {
    }

    private void drawChipIcon(Canvas canvas0, Rect rect0) {
    }

    private void drawChipStroke(Canvas canvas0, Rect rect0) {
    }

    private void drawCloseIcon(Canvas canvas0, Rect rect0) {
    }

    private void drawCompatRipple(Canvas canvas0, Rect rect0) {
    }

    private void drawDebug(Canvas canvas0, Rect rect0) {
    }

    private void drawText(Canvas canvas0, Rect rect0) {
        if(this.unicodeWrappedText != null) {
            Paint.Align paint$Align0 = this.calculateTextOriginAndAlignment(rect0, this.pointF);
            this.calculateTextBounds(rect0, this.rectF);
            if(this.textAppearance != null) {
                this.textPaint.drawableState = this.getState();
                this.textAppearance.updateDrawState(this.context, this.textPaint, this.fontCallback);
            }
            this.textPaint.setTextAlign(paint$Align0);
            int v = 0;
            int v1 = Math.round(this.getTextWidth()) <= Math.round(this.rectF.width()) ? 0 : 1;
            if(v1 != 0) {
                v = canvas0.save();
                canvas0.clipRect(this.rectF);
            }
            CharSequence charSequence0 = this.unicodeWrappedText;
            if(v1 != 0 && this.truncateAt != null) {
                float f = this.rectF.width();
                charSequence0 = TextUtils.ellipsize(charSequence0, this.textPaint, f, this.truncateAt);
            }
            canvas0.drawText(charSequence0, 0, charSequence0.length(), this.pointF.x, this.pointF.y, this.textPaint);
            if(v1 != 0) {
                canvas0.restoreToCount(v);
            }
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    public Drawable getCheckedIcon() {
    }

    public ColorStateList getChipBackgroundColor() {
        return this.chipBackgroundColor;
    }

    public float getChipCornerRadius() {
        return this.chipCornerRadius;
    }

    public float getChipEndPadding() {
    }

    public Drawable getChipIcon() {
    }

    public float getChipIconSize() {
        return this.chipIconSize;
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

    public void getChipTouchBounds(RectF rectF0) {
    }

    public Drawable getCloseIcon() {
        return this.closeIcon == null ? null : DrawableCompat.Wwwwwwww(this.closeIcon);
    }

    public CharSequence getCloseIconContentDescription() {
    }

    public float getCloseIconEndPadding() {
    }

    public float getCloseIconSize() {
    }

    public float getCloseIconStartPadding() {
        return this.closeIconStartPadding;
    }

    public int[] getCloseIconState() {
    }

    public ColorStateList getCloseIconTint() {
        return this.closeIconTint;
    }

    public void getCloseIconTouchBounds(RectF rectF0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public TextUtils.TruncateAt getEllipsize() {
    }

    public MotionSpec getHideMotionSpec() {
    }

    public float getIconEndPadding() {
    }

    public float getIconStartPadding() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        float f = this.calculateChipIconWidth();
        float f1 = this.chipStartPadding + f + this.textStartPadding + this.getTextWidth();
        float f2 = this.calculateCloseIconWidth();
        return Math.min(Math.round(f1 + this.textEndPadding + f2 + this.chipEndPadding), this.maxWidth);
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override  // android.graphics.drawable.Drawable
    public void getOutline(Outline outline0) {
        Rect rect0 = this.getBounds();
        if(rect0.isEmpty()) {
            outline0.setRoundRect(0, 0, this.getIntrinsicWidth(), this.getIntrinsicHeight(), this.chipCornerRadius);
        }
        else {
            outline0.setRoundRect(rect0, this.chipCornerRadius);
        }
        outline0.setAlpha(((float)this.getAlpha()) / 255.0f);
    }

    public ColorStateList getRippleColor() {
        return this.rippleColor;
    }

    public MotionSpec getShowMotionSpec() {
    }

    public CharSequence getText() {
    }

    public TextAppearance getTextAppearance() {
    }

    public float getTextEndPadding() {
    }

    public float getTextStartPadding() {
        return this.textStartPadding;
    }

    private float getTextWidth() {
    }

    private ColorFilter getTintColorFilter() {
    }

    public boolean getUseCompatRipple() {
    }

    private static boolean hasState(int[] arr_v, int v) {
        if(arr_v == null) {
            return false;
        }
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
        Drawable.Callback drawable$Callback0 = this.getCallback();
        if(drawable$Callback0 != null) {
            drawable$Callback0.invalidateDrawable(this);
        }
    }

    public boolean isCheckable() {
    }

    public boolean isCheckedIconEnabled() {
    }

    public boolean isCheckedIconVisible() {
    }

    public boolean isChipIconEnabled() {
    }

    public boolean isChipIconVisible() {
    }

    @Deprecated
    public boolean isCloseIconEnabled() {
        return this.isCloseIconVisible();
    }

    public boolean isCloseIconStateful() {
    }

    public boolean isCloseIconVisible() {
    }

    private static boolean isStateful(ColorStateList colorStateList0) {
    }

    private static boolean isStateful(Drawable drawable0) {
    }

    private static boolean isStateful(TextAppearance textAppearance0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return (ChipDrawable.isStateful(this.chipBackgroundColor)) || (ChipDrawable.isStateful(this.chipStrokeColor)) || (this.useCompatRipple) && (ChipDrawable.isStateful(this.compatRippleColor)) || (ChipDrawable.isStateful(this.textAppearance)) || (this.canShowCheckedIcon()) || (ChipDrawable.isStateful(this.chipIcon)) || (ChipDrawable.isStateful(this.checkedIcon)) || (ChipDrawable.isStateful(this.tint));
    }

    private void loadFromAttributes(AttributeSet attributeSet0, int v, int v1) {
        TypedArray typedArray0 = ThemeEnforcement.obtainStyledAttributes(this.context, attributeSet0, styleable.Chip, v, v1, new int[0]);
        this.setChipBackgroundColor(MaterialResources.getColorStateList(this.context, typedArray0, styleable.Chip_chipBackgroundColor));
        this.setChipMinHeight(typedArray0.getDimension(styleable.Chip_chipMinHeight, 0.0f));
        this.setChipCornerRadius(typedArray0.getDimension(styleable.Chip_chipCornerRadius, 0.0f));
        this.setChipStrokeColor(MaterialResources.getColorStateList(this.context, typedArray0, styleable.Chip_chipStrokeColor));
        this.setChipStrokeWidth(typedArray0.getDimension(styleable.Chip_chipStrokeWidth, 0.0f));
        this.setRippleColor(MaterialResources.getColorStateList(this.context, typedArray0, styleable.Chip_rippleColor));
        this.setText(typedArray0.getText(styleable.Chip_android_text));
        this.setTextAppearance(MaterialResources.getTextAppearance(this.context, typedArray0, styleable.Chip_android_textAppearance));
        switch(typedArray0.getInt(styleable.Chip_android_ellipsize, 0)) {
            case 1: {
                this.setEllipsize(TextUtils.TruncateAt.START);
                break;
            }
            case 2: {
                this.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                break;
            }
            case 3: {
                this.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.setChipIconVisible(typedArray0.getBoolean(styleable.Chip_chipIconVisible, false));
        if(attributeSet0 != null && attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            this.setChipIconVisible(typedArray0.getBoolean(styleable.Chip_chipIconEnabled, false));
        }
        this.setChipIcon(MaterialResources.getDrawable(this.context, typedArray0, styleable.Chip_chipIcon));
        this.setChipIconTint(MaterialResources.getColorStateList(this.context, typedArray0, styleable.Chip_chipIconTint));
        this.setChipIconSize(typedArray0.getDimension(styleable.Chip_chipIconSize, 0.0f));
        this.setCloseIconVisible(typedArray0.getBoolean(styleable.Chip_closeIconVisible, false));
        if(attributeSet0 != null && attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            this.setCloseIconVisible(typedArray0.getBoolean(styleable.Chip_closeIconEnabled, false));
        }
        this.setCloseIcon(MaterialResources.getDrawable(this.context, typedArray0, styleable.Chip_closeIcon));
        this.setCloseIconTint(MaterialResources.getColorStateList(this.context, typedArray0, styleable.Chip_closeIconTint));
        this.setCloseIconSize(typedArray0.getDimension(styleable.Chip_closeIconSize, 0.0f));
        this.setCheckable(typedArray0.getBoolean(styleable.Chip_android_checkable, false));
        this.setCheckedIconVisible(typedArray0.getBoolean(styleable.Chip_checkedIconVisible, false));
        if(attributeSet0 != null && attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            this.setCheckedIconVisible(typedArray0.getBoolean(styleable.Chip_checkedIconEnabled, false));
        }
        this.setCheckedIcon(MaterialResources.getDrawable(this.context, typedArray0, styleable.Chip_checkedIcon));
        this.setShowMotionSpec(MotionSpec.createFromAttribute(this.context, typedArray0, styleable.Chip_showMotionSpec));
        this.setHideMotionSpec(MotionSpec.createFromAttribute(this.context, typedArray0, styleable.Chip_hideMotionSpec));
        this.setChipStartPadding(typedArray0.getDimension(styleable.Chip_chipStartPadding, 0.0f));
        this.setIconStartPadding(typedArray0.getDimension(styleable.Chip_iconStartPadding, 0.0f));
        this.setIconEndPadding(typedArray0.getDimension(styleable.Chip_iconEndPadding, 0.0f));
        this.setTextStartPadding(typedArray0.getDimension(styleable.Chip_textStartPadding, 0.0f));
        this.setTextEndPadding(typedArray0.getDimension(styleable.Chip_textEndPadding, 0.0f));
        this.setCloseIconStartPadding(typedArray0.getDimension(styleable.Chip_closeIconStartPadding, 0.0f));
        this.setCloseIconEndPadding(typedArray0.getDimension(styleable.Chip_closeIconEndPadding, 0.0f));
        this.setChipEndPadding(typedArray0.getDimension(styleable.Chip_chipEndPadding, 0.0f));
        this.setMaxWidth(typedArray0.getDimensionPixelSize(styleable.Chip_android_maxWidth, 0x7FFFFFFF));
        typedArray0.recycle();
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int v) {
        int v1 = super.onLayoutDirectionChanged(v);
        if(this.showsChipIcon()) {
            v1 |= this.chipIcon.setLayoutDirection(v);
        }
        if(this.showsCheckedIcon()) {
            v1 |= this.checkedIcon.setLayoutDirection(v);
        }
        if(this.showsCloseIcon()) {
            v1 |= this.closeIcon.setLayoutDirection(v);
        }
        if(v1 != 0) {
            this.invalidateSelf();
        }
        return true;
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int v) {
    }

    protected void onSizeChange() {
    }

    private boolean onStateChange(int[] arr_v, int[] arr_v1) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        Drawable.Callback drawable$Callback0 = this.getCallback();
        if(drawable$Callback0 != null) {
            drawable$Callback0.scheduleDrawable(this, runnable0, v);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setCheckable(boolean z) {
    }

    public void setCheckableResource(int v) {
    }

    public void setCheckedIcon(Drawable drawable0) {
    }

    public void setCheckedIconEnabled(boolean z) {
    }

    public void setCheckedIconEnabledResource(int v) {
    }

    public void setCheckedIconResource(int v) {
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
        this.setChipCornerRadius(this.context.getResources().getDimension(v));
    }

    public void setChipEndPadding(float f) {
        if(this.chipEndPadding != f) {
            this.chipEndPadding = f;
            this.invalidateSelf();
            this.onSizeChange();
        }
    }

    public void setChipEndPaddingResource(int v) {
    }

    public void setChipIcon(Drawable drawable0) {
    }

    public void setChipIconEnabled(boolean z) {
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
        this.setChipIconVisible(this.context.getResources().getBoolean(v));
    }

    public void setChipIconVisible(boolean z) {
        if(this.chipIconVisible != z) {
            this.chipIconVisible = z;
            boolean z1 = this.showsChipIcon();
            if(this.showsChipIcon() != z1) {
                if(z1) {
                    this.applyChildDrawable(this.chipIcon);
                }
                else {
                    this.unapplyChildDrawable(this.chipIcon);
                }
                this.invalidateSelf();
                this.onSizeChange();
            }
        }
    }

    public void setChipMinHeight(float f) {
        if(this.chipMinHeight != f) {
            this.chipMinHeight = f;
            this.invalidateSelf();
            this.onSizeChange();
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
        this.setChipStrokeWidth(this.context.getResources().getDimension(v));
    }

    public void setCloseIcon(Drawable drawable0) {
    }

    public void setCloseIconContentDescription(CharSequence charSequence0) {
        if(this.closeIconContentDescription != charSequence0) {
            this.closeIconContentDescription = BidiFormatter.getInstance().unicodeWrap(charSequence0);
            this.invalidateSelf();
        }
    }

    public void setCloseIconEnabled(boolean z) {
    }

    public void setCloseIconEnabledResource(int v) {
    }

    public void setCloseIconEndPadding(float f) {
        if(this.closeIconEndPadding != f) {
            this.closeIconEndPadding = f;
            this.invalidateSelf();
            if(this.showsCloseIcon()) {
                this.onSizeChange();
            }
        }
    }

    public void setCloseIconEndPaddingResource(int v) {
        this.setCloseIconEndPadding(this.context.getResources().getDimension(v));
    }

    public void setCloseIconResource(int v) {
    }

    public void setCloseIconSize(float f) {
    }

    public void setCloseIconSizeResource(int v) {
    }

    public void setCloseIconStartPadding(float f) {
    }

    public void setCloseIconStartPaddingResource(int v) {
    }

    public boolean setCloseIconState(int[] arr_v) {
    }

    public void setCloseIconTint(ColorStateList colorStateList0) {
    }

    public void setCloseIconTintResource(int v) {
        this.setCloseIconTint(AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, v));
    }

    public void setCloseIconVisible(int v) {
    }

    public void setCloseIconVisible(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public void setDelegate(Delegate chipDrawable$Delegate0) {
    }

    public void setEllipsize(TextUtils.TruncateAt textUtils$TruncateAt0) {
    }

    public void setHideMotionSpec(MotionSpec motionSpec0) {
    }

    public void setHideMotionSpecResource(int v) {
    }

    public void setIconEndPadding(float f) {
    }

    public void setIconEndPaddingResource(int v) {
    }

    public void setIconStartPadding(float f) {
        if(this.iconStartPadding != f) {
            this.iconStartPadding = f;
            this.invalidateSelf();
            if(this.calculateChipIconWidth() != this.calculateChipIconWidth()) {
                this.onSizeChange();
            }
        }
    }

    public void setIconStartPaddingResource(int v) {
    }

    public void setMaxWidth(int v) {
    }

    public void setRippleColor(ColorStateList colorStateList0) {
    }

    public void setRippleColorResource(int v) {
        this.setRippleColor(AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.context, v));
    }

    void setShouldDrawText(boolean z) {
    }

    public void setShowMotionSpec(MotionSpec motionSpec0) {
    }

    public void setShowMotionSpecResource(int v) {
        this.setShowMotionSpec(MotionSpec.createFromResource(this.context, v));
    }

    public void setText(CharSequence charSequence0) {
    }

    public void setTextAppearance(TextAppearance textAppearance0) {
    }

    public void setTextAppearanceResource(int v) {
    }

    public void setTextEndPadding(float f) {
        if(this.textEndPadding != f) {
            this.textEndPadding = f;
            this.invalidateSelf();
            this.onSizeChange();
        }
    }

    public void setTextEndPaddingResource(int v) {
    }

    public void setTextResource(int v) {
    }

    public void setTextStartPadding(float f) {
    }

    public void setTextStartPaddingResource(int v) {
        this.setTextStartPadding(this.context.getResources().getDimension(v));
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setUseCompatRipple(boolean z) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
    }

    boolean shouldDrawText() {
    }

    private boolean showsCheckedIcon() {
    }

    private boolean showsChipIcon() {
    }

    private boolean showsCloseIcon() {
    }

    private void unapplyChildDrawable(Drawable drawable0) {
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        Drawable.Callback drawable$Callback0 = this.getCallback();
        if(drawable$Callback0 != null) {
            drawable$Callback0.unscheduleDrawable(this, runnable0);
        }
    }

    private void updateCompatRippleColor() {
    }

    class com.google.android.material.chip.ChipDrawable.1 extends FontCallback {
        com.google.android.material.chip.ChipDrawable.1(ChipDrawable chipDrawable0) {
        }

        @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
        public void onFontRetrievalFailed(int v) {
        }

        @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
        public void onFontRetrieved(Typeface typeface0) {
        }
    }

}

