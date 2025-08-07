package com.dji.industry.pilot.flightrecord;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.DateUtil;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.industry.pilot.utils.UnitUtils;
import dji.fr.parse.logic.FlightRecordInfoModel;
import java.util.List;
import java.util.Locale;

public class FlightRecordDataAdapter extends BaseQuickAdapter {
    interface OnItemActionClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1, int arg2);
    }

    private Presenter ezc;
    private int ezo;
    private int ezp;
    private final int[] ezq;
    private OnItemActionClickListener ezr;
    private boolean ezs;

    FlightRecordDataAdapter(int v, List list0) {
    }

    private ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, BaseViewHolder baseViewHolder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, int v, BaseViewHolder baseViewHolder0, View view0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, FlightRecordInfoModel flightRecordInfoModel0) {
        String s2;
        String s1;
        String s;
        int v = baseViewHolder0.getAdapterPosition();
        baseViewHolder0.getView(0x7F0A0420).setVisibility(this.ezp);  // id:flight_record_item_video_ly
        baseViewHolder0.getView(0x7F0A0412).setVisibility(this.ezo);  // id:flight_record_item_capture_ly
        int v1 = 0;
        baseViewHolder0.getView(0x7F0A041A).setVisibility(this.ezq[0]);  // id:flight_record_item_moment_img1
        baseViewHolder0.getView(0x7F0A041B).setVisibility(this.ezq[1]);  // id:flight_record_item_moment_img2
        baseViewHolder0.getView(0x7F0A041C).setVisibility(this.ezq[2]);  // id:flight_record_item_moment_img3
        if(flightRecordInfoModel0 == null) {
            return;
        }
        -..Lambda.FlightRecordDataAdapter.CdaDA0zSMwhdNtrUZdtPCUxOvNc -$$Lambda$FlightRecordDataAdapter$CdaDA0zSMwhdNtrUZdtPCUxOvNc0 = new -..Lambda.FlightRecordDataAdapter.CdaDA0zSMwhdNtrUZdtPCUxOvNc(this, flightRecordInfoModel0, v, baseViewHolder0);
        baseViewHolder0.getView(0x7F0A0417).setOnClickListener(-$$Lambda$FlightRecordDataAdapter$CdaDA0zSMwhdNtrUZdtPCUxOvNc0);  // id:flight_record_item_favorite_img
        baseViewHolder0.getView(0x7F0A0415).setOnClickListener(-$$Lambda$FlightRecordDataAdapter$CdaDA0zSMwhdNtrUZdtPCUxOvNc0);  // id:flight_record_item_del_img
        baseViewHolder0.getView(0x7F0A041D).setOnClickListener(-$$Lambda$FlightRecordDataAdapter$CdaDA0zSMwhdNtrUZdtPCUxOvNc0);  // id:flight_record_item_moment_ly
        baseViewHolder0.getView(0x7F0A02D3).setOnClickListener(-$$Lambda$FlightRecordDataAdapter$CdaDA0zSMwhdNtrUZdtPCUxOvNc0);  // id:content
        ((TextView)baseViewHolder0.getView(0x7F0A0413)).setText(DateUtil.Illlllllllllllllll(flightRecordInfoModel0.jfb));  // id:flight_record_item_data_date_tv
        if(this.ezs) {
            s = flightRecordInfoModel0.city;
            if(!GpsUtils.checkLatitude(flightRecordInfoModel0.latitude) || !GpsUtils.checkLongitude(flightRecordInfoModel0.longitude)) {
                s = "";
            }
            else if("Map Loading".equals(flightRecordInfoModel0.city)) {
                s = "";
            }
        }
        else {
            s = "";
        }
        ((TextView)baseViewHolder0.getView(0x7F0A0414)).setText(s);  // id:flight_record_item_data_location_tv
        int[] arr_v = DateUtil.jk(flightRecordInfoModel0.jfd / 1000);
        if(arr_v[0] > 0) {
            ++arr_v[1];
        }
        ((TextView)baseViewHolder0.getView(0x7F0A041F)).setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F110728, new Object[]{((int)arr_v[1])}));  // id:flight_record_item_time_tv
        switch(UnitUtils.bOR()) {
            case 1: 
            case 2: {
                s1 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F110716, new Object[]{UnitUtils.gFi.format(((double)(((float)Math.ceil(flightRecordInfoModel0.maxHeight)))))});  // string:flight_record_distance_m_format "%sm"
                s2 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F110716, new Object[]{UnitUtils.gFi.format(((double)(((float)Math.ceil(flightRecordInfoModel0.eAG)))))});  // string:flight_record_distance_m_format "%sm"
                break;
            }
            default: {
                s1 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F110715, new Object[]{UnitUtils.ai(((float)Math.ceil(flightRecordInfoModel0.maxHeight)))});  // string:flight_record_distance_ft_format "%sft"
                s2 = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F110715, new Object[]{UnitUtils.ai(((float)Math.ceil(flightRecordInfoModel0.eAG)))});  // string:flight_record_distance_ft_format "%sft"
            }
        }
        ((TextView)baseViewHolder0.getView(0x7F0A0419)).setText(s1);  // id:flight_record_item_max_alt_tv
        ((TextView)baseViewHolder0.getView(0x7F0A0416)).setText(s2);  // id:flight_record_item_distance_tv
        ((TextView)baseViewHolder0.getView(0x7F0A0689)).setText(String.valueOf(flightRecordInfoModel0.fDD));  // id:light_record_item_capture_tv
        if(flightRecordInfoModel0.jff > 0L) {
            int[] arr_v1 = DateUtil.jk(((int)flightRecordInfoModel0.jff));
            Locale locale0 = Locale.US;
            Object[] arr_object = {((int)arr_v1[1]), ((int)arr_v1[0])};
            baseViewHolder0.getView(0x7F0A068A).setVisibility(0);  // id:light_record_item_video_tv
            ((TextView)baseViewHolder0.getView(0x7F0A068A)).setText(String.format(locale0, "%1$02d:%2$02d", arr_object));  // id:light_record_item_video_tv
        }
        else {
            baseViewHolder0.getView(0x7F0A068A).setVisibility(8);  // id:light_record_item_video_tv
        }
        List list0 = flightRecordInfoModel0.cTI();
        ImageView imageView0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, baseViewHolder0);
        if(list0 != null && !list0.isEmpty()) {
            imageView0.setImageBitmap(((Bitmap)list0.get(0)));
        }
        else {
            imageView0.setImageResource(0x7F080667);  // drawable:my_flight_nullmoment
        }
        if(flightRecordInfoModel0.jeV == 1) {
            baseViewHolder0.getView(0x7F0A0418).setVisibility(0);  // id:flight_record_item_favour_img
            baseViewHolder0.getView(0x7F0A041E).setVisibility(8);  // id:flight_record_item_new_img
        }
        else if(flightRecordInfoModel0.jeY == 1) {
            baseViewHolder0.getView(0x7F0A0418).setVisibility(8);  // id:flight_record_item_favour_img
            baseViewHolder0.getView(0x7F0A041E).setVisibility(0);  // id:flight_record_item_new_img
        }
        else {
            baseViewHolder0.getView(0x7F0A0418).setVisibility(8);  // id:flight_record_item_favour_img
            baseViewHolder0.getView(0x7F0A041E).setVisibility(8);  // id:flight_record_item_new_img
        }
        baseViewHolder0.getView(0x7F0A0417).setSelected(flightRecordInfoModel0.jeV == 1);  // id:flight_record_item_favorite_img
        View view0 = baseViewHolder0.getView(0x7F0A1085);  // id:usercenter_flightrecord_item_cloud_img
        if(flightRecordInfoModel0.cTE() == 1) {
            v1 = 8;
        }
        view0.setVisibility(v1);
        if(this.ezc != null && (FlightRecordInfoModel.vh(flightRecordInfoModel0.city))) {
            this.ezc.Wwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter flightRecordContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnItemActionClickListener flightRecordDataAdapter$OnItemActionClickListener0) {
        this.ezr = flightRecordDataAdapter$OnItemActionClickListener0;
    }

    public int[] aPI() {
    }

    public boolean aPJ() {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }

    public void gb(boolean z) {
    }

    public void l(int v, int v1) {
        this.ezp = v;
        this.ezo = v1;
    }

    public static void lambda$CdaDA0zSMwhdNtrUZdtPCUxOvNc(FlightRecordDataAdapter flightRecordDataAdapter0, FlightRecordInfoModel flightRecordInfoModel0, int v, BaseViewHolder baseViewHolder0, View view0) {
        flightRecordDataAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0, v, baseViewHolder0, view0);
    }
}

