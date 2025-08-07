package com.dji.industry.pilot.flightbase.setting.rtk.connection;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.flightcontroller.rtk.RTKBaseStationInformation;
import dji.common.flightcontroller.rtk.RTKConnectionStateWithBaseStationReferenceSource;
import dji.keysdk.DJIKey;
import dji.ui.internal.RecyclerListView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RtkConnectStatusFragment extends MenuFragment implements KeyView, OnItemClickListener {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dwg;
    private static final int eth;
    private int eti;
    private final int etj;
    private final int etk;
    private final int etl;
    private RTKConnectionStateWithBaseStationReferenceSource etm;
    private ArrayList etn;
    private List eto;
    private RtkScanAdapter etp;
    private boolean etq;
    private Disposable etr;
    private DJIKey ets;
    private DJIKey ett;
    private DJIKey etu;
    private DJIKey etv;
    private DJIKey etw;
    private DJIKey etx;
    TextView mCheckReasonTv;
    TextView mCheckTv;
    ImageView mConnectStatusIv;
    Button mReSearchBt;
    ImageView mSearchingIv;
    RecyclerListView mSearchingLv;
    TextView mSearchingTv;
    TextView mSelectedTv;
    ConstraintLayout mSignalSelectedLayout;
    TextView mStationNameTv;
    ImageView mStationSignalIv;

    static {
    }

    private void Illllllllllllllllllllllllllll(Long long0) throws Exception {
    }

    private void Mmmmmmmmm(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.eti = 0;
            return;
        }
        int v = this.eti;
        if(v < 3) {
            this.eti = v + 1;
            this.aMH();
            return;
        }
        this.eti = 0;
    }

    private static void Mmmmmmmmmm(Boolean boolean0) throws Exception {
    }

    private void OO000000(Throwable throwable0) throws Exception {
    }

    private void OO0000000(Throwable throwable0) throws Exception {
    }

    private void OO00000000(Throwable throwable0) throws Exception {
    }

    private void Ssssssss(long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKBaseStationInformation rTKBaseStationInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKConnectionStateWithBaseStationReferenceSource rTKConnectionStateWithBaseStationReferenceSource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKBaseStationInformation rTKBaseStationInformation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKConnectionStateWithBaseStationReferenceSource rTKConnectionStateWithBaseStationReferenceSource0) {
    }

    private void Xxxxxxx(Boolean boolean0) throws Exception {
        this.aMC();
    }

    private void aMA() {
    }

    private void aMB() {
    }

    private void aMC() {
    }

    private void aMD() {
    }

    private void aME() {
        String s = AndUtil.iY(0x7F1117DD);  // string:rtk_base_station_not_found_reason "1. Check whether the D-RTK 2 Mobile Station 
                                            // is powered on\n2. Ensure the D-RTK 2 Mobile Station is placed in an open area free 
                                            // of obstructions\n3. Check whether the D-RTK 2 Mobile Station is set in Broadcast 
                                            // mode"
        String s1 = AndUtil.iY(0x7F1117E1);  // string:rtk_connect_description "View D-RTK 2 connection guide"
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        spannableStringBuilder0.append(s).append(" ").append(s1);
        spannableStringBuilder0.setSpan(new ClickableSpan() {
            final RtkConnectStatusFragment ety;

            @Override  // android.text.style.ClickableSpan
            public void onClick(View view0) {
            }

            @Override  // android.text.style.ClickableSpan
            public void updateDrawState(TextPaint textPaint0) {
            }
        }, s.length(), spannableStringBuilder0.length(), 33);
        spannableStringBuilder0.setSpan(new ForegroundColorSpan(AndUtil.jb(0x7F06007D)), s.length() + 1, spannableStringBuilder0.length(), 33);  // color:colorAccent
        this.mCheckReasonTv.setMovementMethod(LinkMovementMethod.getInstance());
        this.mCheckReasonTv.setText(spannableStringBuilder0);
    }

    private void aMF() {
    }

    private void aMG() {
    }

    private void aMH() {
    }

    private void aMI() {
    }

    private void aMJ() {
    }

    private void aMK() {
    }

    private void aML() {
    }

    private void aMM() {
        if(this.mSearchingIv.getVisibility() == 0 && this.mSearchingIv.getDrawable() != AndUtil.jc(0x7F0804D2)) {  // drawable:ic_refresh
            this.mSearchingIv.setClickable(true);
            this.mSearchingIv.setImageResource(0x7F0804D2);  // drawable:ic_refresh
        }
    }

    private void aMy() {
    }

    private void aMz() {
        this.mSelectedTv.setVisibility(8);
        this.mSignalSelectedLayout.setVisibility(8);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void fP(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initParams() {
    }

    public static void lambda$-wrMbCVccTxeEp6UnBqPjcNba6M(RtkConnectStatusFragment rtkConnectStatusFragment0, Boolean boolean0) {
        rtkConnectStatusFragment0.Xxxxxxx(boolean0);
    }

    public static void lambda$EV2hCIWwYtmU4puslU7-cWcl1OQ(RtkConnectStatusFragment rtkConnectStatusFragment0, Boolean boolean0) {
    }

    public static void lambda$Ma-hqqoykt7Zm0W8XSU97i7HIxY(RtkConnectStatusFragment rtkConnectStatusFragment0, Throwable throwable0) {
    }

    public static void lambda$WZSoBdlOm-6YKJtAitSNn4z0VFk(Boolean boolean0) {
    }

    public static void lambda$Zo8HqvEBjf-I-xuZ-C2tjCftY2o(RtkConnectStatusFragment rtkConnectStatusFragment0, Long long0) {
    }

    public static void lambda$qH6AMvE6nl2i1296UmryWp34kBM(RtkConnectStatusFragment rtkConnectStatusFragment0, Throwable throwable0) {
        rtkConnectStatusFragment0.OO000000(throwable0);
    }

    public static void lambda$qq5_lHrWSR6scR6C1WbfCV3dj-o(RtkConnectStatusFragment rtkConnectStatusFragment0, Throwable throwable0) {
    }

    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.connection.RtkScanAdapter$OnItemClickListener
    public void onItemClick(View view0, int v) {
        this.aMJ();
        this.aMM();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKConnectionStateWithBaseStationReferenceSource.CONNECTING);
        RTKBaseStationInformation rTKBaseStationInformation0 = (RTKBaseStationInformation)this.etn.get(v);
        long v1 = rTKBaseStationInformation0.getBaseStationID();
        this.etn.clear();
        this.etn.addAll(this.eto);
        Iterator iterator0 = this.etn.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(v1 != ((RTKBaseStationInformation)object0).getBaseStationID()) {
                continue;
            }
            iterator0.remove();
            break;
        }
        this.etp.notifyDataSetChanged();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKBaseStationInformation0);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

