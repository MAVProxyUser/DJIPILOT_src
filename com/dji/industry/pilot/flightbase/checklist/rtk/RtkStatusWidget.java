package com.dji.industry.pilot.flightbase.checklist.rtk;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.common.flightcontroller.rtk.NetworkServiceChannelState;
import dji.common.flightcontroller.rtk.NetworkServiceState.Callback;
import dji.common.flightcontroller.rtk.NetworkServiceState;
import dji.common.flightcontroller.rtk.RTKConnectionStateWithBaseStationReferenceSource;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.product.Model;
import dji.common.remotecontroller.MultiDeviceAggregationState;
import dji.common.remotecontroller.MultiDeviceState;
import dji.internal.rtk.RTKConnectType;
import dji.keysdk.DJIKey;

public class RtkStatusWidget extends BaseCheckListItemLayout implements KeyView, Callback {
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey dwc;
    private DJIKey dwd;
    private DJIKey dwe;
    private DJIKey dwf;
    private DJIKey dwg;
    private DJIKey dwh;
    private DJIKey dwi;
    private ReferenceStationSource dwj;
    private NetworkServiceChannelState dwk;
    private boolean dwl;
    private boolean dwm;
    private boolean dwn;
    private boolean dwo;
    private boolean dwp;

    public RtkStatusWidget(Context context0) {
    }

    public RtkStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.init();
    }

    private void asH() {
    }

    private void asU() {
    }

    private void asV() {
    }

    private void asW() {
        if(this.drg.getValue(this.dwf) != ReferenceStationSource.BASE_STATION) {
            return;
        }
        Model model0 = (Model)this.drg.getValue(this.duy);
        boolean z = true;
        if(model0 == Model.MATRICE_210_RTK_V2) {
            if(this.drg.getValue(this.dwd) == RTKConnectType.None) {
                z = false;
            }
            this.dwl = z;
            return;
        }
        if(model0 == Model.MATRICE_300_RTK) {
            if(((RTKConnectionStateWithBaseStationReferenceSource)this.drg.getValue(this.dwg)) != RTKConnectionStateWithBaseStationReferenceSource.CONNECTED) {
                z = false;
            }
            this.dwl = z;
            return;
        }
        if(model0 == Model.PHANTOM_4_RTK) {
            MultiDeviceAggregationState multiDeviceAggregationState0 = (MultiDeviceAggregationState)this.drg.getValue(this.dwe);
            if(multiDeviceAggregationState0 != null) {
                if(multiDeviceAggregationState0.getRtkBaseStationState() != MultiDeviceState.CONNECTED) {
                    z = false;
                }
                this.dwl = z;
            }
        }
    }

    private boolean asX() {
    }

    private void asY() {
    }

    private void init() {
    }

    public static void lambda$KTUq9rZhuH8hHTXh67qKjuXcSOg(RtkStatusWidget rtkStatusWidget0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    @Override  // dji.common.flightcontroller.rtk.NetworkServiceState$Callback
    public void onNetworkServiceStateUpdate(NetworkServiceState networkServiceState0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dwc)) {
            this.dwm = ((Boolean)object0).booleanValue();
            this.asU();
            return;
        }
        if(!dJIKey0.equals(this.dwd) && !dJIKey0.equals(this.dwe) && !dJIKey0.equals(this.dwg)) {
            if(dJIKey0.equals(this.dwf)) {
                this.dwj = (ReferenceStationSource)object0;
                this.asV();
                this.asU();
                return;
            }
            if((dJIKey0.equals(this.dwh)) || (dJIKey0.equals(this.dwi))) {
                this.asV();
                return;
            }
        }
        else {
            this.asW();
            this.asU();
        }
    }

    class com.dji.industry.pilot.flightbase.checklist.rtk.RtkStatusWidget.1 {
        static final int[] cSb;

        static {
        }
    }

}

