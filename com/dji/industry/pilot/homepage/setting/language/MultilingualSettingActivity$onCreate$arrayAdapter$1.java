package com.dji.industry.pilot.homepage.setting.language;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MultilingualSettingActivity.onCreate.arrayAdapter.1 extends ArrayAdapter {
    final MultilingualSettingActivity eLX;

    MultilingualSettingActivity.onCreate.arrayAdapter.1(MultilingualSettingActivity multilingualSettingActivity0, Context context0, int v, List list0) {
        this.eLX = multilingualSettingActivity0;
        super(context0, v, list0);
    }

    @Override  // android.widget.ArrayAdapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(viewGroup0, "parent");
        View view1 = super.getView(v, view0, viewGroup0);
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(view1, "super.getView(position, convertView, parent)");
        if((view1 instanceof TextView)) {
            if(this.eLX.aUy() == v) {
                ((TextView)view1).setCompoundDrawables(null, null, this.eLX.aUx(), null);
                Context context0 = this.getContext();
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(context0, "context");
                ((TextView)view1).setTextColor(context0.getResources().getColor(0x7F0600C7));  // color:dic_color_c10_sea_blue
                return view1;
            }
            ((TextView)view1).setCompoundDrawables(null, null, null, null);
            Context context1 = this.getContext();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(context1, "context");
            ((TextView)view1).setTextColor(context1.getResources().getColor(0x7F060138));  // color:gdpr_text_dark_gray
        }
        return view1;
    }
}

