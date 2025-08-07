package com.dji.industry.pandora.uikit.materialdialogs.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build.VERSION;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatEditText;
import com.dji.industry.pandora.R.attr;
import com.dji.industry.pandora.uikit.materialdialogs.util.DialogUtils;

public class MDTintHelper {
    private static ColorStateList Wwwww(Context context0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckBox checkBox0, int v) {
        int v1 = DialogUtils.O00(checkBox0.getContext());
        int[] arr_v = {DialogUtils.Wwww(checkBox0.getContext(), attr.colorControlNormal), v, v1, v1};
        MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(checkBox0, new ColorStateList(new int[][]{new int[]{0x101009E, 0xFEFEFF60}, new int[]{0x101009E, 0x10100A0}, new int[]{0xFEFEFF62, 0xFEFEFF60}, new int[]{0xFEFEFF62, 0x10100A0}}, arr_v));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckBox checkBox0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, int v) {
        ColorStateList colorStateList0 = MDTintHelper.Wwwww(editText0.getContext(), v);
        if((editText0 instanceof AppCompatEditText)) {
            ((AppCompatEditText)editText0).setSupportBackgroundTintList(colorStateList0);
        }
        else if(Build.VERSION.SDK_INT >= 21) {
            editText0.setBackgroundTintList(colorStateList0);
        }
        MDTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editText0, v);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressBar progressBar0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressBar progressBar0, int v, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBar seekBar0, int v) {
    }
}

