package dji.publics.DJIUI;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup.LayoutParams;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import java.util.HashMap;

public class DJISengmentedGroup extends RadioGroup {
    class LayoutSelector {
        private final int DISABLE_LAYOUT;
        private final int SELECTED_LAYOUT;
        private final int UNSELECTED_LAYOUT;
        private int child;
        private int children;
        private float r;
        private final float r1;
        private final float[] rBot;
        private final float[] rDefault;
        private final float[] rLeft;
        private final float[] rMiddle;
        private final float[] rRight;
        private final float[] rTop;
        private float[] radii;

        public LayoutSelector(DJISengmentedGroup dJISengmentedGroup0, float f) {
        }

        private int getChildIndex(View view0) {
        }

        public float[] getChildRadii(View view0) {
            this.setChildRadii(this.getChildren(), this.getChildIndex(view0));
            return this.radii;
        }

        private int getChildren() {
        }

        public int getDisable() {
        }

        public int getSelected() {
        }

        public int getUnselected() {
            return this.UNSELECTED_LAYOUT;
        }

        private void setChildRadii(int v, int v1) {
        }
    }

    public interface OnSgCheckedChangeListener {
        void onCheckedChanged(DJISengmentedGroup arg1, int arg2, int arg3);
    }

    private RadioGroup.OnCheckedChangeListener mCheckedChangeListener;
    private int mCheckedTextColor;
    private String[] mChildAr;
    private RadioButton[] mChilds;
    private float mChileTextSize;
    private Float mCornerRadius;
    private int mDisableColor;
    private HashMap mDrawableMap;
    private int mLastCheckId;
    private LayoutSelector mLayoutSelector;
    private int mMarginDp;
    private OnSgCheckedChangeListener mSgCheckedChangeListener;
    private int mTintColor;
    private int mUnCheckedTintColor;
    private Resources resources;

    public DJISengmentedGroup(Context context0) {
    }

    public DJISengmentedGroup(Context context0, AttributeSet attributeSet0) {
    }

    static int access$000(DJISengmentedGroup dJISengmentedGroup0) {
    }

    static int access$002(DJISengmentedGroup dJISengmentedGroup0, int v) {
    }

    static HashMap access$100(DJISengmentedGroup dJISengmentedGroup0) {
    }

    static OnSgCheckedChangeListener access$200(DJISengmentedGroup dJISengmentedGroup0) {
    }

    static RadioGroup.OnCheckedChangeListener access$300(DJISengmentedGroup dJISengmentedGroup0) {
    }

    private void addButton(int v) {
    }

    public void checkButton(int v) {
        RadioButton radioButton0 = (RadioButton)this.findViewById(v);
        if(radioButton0 != null) {
            radioButton0.setChecked(true);
        }
    }

    private void initAttrs(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.RadioGroup
    protected void onFinishInflate() {
    }

    @Override  // android.view.ViewGroup
    public void onViewRemoved(View view0) {
    }

    public void setChecked(int v, boolean z) {
    }

    public void setDatas(String[] arr_s) {
    }

    public void setEnabled(int v, boolean z) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        RadioButton[] arr_radioButton = this.mChilds;
        if(arr_radioButton == null) {
            super.setEnabled(z);
        }
        else {
            for(int v = 0; v < arr_radioButton.length; ++v) {
                arr_radioButton[v].setEnabled(z);
            }
        }
        this.updateBackground();
    }

    @Override  // android.widget.RadioGroup
    public void setOnCheckedChangeListener(RadioGroup.OnCheckedChangeListener radioGroup$OnCheckedChangeListener0) {
    }

    public void setOnSgCheckedChangeListener(OnSgCheckedChangeListener dJISengmentedGroup$OnSgCheckedChangeListener0) {
    }

    public void setTintColor(int v) {
    }

    public void setTintColor(int v, int v1) {
    }

    public void setUnCheckedTintColor(int v, int v1) {
        this.mUnCheckedTintColor = v;
        this.updateBackground();
    }

    private void updateBackground(View view0) {
        int v = this.mLayoutSelector.getUnselected();
        int v1 = this.mLayoutSelector.getDisable();
        Drawable drawable0 = this.resources.getDrawable(this.mLayoutSelector.getSelected()).mutate();
        Drawable drawable1 = this.resources.getDrawable(v).mutate();
        Drawable drawable2 = this.resources.getDrawable(v1).mutate();
        ((GradientDrawable)drawable0).setColor(this.mTintColor);
        ((GradientDrawable)drawable0).setStroke(this.mMarginDp, this.mTintColor);
        ((GradientDrawable)drawable1).setStroke(this.mMarginDp, this.mTintColor);
        ((GradientDrawable)drawable1).setColor(this.mUnCheckedTintColor);
        ((GradientDrawable)drawable0).setCornerRadii(this.mLayoutSelector.getChildRadii(view0));
        ((GradientDrawable)drawable1).setCornerRadii(this.mLayoutSelector.getChildRadii(view0));
        ((GradientDrawable)drawable2).setCornerRadii(this.mLayoutSelector.getChildRadii(view0));
        GradientDrawable gradientDrawable0 = (GradientDrawable)this.resources.getDrawable(v).mutate();
        gradientDrawable0.setStroke(this.mMarginDp, this.mTintColor);
        gradientDrawable0.setColor(this.mUnCheckedTintColor);
        gradientDrawable0.setCornerRadii(this.mLayoutSelector.getChildRadii(view0));
        gradientDrawable0.setColor(Color.argb(50, Color.red(this.mTintColor), Color.green(this.mTintColor), Color.blue(this.mTintColor)));
        LayerDrawable layerDrawable0 = new LayerDrawable(new Drawable[]{drawable1, gradientDrawable0});
        TransitionDrawable transitionDrawable0 = new TransitionDrawable(new Drawable[]{drawable1, drawable0});
        if(((RadioButton)view0).isChecked()) {
            transitionDrawable0.reverseTransition(0);
        }
        StateListDrawable stateListDrawable0 = new StateListDrawable();
        stateListDrawable0.addState(new int[]{0xFEFEFF60, 0x10100A7}, layerDrawable0);
        stateListDrawable0.addState(new int[]{0xFEFEFF62}, drawable2);
        stateListDrawable0.addState(StateSet.WILD_CARD, transitionDrawable0);
        this.mDrawableMap.put(Integer.valueOf(view0.getId()), transitionDrawable0);
        if(Build.VERSION.SDK_INT >= 16) {
            view0.setBackground(stateListDrawable0);
        }
        else {
            view0.setBackgroundDrawable(stateListDrawable0);
        }
        super.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override  // android.widget.RadioGroup$OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup0, int v) {
            }
        });
        if(!this.isEnabled()) {
            if(Build.VERSION.SDK_INT >= 16) {
                view0.setBackground(drawable2);
                return;
            }
            view0.setBackgroundDrawable(drawable2);
        }
    }

    public void updateBackground() {
        this.mDrawableMap = new HashMap();
        int v = super.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            this.updateBackground(view0);
            if(v1 == v - 1) {
                return;
            }
            RadioGroup.LayoutParams radioGroup$LayoutParams0 = (RadioGroup.LayoutParams)view0.getLayoutParams();
            RadioGroup.LayoutParams radioGroup$LayoutParams1 = new RadioGroup.LayoutParams(radioGroup$LayoutParams0.width, radioGroup$LayoutParams0.height, radioGroup$LayoutParams0.weight);
            if(this.getOrientation() == 0) {
                radioGroup$LayoutParams1.setMargins(0, 0, -this.mMarginDp, 0);
            }
            else {
                radioGroup$LayoutParams1.setMargins(0, 0, 0, -this.mMarginDp);
            }
            view0.setLayoutParams(radioGroup$LayoutParams1);
        }
    }
}

