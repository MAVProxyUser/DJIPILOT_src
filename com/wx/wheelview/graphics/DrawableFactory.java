package com.wx.wheelview.graphics;

import android.graphics.drawable.Drawable;
import com.wx.wheelview.widget.WheelView.Skin;
import com.wx.wheelview.widget.WheelView.WheelViewStyle;

public class DrawableFactory {
    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Skin wheelView$Skin0, int v, int v1, WheelViewStyle wheelView$WheelViewStyle0, int v2, int v3) {
        if(wheelView$Skin0.equals(Skin.Common)) {
            return new CommonDrawable(v, v1, wheelView$WheelViewStyle0, v2, v3);
        }
        return wheelView$Skin0.equals(Skin.Holo) ? new HoloDrawable(v, v1, wheelView$WheelViewStyle0, v2, v3) : new WheelDrawable(v, v1, wheelView$WheelViewStyle0);
    }
}

