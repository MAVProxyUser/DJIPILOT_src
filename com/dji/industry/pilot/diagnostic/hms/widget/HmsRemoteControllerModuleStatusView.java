package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.RCMappingStyle;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.view.SingleChoiceDialog.OnDialogButtonClickListener;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;

public class HmsRemoteControllerModuleStatusView extends AbstractHmsModuleStatusView implements OnDialogButtonClickListener {
    private int deX;
    RemoteControllerRepository dfI;
    private boolean dfJ;
    private int dfK;
    private final String[] dfL;
    private final String[] dfM;

    public HmsRemoteControllerModuleStatusView(Context context0) {
    }

    public HmsRemoteControllerModuleStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public HmsRemoteControllerModuleStatusView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllllllllllllll(Integer integer0) throws Exception {
        this.deX = (int)integer0;
        this.alW();
    }

    private void Illlllllllllllllllll(Integer integer0) throws Exception {
    }

    private ObservableSource Kkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private ObservableSource Kkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private ObservableSource Kkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) throws Exception {
    }

    private void al(Object object0) throws Exception {
        if((this.dfJ) && ((object0 instanceof Integer))) {
            this.dfK = (int)(((Integer)object0));
        }
        else if((object0 instanceof RCMappingStyle)) {
            this.dfK = ((RCMappingStyle)object0).value();
        }
        this.alW();
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected Observable alS() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alT() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alU() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alV() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void alW() {
        super.alW();
        if(this.deR != null) {
            if((this.isConnected()) && this.deX >= 0) {
                ((TextView)this.deR).setText(this.getResources().getString(0x7F110120, new Object[]{((int)this.deX)}));  // string:battery_percent "%d%%"
                ((TextView)this.deR).setVisibility(0);
            }
            else {
                ((TextView)this.deR).setVisibility(4);
            }
        }
        if(this.deT != null) {
            if(this.isConnected()) {
                String s = this.getRcStickModeNameResource();
                ((TextView)this.deT).setText(s);
                ((TextView)this.deT).setVisibility(0);
                return;
            }
            ((TextView)this.deT).setVisibility(4);
        }
    }

    protected TextView amf() {
        this.mLeftTopViewStub.setLayoutResource(0x7F0D0344);  // layout:view_hms_common_textview
        TextView textView0 = (TextView)this.mLeftTopViewStub.inflate();
        textView0.setTextSize(0, ((float)this.getContext().getResources().getDimensionPixelSize(0x7F0703A1)));  // dimen:dic_text_size_18sp
        textView0.setVisibility(8);
        return textView0;
    }

    protected TextView ami() {
    }

    @Override  // com.dji.industry.pilot.view.SingleChoiceDialog$OnDialogButtonClickListener
    public void amk() {
    }

    private String getRcStickModeNameResource() {
    }

    @Override  // com.dji.industry.pilot.view.SingleChoiceDialog$OnDialogButtonClickListener
    public void lF(int v) {
        if(v < 0) {
            return;
        }
        if(this.dfJ) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dfI.Kk(Integer.valueOf(v + 1)).observeOn(AndroidSchedulers.eiu()).flatMap(new -..Lambda.HmsRemoteControllerModuleStatusView.Ti5xv3flZZWzCcvdljQhWebOp6I(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HmsRemoteControllerModuleStatusView.fCPV8F4sFHTpFURC_USfWi0w3ns(this)));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dfI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle.find(v + 1)).observeOn(AndroidSchedulers.eiu()).flatMap(new -..Lambda.HmsRemoteControllerModuleStatusView.3wu5uncy4lbA7pfD7z3nfu95LAI(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.HmsRemoteControllerModuleStatusView.yLCqZ_6T1gAhb2vSp1ow1VEYnjQ(this)));
    }

    public static Boolean lambda$31qsp6AO5Qm12hwp-VfR9QpGcn8(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, RemoteControllerMode remoteControllerMode0) {
        return hmsRemoteControllerModuleStatusView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerMode0);
    }

    public static ObservableSource lambda$3wu5uncy4lbA7pfD7z3nfu95LAI(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, Boolean boolean0) {
        return hmsRemoteControllerModuleStatusView0.Kkkkkkkkkkkkkk(boolean0);
    }

    public static void lambda$9Ym4oU4TYNS5s1HesL8r0xgy0fw(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, Integer integer0) {
    }

    public static ObservableSource lambda$Ti5xv3flZZWzCcvdljQhWebOp6I(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, Boolean boolean0) {
    }

    public static void lambda$ZF2QKPbPvOBxf4U0e6VZM5EmfTs(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, Object object0) {
    }

    public static void lambda$fCPV8F4sFHTpFURC_USfWi0w3ns(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, Integer integer0) {
    }

    public static void lambda$yLCqZ_6T1gAhb2vSp1ow1VEYnjQ(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0, RCMappingStyle rCMappingStyle0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onConnected() {
    }
}

