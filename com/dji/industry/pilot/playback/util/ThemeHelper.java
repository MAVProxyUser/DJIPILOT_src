package com.dji.industry.pilot.playback.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.typeface.IIcon;
import java.lang.reflect.Field;
import java.util.ArrayList;

public class ThemeHelper {
    private Context context;
    public static final int gln;
    public static final int glo;
    public static final int glp;
    private int glq;
    private int glr;
    private int gls;

    public ThemeHelper(Context context0) {
    }

    public void Kkkkk(Drawable drawable0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
        if(!z) {
            this.glq = v;
        }
    }

    public ArrayAdapter Wwwwwwwwwwwwwww(ArrayList arrayList0) {
        switch(this.bzn()) {
            case 2: 
            case 3: {
                return new ArrayAdapter(this.context, 0x7F0D02FC, arrayList0);  // layout:spinner_item_light
            }
            default: {
                return new ArrayAdapter(this.context, 0x7F0D02FB, arrayList0);  // layout:spinner_item_dark
            }
        }
    }

    public static int Wwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, int v) {
        try {
            Field field0 = TextView.class.getDeclaredField("mCursorDrawableRes");
            field0.setAccessible(true);
            int v1 = field0.getInt(editText0);
            Field field1 = TextView.class.getDeclaredField("mEditor");
            field1.setAccessible(true);
            Object object0 = field1.get(editText0);
            Field field2 = object0.getClass().getDeclaredField("mCursorDrawable");
            field2.setAccessible(true);
            Drawable[] arr_drawable = {ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editText0.getContext(), v1), ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editText0.getContext(), v1)};
            arr_drawable[0].setColorFilter(v, PorterDuff.Mode.SRC_IN);
            arr_drawable[1].setColorFilter(v, PorterDuff.Mode.SRC_IN);
            field2.set(object0, arr_drawable);
        }
        catch(Throwable unused_ex) {
        }
    }

    public IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIcon iIcon0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScrollView scrollView0) {
    }

    public static IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, IIcon iIcon0) {
    }

    public IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIcon iIcon0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioButton radioButton0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBar seekBar0) {
        seekBar0.getProgressDrawable().setColorFilter(new PorterDuffColorFilter(this.bzm(), PorterDuff.Mode.SRC_IN));
        seekBar0.getThumb().setColorFilter(new PorterDuffColorFilter(this.bzm(), PorterDuff.Mode.SRC_IN));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitchCompat switchCompat0, int v) {
    }

    public static Drawable Zz(Context context0) {
    }

    public static int Zzz(Context context0) {
    }

    public static int Zzzz(Context context0) {
    }

    public static int Zzzzz(Context context0) {
    }

    private ColorStateList bCj() {
    }

    public void bzg() {
    }

    public int bzm() {
    }

    public int bzn() {
    }

    public Drawable bzo() {
    }

    public int bzp() {
    }

    public int bzq() {
    }

    public int bzr() {
    }

    public int bzs() {
    }

    public int bzt() {
    }

    public int bzu() {
        switch(this.bzn()) {
            case 2: {
                return 0x7F120002;  // style:AlertDialog_Dark
            }
            case 3: {
                return 0x7F120003;  // style:AlertDialog_Dark_Amoled
            }
            default: {
                return 0x7F120004;  // style:AlertDialog_Light
            }
        }
    }

    public int bzv() {
    }

    public int bzw() {
    }

    public int getBackgroundColor() {
    }

    public int getColor(int v) {
        return ContextCompat.Wwwwwwwwwwwwwwwww(this.context, v);
    }

    public int getPrimaryColor() {
    }

    public int getTextColor() {
    }
}

