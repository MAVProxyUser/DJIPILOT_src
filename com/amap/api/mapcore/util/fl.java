package com.amap.api.mapcore.util;

import android.app.Activity;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapActivity;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import java.util.ArrayList;
import java.util.List;

public class fl extends BaseAdapter {
    public final class a {
        public TextView a;
        public TextView b;
        public TextView c;
        public ImageView d;
        final fl e;

        public a(fl fl0) {
        }
    }

    private List a;
    private OfflineMapManager b;
    private Activity c;

    public fl(List list0, OfflineMapManager offlineMapManager0, OfflineMapActivity offlineMapActivity0) {
        this.a = new ArrayList();
        this.b = offlineMapManager0;
        this.c = offlineMapActivity0;
    }

    static OfflineMapManager a(fl fl0) {
    }

    public void a(List list0) {
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.a.size();
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        a fl$a0;
        try {
            OfflineMapCity offlineMapCity0 = (OfflineMapCity)this.a.get(v);
            if(view0 == null) {
                fl$a0 = new a(this);
                view0 = fs.a(this.c, 0x7F030002, null);  // array:activate_industry_type_safety_name
                fl$a0.a = (TextView)view0.findViewById(0x7F07000B);  // dimen:abc_action_bar_subtitle_bottom_margin_material
                fl$a0.b = (TextView)view0.findViewById(0x7F07000F);  // dimen:abc_action_button_min_width_overflow_material
                fl$a0.c = (TextView)view0.findViewById(0x7F07000D);  // dimen:abc_action_button_min_height_material
                fl$a0.d = (ImageView)view0.findViewById(0x7F07000E);  // dimen:abc_action_button_min_width_material
                view0.setTag(fl$a0);
            }
            else {
                fl$a0 = (a)view0.getTag();
            }
            fl$a0.d.setOnClickListener(new View.OnClickListener(fl$a0, offlineMapCity0) {
                final a a;
                final OfflineMapCity b;
                final fl c;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            });
            fl$a0.c.setVisibility(0);
            fl$a0.a.setText(offlineMapCity0.getCity());
            fl$a0.b.setText(((double)(((int)(((double)offlineMapCity0.getSize()) / 1024.0 / 1024.0 * 100.0)))) / 100.0 + " M");
            switch(offlineMapCity0.getState()) {
                case 0: 
                case 1: {
                    fl$a0.d.setVisibility(8);
                    fl$a0.c.setText("下载中");
                    return view0;
                }
                case 2: {
                    fl$a0.d.setVisibility(8);
                    fl$a0.c.setText("等待下载");
                    return view0;
                }
                case 3: {
                    fl$a0.d.setVisibility(8);
                    fl$a0.c.setText("暂停中");
                    return view0;
                }
                case 4: {
                    fl$a0.d.setVisibility(8);
                    fl$a0.c.setText("已下载");
                    return view0;
                }
                case 6: {
                    break;
                }
                case -1: 
                case 101: 
                case 102: 
                case 103: {
                    fl$a0.d.setVisibility(8);
                    fl$a0.c.setText("下载失败");
                    return view0;
                }
                default: {
                    return view0;
                }
            }
            fl$a0.d.setVisibility(0);
            fl$a0.c.setVisibility(8);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        return view0;
    }
}

