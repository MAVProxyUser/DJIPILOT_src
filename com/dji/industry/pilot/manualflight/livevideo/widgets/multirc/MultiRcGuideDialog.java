package com.dji.industry.pilot.manualflight.livevideo.widgets.multirc;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;

public class MultiRcGuideDialog extends Dialog {
    public MultiRcGuideDialog(Context context0, int v, int v1, String s, String s1) {
        super(context0, 0x7F1200FA);  // style:MultiRcGuideDialog
        Window window0 = this.getWindow();
        if(window0 != null) {
            window0.setGravity(0x800033);
            WindowManager.LayoutParams windowManager$LayoutParams0 = window0.getAttributes();
            windowManager$LayoutParams0.x = v - 25;
            windowManager$LayoutParams0.y = v1 + 15;
            window0.setAttributes(windowManager$LayoutParams0);
            window0.setBackgroundDrawable(new ColorDrawable(0));
        }
        this.setCancelable(true);
        TextView textView0 = new TextView(this.getContext());
        SpannableString spannableString0 = new SpannableString(s + s1);
        spannableString0.setSpan(new StyleSpan(1), s.length(), s.length() + s1.length(), 33);
        textView0.setText(spannableString0);
        textView0.setTextColor(0xFF000000);
        textView0.setPadding(100, 100, 100, 100);
        textView0.setBackground(AndUtil.jc(0x7F080663));  // drawable:multi_rc_guide_bg
        this.setContentView(textView0);
    }
}

