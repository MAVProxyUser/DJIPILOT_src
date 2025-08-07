package com.mapbox.mapboxsdk.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.ImageView;
import androidx.core.widget.ImageViewCompat;
import com.mapbox.mapboxsdk.exceptions.ConversionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ColorUtils {
    public static ColorStateList Cl(int v) {
        return new ColorStateList(new int[][]{new int[]{0x10100A7}, new int[0]}, new int[]{v, v});
    }

    public static String Cm(int v) {
    }

    public static float[] Cn(int v) {
        return new float[]{((float)(v >> 16 & 0xFF)), ((float)(v >> 8 & 0xFF)), ((float)(v & 0xFF)), ((float)(v >> 24 & 0xFF)) / 255.0f};
    }

    public static float[] Co(int v) {
    }

    private static int Illllllllllllllllllllllllll(Context context0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, int v) {
        ImageViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView0, ColorUtils.Cl(v));
    }

    public static int Zzzz(Context context0) {
    }

    public static int Zzzzz(Context context0) {
    }

    public static int bX(Context context0) {
    }

    public static int sp(String s) {
        Matcher matcher0 = Pattern.compile("rgba?\\s*\\(\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\)").matcher(s);
        if((matcher0.matches()) && matcher0.groupCount() == 3) {
            return Color.rgb(((int)Float.parseFloat(matcher0.group(1))), ((int)Float.parseFloat(matcher0.group(2))), ((int)Float.parseFloat(matcher0.group(3))));
        }
        if((matcher0.matches()) && matcher0.groupCount() == 4) {
            return Color.argb(((int)(Float.parseFloat(matcher0.group(4)) * 255.0f)), ((int)Float.parseFloat(matcher0.group(1))), ((int)Float.parseFloat(matcher0.group(2))), ((int)Float.parseFloat(matcher0.group(3))));
        }
        throw new ConversionException("Not a valid rgb/rgba value");
    }
}

