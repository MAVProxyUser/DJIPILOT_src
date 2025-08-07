package com.amap.api.mapcore.util;

import android.content.Context;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapManager;

public class fm extends fn implements View.OnClickListener {
    private OfflineMapManager a;
    private View b;
    private TextView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private int g;
    private String h;

    public fm(Context context0, OfflineMapManager offlineMapManager0) {
    }

    @Override  // com.amap.api.mapcore.util.fn
    protected void a() {

        class com.amap.api.mapcore.util.fm.1 implements View.OnClickListener {
            final fm a;

            com.amap.api.mapcore.util.fm.1(fm fm0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    public void a(int v, String s) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        try {
            int v = view0.getId();
            if(v == 0x7F070008) {  // dimen:abc_action_bar_overflow_padding_start_material
                switch(this.g) {
                    case 0: {
                        this.d.setText("继续下载");
                        this.a.pause();
                        break;
                    }
                    case -1: 
                    case 3: 
                    case 101: 
                    case 102: 
                    case 103: {
                        this.d.setText("暂停下载");
                        this.a.downloadByCityName(this.h);
                    }
                }
                this.dismiss();
                return;
            }
            switch(v) {
                case 0x7F070009: {  // dimen:abc_action_bar_stacked_max_height
                    if(!TextUtils.isEmpty(this.h)) {
                        this.a.remove(this.h);
                        this.dismiss();
                        return;
                    }
                    return;
                }
                case 0x7F07000A: {  // dimen:abc_action_bar_stacked_tab_max_width
                    break;
                }
                default: {
                    return;
                }
            }
            this.dismiss();
            return;
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }
}

