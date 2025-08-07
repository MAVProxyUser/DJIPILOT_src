package com.dji.industry.pandora.uikit.materialdialogs.color;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView.LayoutParams;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog.SingleButtonCallback;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.Theme;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDTintHelper;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;
import java.io.Serializable;
import java.util.Locale;

public class ColorChooserDialog extends DialogFragment implements View.OnClickListener, View.OnLongClickListener {
    public static class Builder implements Serializable {
        boolean accentMode;
        boolean allowUserCustom;
        boolean allowUserCustomAlpha;
        final transient Fragment amS;
        int backBtn;
        int cancelBtn;
        final transient FragmentActivity clk;
        int[][] colorsSub;
        int[] colorsTop;
        int customBtn;
        int doneBtn;
        boolean dynamicButtonColor;
        String mediumFont;
        int preselectColor;
        int presetsBtn;
        String regularFont;
        boolean setPreselectionColor;
        String tag;
        Theme theme;
        final int title;
        int titleSub;

        public Builder(Fragment fragment0, int v) {
        }

        public Builder(FragmentActivity fragmentActivity0, int v) {
        }

        public Builder accentMode(boolean z) {
        }

        public Builder allowUserColorInput(boolean z) {
        }

        public Builder allowUserColorInputAlpha(boolean z) {
            this.allowUserCustomAlpha = z;
            return this;
        }

        public Builder backButton(int v) {
        }

        public ColorChooserDialog build() {
            ColorChooserDialog colorChooserDialog0 = new ColorChooserDialog();
            Bundle bundle0 = new Bundle();
            bundle0.putSerializable("builder", this);
            colorChooserDialog0.setArguments(bundle0);
            return colorChooserDialog0;
        }

        public Builder cancelButton(int v) {
            this.cancelBtn = v;
            return this;
        }

        public Builder customButton(int v) {
        }

        public Builder customColors(int v, int[][] arr2_v) {
            Fragment fragment0 = this.amS;
            Context context0 = fragment0 == null ? this.clk : fragment0.getContext();
            this.colorsTop = DialogUtils.Kkkkkkkkkkkkkkkkkkkkk(context0, v);
            this.colorsSub = arr2_v;
            return this;
        }

        public Builder customColors(int[] arr_v, int[][] arr2_v) {
        }

        public Builder doneButton(int v) {
        }

        public Builder dynamicButtonColor(boolean z) {
        }

        public Builder preselect(int v) {
        }

        public Builder presetsButton(int v) {
        }

        public ColorChooserDialog show() {
        }

        public Builder tag(String s) {
        }

        public Builder theme(Theme theme0) {
            this.theme = theme0;
            return this;
        }

        public Builder titleSub(int v) {
        }

        public Builder typeface(String s, String s1) {
        }
    }

    public interface ColorCallback {
        void Wwwwwwwwwwww(ColorChooserDialog arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog arg1, int arg2);
    }

    class ColorGridAdapter extends BaseAdapter {
        final ColorChooserDialog clj;

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
            return (long)v;
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
            if(view0 == null) {
                view0 = new CircleView(ColorChooserDialog.this.getContext());
                view0.setLayoutParams(new AbsListView.LayoutParams(ColorChooserDialog.Wwwwwwwwwwwwww(ColorChooserDialog.this), ColorChooserDialog.Wwwwwwwwwwwwww(ColorChooserDialog.this)));
            }
            int v1 = ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog.this) ? ColorChooserDialog.Wwwwwwwwwwwwwwwww(ColorChooserDialog.this)[ColorChooserDialog.Wwwwwwwwwwwwwwww(ColorChooserDialog.this)][v] : ColorChooserDialog.Wwwwwwwwwwwwwww(ColorChooserDialog.this)[v];
            ((CircleView)view0).setBackgroundColor(v1);
            if(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog.this)) {
                ((CircleView)view0).setSelected(ColorChooserDialog.Wwwwwwwwwwwww(ColorChooserDialog.this) == v);
            }
            else {
                ((CircleView)view0).setSelected(ColorChooserDialog.Wwwwwwwwwwwwwwww(ColorChooserDialog.this) == v);
            }
            ((CircleView)view0).setTag(String.format("%d:%d", v, v1));
            ((CircleView)view0).setOnClickListener(ColorChooserDialog.this);
            ((CircleView)view0).setOnLongClickListener(ColorChooserDialog.this);
            return view0;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Tag extends Enum {
        public static final enum Tag ACCENT;
        public static final enum Tag CUSTOM;
        public static final enum Tag PRIMARY;
        private static final Tag[] cll;
        private String value;

        static {
        }

        private Tag(String s, int v, String s1) {
        }

        @Override
        public String toString() {
        }

        public static Tag valueOf(String s) {
        }

        public static Tag[] values() {
        }
    }

    private int ckS;
    private ColorCallback ckT;
    private GridView ckU;
    private View ckV;
    private EditText ckW;
    private View ckX;
    private TextWatcher ckY;
    private SeekBar ckZ;
    private TextView cla;
    private SeekBar clb;
    private TextView clc;
    private SeekBar cld;
    private TextView cle;
    private SeekBar clf;
    private TextView clg;
    private SeekBar.OnSeekBarChangeListener clh;
    private int cli;
    private int[][] colorsSub;
    private int[] colorsTop;

    private void Si() {
    }

    private boolean Sj() {
    }

    private int Sk() {
    }

    private int Sl() {
    }

    public int Sm() {
    }

    public String Sn() {
    }

    public boolean So() {
    }

    private void Sp() {
        MaterialDialog materialDialog0 = (MaterialDialog)this.getDialog();
        if(materialDialog0 == null) {
            return;
        }
        if(this.Sr().dynamicButtonColor) {
            int v = this.Sq();
            if(Color.alpha(v) < 0x40 || Color.red(v) > 0xF7 && Color.green(v) > 0xF7 && Color.blue(v) > 0xF7) {
                v = Color.parseColor("#DEDEDE");
            }
            if(this.Sr().dynamicButtonColor) {
                materialDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction.POSITIVE).setTextColor(v);
                materialDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction.NEGATIVE).setTextColor(v);
                materialDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction.NEUTRAL).setTextColor(v);
            }
            if(this.clb != null) {
                if(this.ckZ.getVisibility() == 0) {
                    MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ckZ, v);
                }
                MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clb, v);
                MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cld, v);
                MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clf, v);
            }
        }
    }

    private int Sq() {
    }

    private Builder Sr() {
    }

    static int Wwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int Wwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int[] Wwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int Wwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int[][] Wwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static TextView Wwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
        return colorChooserDialog0.clc;
    }

    static EditText Wwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static SeekBar Wwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static SeekBar Wwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static SeekBar Wwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static SeekBar Wwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static ColorCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0) {

        class com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.5 implements TextWatcher {
            final ColorChooserDialog clj;

            com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.5(ColorChooserDialog colorChooserDialog0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                try {
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj, Color.parseColor(("#" + charSequence0.toString())));
                }
                catch(IllegalArgumentException unused_ex) {
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj, 0xFF000000);
                }
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj).setBackgroundColor(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj));
                if(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.clj).getVisibility() == 0) {
                    int v3 = Color.alpha(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj));
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.clj).setProgress(v3);
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwww(this.clj).setText(String.format(Locale.US, "%d", v3));
                }
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwww(this.clj).setProgress(Color.red(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj)));
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwww(this.clj).setProgress(Color.green(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj)));
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwww(this.clj).setProgress(Color.blue(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj)));
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj, false);
                this.clj.ir(-1);
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj, -1);
                ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj);
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.6 implements SeekBar.OnSeekBarChangeListener {
            final ColorChooserDialog clj;

            com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.6(ColorChooserDialog colorChooserDialog0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    public static ColorChooserDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, Tag colorChooserDialog$Tag0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0, MaterialDialog materialDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorChooserDialog colorChooserDialog0, boolean z) {
    }

    private void Xxxxxxxxx(int v, int v1) {
    }

    private void aq(boolean z) {
    }

    private void invalidate() {
    }

    private void ir(int v) {
    }

    private void is(int v) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onAttach(Context context0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {

        class com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.1 implements DialogInterface.OnShowListener {
            final ColorChooserDialog clj;

            com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.1() {
                ColorChooserDialog.this = colorChooserDialog0;
                super();
            }

            @Override  // android.content.DialogInterface$OnShowListener
            public void onShow(DialogInterface dialogInterface0) {
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.2 implements SingleButtonCallback {
            final ColorChooserDialog clj;

            com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.2() {
                ColorChooserDialog.this = colorChooserDialog0;
                super();
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.3 implements SingleButtonCallback {
            final ColorChooserDialog clj;

            com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.3(ColorChooserDialog colorChooserDialog0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
                if(ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj)) {
                    int v = ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj).cancelBtn;
                    materialDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogAction.NEGATIVE, v);
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj, false);
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj, -1);
                    ColorChooserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.clj);
                    return;
                }
                materialDialog0.cancel();
            }
        }


        class com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.4 implements SingleButtonCallback {
            final ColorChooserDialog clj;

            com.dji.industry.pandora.uikit.materialdialogs.color.ColorChooserDialog.4(ColorChooserDialog colorChooserDialog0) {
            }

            @Override  // com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog$SingleButtonCallback
            public void onClick(MaterialDialog materialDialog0, DialogAction dialogAction0) {
            }
        }

    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onDismiss(DialogInterface dialogInterface0) {
        super.onDismiss(dialogInterface0);
        ColorCallback colorChooserDialog$ColorCallback0 = this.ckT;
        if(colorChooserDialog$ColorCallback0 != null) {
            colorChooserDialog$ColorCallback0.Wwwwwwwwwwww(this);
        }
    }

    @Override  // android.view.View$OnLongClickListener
    public boolean onLongClick(View view0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        bundle0.putInt("top_index", this.Sk());
        bundle0.putBoolean("in_sub", this.Sj());
        bundle0.putInt("sub_index", this.Sl());
        bundle0.putBoolean("in_custom", this.ckV != null && this.ckV.getVisibility() == 0);
    }

    public ColorChooserDialog show() {
    }
}

