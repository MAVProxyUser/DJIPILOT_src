package com.dji.industry.pilot.homepage.setting.language;

import android.app.AlertDialog.Builder;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;

final class MultilingualSettingActivity.onCreate.1 implements AdapterView.OnItemClickListener {
    final MultilingualSettingActivity eLX;

    MultilingualSettingActivity.onCreate.1(MultilingualSettingActivity multilingualSettingActivity0) {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public final void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        new AlertDialog.Builder(this.eLX).setTitle(0x7F111011).setPositiveButton(0x7F1100E4, new DialogInterface.OnClickListener(v) {  // string:home_menu_language_setting_tip "Save changes to language settings?"
            final MultilingualSettingActivity.onCreate.1 eLY;
            final int eLZ;

            {
                this.eLY = multilingualSettingActivity$onCreate$10;
                this.eLZ = v;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public final void onClick(DialogInterface dialogInterface0, int v) {
            }
        }).setNegativeButton(0x7F110294, null).show();  // string:cancel "Cancel"
    }
}

