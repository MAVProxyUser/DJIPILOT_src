package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.BaseSavedState;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageButton;

public class CheckableImageButton extends AppCompatImageButton implements Checkable {
    public interface OnCheckedChangeListener {
        void onCheckedChanged(CheckableImageButton arg1, boolean arg2, boolean arg3);
    }

    static class SaveState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        boolean checked;

        static {
        }

        public SaveState(Parcel parcel0) {
        }

        public SaveState(Parcelable parcelable0) {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.dji.industry.pandora.uikit.widget.CheckableImageButton.SaveState.1 implements Parcelable.Creator {
            public SaveState Wwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public SaveState[] iI(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final int[] CHECKED_STATE_SET;
    private boolean chJ;
    private static final int cnu;
    private static final int cnv;
    private boolean cnw;
    private OnCheckedChangeListener cnx;
    private int mType;

    static {
    }

    public CheckableImageButton(Context context0) {
        super(context0);
    }

    public CheckableImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public CheckableImageButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {
    }

    public void au(boolean z) {
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
    }

    @Override  // android.widget.ImageView
    public int[] onCreateDrawableState(int v) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean performClick() {
        int v = this.mType;
        if(v == 0) {
            this.au(true);
            return super.performClick();
        }
        if(v == 1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwww(true, true);
        }
        return super.performClick();
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
        this.Wwwwwwwwwwwwwwwwwwwwwwww(z, false);
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener checkableImageButton$OnCheckedChangeListener0) {
    }

    @Override  // android.widget.Checkable
    public void toggle() {
    }
}

