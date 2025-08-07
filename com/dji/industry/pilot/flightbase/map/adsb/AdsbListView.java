package com.dji.industry.pilot.flightbase.map.adsb;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.utils.UnitUtils;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class AdsbListView extends FrameLayout {
    class AdsbItemAdapter extends Adapter {
        final AdsbListView dHr;

        AdsbItemAdapter(AdsbListView adsbListView0) {
        }

        public AdsbItemViewHolder Wwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdsbItemViewHolder adsbListView$AdsbItemViewHolder0, int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public int getItemCount() {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public void onBindViewHolder(ViewHolder recyclerView$ViewHolder0, int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        }
    }

    class AdsbItemViewHolder extends ViewHolder {
        TextView caoView;
        final AdsbListView dHr;
        private String dHs;
        TextView disView;
        TextView heightView;

        public AdsbItemViewHolder(AdsbListView adsbListView0, View view0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState airSenseAirplaneState0) {
            switch(com.dji.industry.pilot.flightbase.map.adsb.AdsbListView.2.dGu[airSenseAirplaneState0.getWarningLevel().ordinal()]) {
                case 1: 
                case 2: {
                    this.caoView.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.dHr.getContext(), 0x7F060036));  // color:adsb_item_red
                    this.disView.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.dHr.getContext(), 0x7F060036));  // color:adsb_item_red
                    this.heightView.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.dHr.getContext(), 0x7F060036));  // color:adsb_item_red
                label_8:
                    this.caoView.setText(this.gW(airSenseAirplaneState0.getCode()));
                    Object[] arr_object = new Object[1];
                    float f = (float)airSenseAirplaneState0.getDistance();
                    arr_object[0] = (float)(AdsbListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dHr) ? ((float)Math.round(f * 3.2808f)) : f / 1000.0f);
                    this.disView.setText(String.format(Locale.US, this.dHs, arr_object));
                    return;
                }
                default: {
                    this.caoView.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.dHr.getContext(), 0x7F060389));  // color:white
                    this.disView.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.dHr.getContext(), 0x7F060389));  // color:white
                    this.heightView.setTextColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.dHr.getContext(), 0x7F060389));  // color:white
                    goto label_8;
                }
            }
        }

        private String gW(String s) {
        }
    }

    public interface OnHideListener {
        void onHide();
    }

    private PopupWindow cns;
    private List dHn;
    private AdsbItemAdapter dHo;
    private String dHp;
    private OnHideListener dHq;
    private boolean dtA;
    TextView mDistanceTitle;
    RecyclerView mListRv;

    public AdsbListView(Context context0) {
    }

    public AdsbListView(Context context0, AttributeSet attributeSet0) {
    }

    public AdsbListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AdsbListView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdsbListView adsbListView0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdsbListView adsbListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdsbListView adsbListView0) {
    }

    private void ayk() {
        Collections.sort(this.dHn, new Comparator() {
            final AdsbListView dHr;

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState airSenseAirplaneState0, AirSenseAirplaneState airSenseAirplaneState1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AirSenseAirplaneState)object0), ((AirSenseAirplaneState)object1));
            }
        });
    }

    private void ayl() {
    }

    public void aym() {
    }

    private void ayn() {
        OnHideListener adsbListView$OnHideListener0 = this.dHq;
        if(adsbListView$OnHideListener0 != null) {
            adsbListView$OnHideListener0.onHide();
        }
    }

    public OnHideListener getOnHideListener() {
    }

    public PopupWindow getPopupWindow() {
    }

    protected void init(Context context0) {
        int v;
        Resources resources0;
        AdsbListView.inflate(context0, 0x7F0D007B, this);  // layout:adsb_listview
        ButterKnife.bind(this);
        this.dtA = UnitUtils.bOR() == 0;
        TextView textView0 = this.mDistanceTitle;
        if(this.dtA) {
            resources0 = this.getResources();
            v = 0x7F11009E;  // string:adsb_list_distance_imperial "Distance (ft)"
        }
        else {
            resources0 = this.getResources();
            v = 0x7F11009D;  // string:adsb_list_distance "Distance (km)"
        }
        textView0.setText(resources0.getString(v));
        this.dHo = new AdsbItemAdapter(this);
        this.mListRv.setAdapter(this.dHo);
        this.mListRv.setLayoutManager(new LinearLayoutManager(context0));
        this.mListRv.setItemAnimator(new DefaultItemAnimator());
    }

    public static void lambda$I2fDK0scxBFv4lFYQhl0f9C8n6I(AdsbListView adsbListView0) {
        adsbListView0.ayn();
    }

    public void onHideClick() {
    }

    public void setData(AirSenseAirplaneState[] arr_airSenseAirplaneState) {
    }

    public void setOnHideListener(OnHideListener adsbListView$OnHideListener0) {
    }

    public void setTopCode(String s) {
    }

    class com.dji.industry.pilot.flightbase.map.adsb.AdsbListView.2 {
        static final int[] dGu;

        static {
        }
    }

}

