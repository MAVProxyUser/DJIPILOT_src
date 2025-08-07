package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.dji.industry.pandora.R.styleable;

public class EditText extends AppCompatEditText {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class BackgroundState extends Enum {
        public static final enum BackgroundState Error;
        public static final enum BackgroundState Normal;
        private static final BackgroundState[] cnX;

        static {
        }

        private BackgroundState(String s, int v) {
        }

        public static BackgroundState valueOf(String s) {
            return (BackgroundState)Enum.valueOf(BackgroundState.class, s);
        }

        public static BackgroundState[] values() {
        }
    }

    public interface OnRightDrawableClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText arg1, Drawable arg2);
    }

    Drawable cgi;
    Drawable cnT;
    Drawable cnU;
    private BackgroundState cnV;
    private OnRightDrawableClickListener cnW;

    public EditText(Context context0) {
    }

    public EditText(Context context0, AttributeSet attributeSet0) {
    }

    public EditText(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected void SW() {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.EditText);
            this.cnU = typedArray0.getDrawable(styleable.EditText_errorBackground);
            typedArray0.recycle();
        }
        this.cgi = this.getBackground();
    }

    public OnRightDrawableClickListener getOnRightDrawableClickListener() {
        return this.cnW;
    }

    @Override  // android.widget.TextView
    protected void onFocusChanged(boolean z, int v, Rect rect0) {
    }

    @Override  // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        super.onTextChanged(charSequence0, v, v1, v2);
        this.SW();
        this.setErrorState(false);
    }

    @Override  // android.widget.TextView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setBackgroundState(BackgroundState editText$BackgroundState0) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    public void setErrorState(boolean z) {
    }

    public void setOnRightDrawableClickListener(OnRightDrawableClickListener editText$OnRightDrawableClickListener0) {
    }
}

