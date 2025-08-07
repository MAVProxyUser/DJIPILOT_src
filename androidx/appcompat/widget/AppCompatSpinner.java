package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.database.DataSetObserver;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.TintableBackgroundView;

public class AppCompatSpinner extends Spinner implements TintableBackgroundView {
    static class DropDownAdapter implements ListAdapter, SpinnerAdapter {
        private SpinnerAdapter nu;
        private ListAdapter nv;

        public DropDownAdapter(SpinnerAdapter spinnerAdapter0, Resources.Theme resources$Theme0) {
            this.nu = spinnerAdapter0;
            if((spinnerAdapter0 instanceof ListAdapter)) {
                this.nv = (ListAdapter)spinnerAdapter0;
            }
            if(resources$Theme0 != null) {
                if(Build.VERSION.SDK_INT >= 23 && ((spinnerAdapter0 instanceof ThemedSpinnerAdapter))) {
                    if(((ThemedSpinnerAdapter)spinnerAdapter0).getDropDownViewTheme() != resources$Theme0) {
                        ((ThemedSpinnerAdapter)spinnerAdapter0).setDropDownViewTheme(resources$Theme0);
                        return;
                    }
                }
                else if(((spinnerAdapter0 instanceof androidx.appcompat.widget.ThemedSpinnerAdapter)) && ((androidx.appcompat.widget.ThemedSpinnerAdapter)spinnerAdapter0).getDropDownViewTheme() == null) {
                    ((androidx.appcompat.widget.ThemedSpinnerAdapter)spinnerAdapter0).setDropDownViewTheme(resources$Theme0);
                }
            }
        }

        @Override  // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return this.nv == null ? true : this.nv.areAllItemsEnabled();
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.SpinnerAdapter
        public View getDropDownView(int v, View view0, ViewGroup viewGroup0) {
            return this.nu == null ? null : this.nu.getDropDownView(v, view0, viewGroup0);
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public int getItemViewType(int v) {
            return 0;
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }

        @Override  // android.widget.Adapter
        public int getViewTypeCount() {
        }

        @Override  // android.widget.Adapter
        public boolean hasStableIds() {
        }

        @Override  // android.widget.Adapter
        public boolean isEmpty() {
        }

        @Override  // android.widget.ListAdapter
        public boolean isEnabled(int v) {
            return this.nv == null ? true : this.nv.isEnabled(v);
        }

        @Override  // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver0) {
        }

        @Override  // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver0) {
        }
    }

    class DropdownPopup extends ListPopupWindow {
        ListAdapter O00000;
        final AppCompatSpinner nt;
        private CharSequence nw;
        private final Rect nx;

        public DropdownPopup(AppCompatSpinner appCompatSpinner0, Context context0, AttributeSet attributeSet0, int v) {

            class androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.1 implements AdapterView.OnItemClickListener {
                final AppCompatSpinner ny;
                final DropdownPopup nz;

                androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.1(DropdownPopup appCompatSpinner$DropdownPopup0, AppCompatSpinner appCompatSpinner0) {
                }

                @Override  // android.widget.AdapterView$OnItemClickListener
                public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
                    this.nz.nt.setSelection(v);
                    if(this.nz.nt.getOnItemClickListener() != null) {
                        long v2 = this.nz.O00000.getItemId(v);
                        this.nz.nt.performItemClick(view0, v, v2);
                    }
                    this.nz.dismiss();
                }
            }

        }

        void Mmmmmmmm() {
        }

        boolean Wwwwwwwwwwwwwwwww(View view0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
            this.nw = charSequence0;
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DropdownPopup appCompatSpinner$DropdownPopup0) {
        }

        public CharSequence getHintText() {
        }

        @Override  // androidx.appcompat.widget.ListPopupWindow
        public void setAdapter(ListAdapter listAdapter0) {
        }

        @Override  // androidx.appcompat.widget.ListPopupWindow
        public void show() {

            class androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.2 implements ViewTreeObserver.OnGlobalLayoutListener {
                final DropdownPopup nz;

                androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.2(DropdownPopup appCompatSpinner$DropdownPopup0) {
                }

                @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
                public void onGlobalLayout() {
                }
            }


            class androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.3 implements PopupWindow.OnDismissListener {
                final ViewTreeObserver.OnGlobalLayoutListener nA;
                final DropdownPopup nz;

                androidx.appcompat.widget.AppCompatSpinner.DropdownPopup.3(DropdownPopup appCompatSpinner$DropdownPopup0, ViewTreeObserver.OnGlobalLayoutListener viewTreeObserver$OnGlobalLayoutListener0) {
                }

                @Override  // android.widget.PopupWindow$OnDismissListener
                public void onDismiss() {
                    ViewTreeObserver viewTreeObserver0 = this.nz.nt.getViewTreeObserver();
                    if(viewTreeObserver0 != null) {
                        viewTreeObserver0.removeGlobalOnLayoutListener(this.nA);
                    }
                }
            }

        }
    }

    private static final int MODE_DIALOG;
    private static final int MODE_DROPDOWN;
    private static final String TAG;
    private ForwardingListener hm;
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private final Context mPopupContext;
    final Rect mTempRect;
    private static final int[] nk;
    private static final int nm;
    private static final int nn;
    private SpinnerAdapter no;
    private final boolean np;
    DropdownPopup nq;
    int nr;

    static {
    }

    public AppCompatSpinner(Context context0) {
    }

    public AppCompatSpinner(Context context0, int v) {
        this(context0, null, attr.spinnerStyle, v);
    }

    public AppCompatSpinner(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatSpinner(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, -1);
    }

    public AppCompatSpinner(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public AppCompatSpinner(Context context0, AttributeSet attributeSet0, int v, int v1, Resources.Theme resources$Theme0) {

        class androidx.appcompat.widget.AppCompatSpinner.1 extends ForwardingListener {
            final DropdownPopup ns;
            final AppCompatSpinner nt;

            androidx.appcompat.widget.AppCompatSpinner.1(AppCompatSpinner appCompatSpinner0, View view0, DropdownPopup appCompatSpinner$DropdownPopup0) {
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            public boolean Ssssssssss() {
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            public ShowableListMenu Sssssssssss() {
                return this.ns;
            }
        }

    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerAdapter spinnerAdapter0, Drawable drawable0) {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    @Override  // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
    }

    @Override  // android.widget.Spinner
    public int getDropDownVerticalOffset() {
    }

    @Override  // android.widget.Spinner
    public int getDropDownWidth() {
    }

    @Override  // android.widget.Spinner
    public Drawable getPopupBackground() {
    }

    @Override  // android.widget.Spinner
    public Context getPopupContext() {
    }

    @Override  // android.widget.Spinner
    public CharSequence getPrompt() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
    }

    @Override  // android.widget.Spinner
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.Spinner
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.widget.Spinner
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.widget.Spinner
    public boolean performClick() {
    }

    @Override  // android.widget.Spinner
    public void setAdapter(Adapter adapter0) {
    }

    @Override  // android.widget.Spinner
    public void setAdapter(SpinnerAdapter spinnerAdapter0) {
        if(!this.np) {
            this.no = spinnerAdapter0;
            return;
        }
        super.setAdapter(spinnerAdapter0);
        if(this.nq != null) {
            Context context0 = this.mPopupContext == null ? this.getContext() : this.mPopupContext;
            this.nq.setAdapter(new DropDownAdapter(spinnerAdapter0, context0.getTheme()));
        }
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        AppCompatBackgroundHelper appCompatBackgroundHelper0 = this.mBackgroundTintHelper;
        if(appCompatBackgroundHelper0 != null) {
            appCompatBackgroundHelper0.Wwwwwwwwwwwwwwwwwwwwwwwwww(drawable0);
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
    }

    @Override  // android.widget.Spinner
    public void setDropDownHorizontalOffset(int v) {
    }

    @Override  // android.widget.Spinner
    public void setDropDownVerticalOffset(int v) {
    }

    @Override  // android.widget.Spinner
    public void setDropDownWidth(int v) {
    }

    @Override  // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.Spinner
    public void setPopupBackgroundResource(int v) {
    }

    @Override  // android.widget.Spinner
    public void setPrompt(CharSequence charSequence0) {
        DropdownPopup appCompatSpinner$DropdownPopup0 = this.nq;
        if(appCompatSpinner$DropdownPopup0 != null) {
            appCompatSpinner$DropdownPopup0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0);
            return;
        }
        super.setPrompt(charSequence0);
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

