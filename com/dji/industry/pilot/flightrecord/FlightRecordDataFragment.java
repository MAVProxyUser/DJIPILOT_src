package com.dji.industry.pilot.flightrecord;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pandora.uikit.widget.MarqueeTextView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.data.model.AircraftRecord;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager.PrivacyRequestType;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.gdpr.PrivacyDataEvent;
import com.dji.industry.pilot.gdpr.PrivacyDataType;
import com.hwangjr.rxbus.RxBus;
import dji.fr.parse.logic.FlightRecordInfoModel;
import java.util.ArrayList;
import java.util.List;

public class FlightRecordDataFragment extends AppFragment {
    interface OnAircraftRecordChangedListener {
        void onChanged();

        void pJ(int arg1);
    }

    private List ezA;
    private View ezB;
    private boolean ezC;
    private Presenter ezc;
    private int ezt;
    private boolean ezu;
    private List ezv;
    private FlightRecordDataAdapter ezw;
    private DJIPhotoLookDialog ezx;
    private ListPopupWindow ezy;
    private OnAircraftRecordChangedListener ezz;
    MarqueeTextView mDroneTypeTv;
    LinearLayout mHeaderView;
    RecyclerView mRecordsRecycler;
    ImageView mSortFavoImg;
    TextView mTabDataTv;
    TextView mTabDistanceTv;
    TextView mTabMaxAltTv;
    TextView mTabTimeTv;

    void Cccc(List list0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        if(PrivacyAuthManager.getInstance().axQ()) {
            this.pK(v);
            return;
        }
        FragmentActivity fragmentActivity0 = this.getActivity();
        -..Lambda.FlightRecordDataFragment.WPFRpXSSqoV6p7HToTsRHXWiyjc -$$Lambda$FlightRecordDataFragment$WPFRpXSSqoV6p7HToTsRHXWiyjc0 = new -..Lambda.FlightRecordDataFragment.WPFRpXSSqoV6p7HToTsRHXWiyjc(this, v);
        PrivacyAuthManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragmentActivity0, PrivacyRequestType.ViewFlyRecord, -$$Lambda$FlightRecordDataFragment$WPFRpXSSqoV6p7HToTsRHXWiyjc0);
    }

    static DJIPhotoLookDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    static OnAircraftRecordChangedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, boolean z1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdapterView adapterView0, View view0, int v, long v1) {
    }

    static DJIPhotoLookDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0, DJIPhotoLookDialog dJIPhotoLookDialog0) {
    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataFragment flightRecordDataFragment0, FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PrivacyDataType privacyDataType0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter flightRecordContract$Presenter0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAircraftRecordChangedListener flightRecordDataFragment$OnAircraftRecordChangedListener0) {
    }

    private void aPK() {

        class com.dji.industry.pilot.flightrecord.FlightRecordDataFragment.1 implements OnItemActionClickListener {
            final FlightRecordDataFragment ezD;

            com.dji.industry.pilot.flightrecord.FlightRecordDataFragment.1() {
                FlightRecordDataFragment.this = flightRecordDataFragment0;
                super();
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordDataAdapter$OnItemActionClickListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, int v) {
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordDataAdapter$OnItemActionClickListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, int v) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, DialogInterface dialogInterface0) {
            }

            @Override  // com.dji.industry.pilot.flightrecord.FlightRecordDataAdapter$OnItemActionClickListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, int v) {
            }

            public static void lambda$QJxnU6gCTtGKVYN1AEuAhEZVbb0(com.dji.industry.pilot.flightrecord.FlightRecordDataFragment.1 flightRecordDataFragment$10, FlightRecordInfoModel flightRecordInfoModel0, DialogInterface dialogInterface0) {
                flightRecordDataFragment$10.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0, dialogInterface0);
            }
        }

    }

    private View aPL() {
        View view0 = LayoutInflater.from(this.getContext()).inflate(0x7F0D0104, ((ViewGroup)this.mRecordsRecycler.getParent()), false);  // layout:flight_record_empty_layout
        view0.setOnClickListener(new View.OnClickListener() {
            final FlightRecordDataFragment ezD;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        });
        return view0;
    }

    private void aPM() {
    }

    private void aPN() {
    }

    public void gc(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$00E88DZid9UF48M3kdX3X-GoZQM(FlightRecordDataFragment flightRecordDataFragment0, AdapterView adapterView0, View view0, int v, long v1) {
    }

    public static void lambda$2dVlhYx9WGhLhbx8yDHhvNUETBw(FlightRecordDataFragment flightRecordDataFragment0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public static void lambda$WPFRpXSSqoV6p7HToTsRHXWiyjc(FlightRecordDataFragment flightRecordDataFragment0, int v, PrivacyDataType privacyDataType0) {
    }

    public static void lambda$ddqHiy_9Kq9sYxdSyzialK0UVKg(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    public static void lambda$g7qaRWj2z3FrAKivGwZ4Xif2HX0(FlightRecordDataFragment flightRecordDataFragment0) {
    }

    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.aPK();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(((int)(((float)AndUtil.OO00000(this.getContext())) * 7.0f / 11.0f)), this.mHeaderView);
        RxBus.aWN().register(this);
        return view0;
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    public void onFlightInfoLocationUpdate(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    public void onHeaderTabClick(View view0) {
    }

    public void onPermissionChange(PrivacyDataEvent privacyDataEvent0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    private void pK(int v) {
        if(this.ezu) {
            return;
        }
        int v1 = v - this.ezw.getHeaderLayoutCount();
        this.ezu = true;
        ArrayList arrayList0 = ((AircraftRecord)this.ezv.get(this.ezt)).cLw;
        if(arrayList0 != null && v1 < arrayList0.size()) {
            if(((FlightRecordInfoModel)arrayList0.get(v1)) == null) {
                return;
            }
            Intent intent0 = FlightRecordPlayerActivity.QQOOOO(this.getContext());
            intent0.putExtra("AircraftPosition", this.ezt);
            intent0.putExtra("FlightInfoIndex", v1);
            this.startActivity(intent0);
        }
    }

    private void pL(int v) {
    }

    private String pM(int v) {
    }

    class com.dji.industry.pilot.flightrecord.FlightRecordDataFragment.3 {
        static final int[] ezE;

        static {
        }
    }

}

