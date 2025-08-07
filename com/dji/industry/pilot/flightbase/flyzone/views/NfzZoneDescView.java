package com.dji.industry.pilot.flightbase.flyzone.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;

public class NfzZoneDescView extends FrameLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NfzZoneViewType extends Enum {
        public static final enum NfzZoneViewType AUTH_ZONE;
        public static final enum NfzZoneViewType CONE_ZONE;
        public static final enum NfzZoneViewType LIMIT_HEIGHT_ZONE;
        public static final enum NfzZoneViewType LIMIT_ZONE;
        public static final enum NfzZoneViewType NONE;
        private static final NfzZoneViewType[] dBe;

        static {
        }

        private NfzZoneViewType(String s, int v) {
            super(s, v);
        }

        public static NfzZoneViewType valueOf(String s) {
        }

        public static NfzZoneViewType[] values() {
        }
    }

    private NfzZoneViewType dBd;
    private Unbinder mUnbinder;
    TextView mZoneDesc;
    ImageView mZoneIco;
    TextView mZoneTitle;

    public NfzZoneDescView(Context context0) {
    }

    public NfzZoneDescView(Context context0, AttributeSet attributeSet0) {
    }

    public NfzZoneDescView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dBd = NfzZoneViewType.AUTH_ZONE;
        this.init(context0);
    }

    public NfzZoneDescView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public NfzZoneViewType getNfzZoneViewType() {
    }

    public void goBack() {
    }

    private void init(Context context0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setNfzZoneViewType(NfzZoneViewType nfzZoneDescView$NfzZoneViewType0) {
        this.dBd = nfzZoneDescView$NfzZoneViewType0;
        if(this.dBd == NfzZoneViewType.AUTH_ZONE) {
            this.mZoneIco.setImageDrawable(this.getResources().getDrawable(0x7F080ABC));  // drawable:yellow_zone_img
            this.mZoneDesc.setText(0x7F1106F4);  // string:flight_forbid_yellow_zone_desc_txt "Authorization Zones appear blue in the 
                                                 // DJI Pilot map. Users will be prompted with a warning  and flight here is limited 
                                                 // by default.  Authorization Zones may be unlocked by authorized users using a DJI 
                                                 // verified account."
            this.mZoneTitle.setText(0x7F1106F6);  // string:flight_forbid_yellow_zone_title "Authorization Zone"
            return;
        }
        if(this.dBd == NfzZoneViewType.LIMIT_ZONE) {
            this.mZoneIco.setImageDrawable(this.getResources().getDrawable(0x7F0802E0));  // drawable:geo_red_zone_img
            this.mZoneDesc.setText(0x7F1106E3);  // string:flight_forbid_geo_red_zone_desc_txt "Restricted Zone. In these Zones, which 
                                                 // appear red the DJI Pilot App, users will be prompted with a warning and flight is 
                                                 // prevented. If you believe you have authorization to operate in a Restricted Zone, 
                                                 // please contact flysafe@dji.com.\n Restricted Zone Example: Washington D.C."
            this.mZoneTitle.setText(0x7F110C04);  // string:geo_red_zone_title "Restricted Zone"
            return;
        }
        if(this.dBd == NfzZoneViewType.LIMIT_HEIGHT_ZONE) {
            this.mZoneIco.setImageDrawable(this.getResources().getDrawable(0x7F0802DF));  // drawable:geo_gray_zone_img
            this.mZoneDesc.setText(0x7F110345);  // string:desc_limit_height_content "You can take off here, but height will be limited 
                                                 // to 393 ft (120 m)."
            this.mZoneTitle.setText(0x7F110346);  // string:desc_limit_height_title "Altitude Zone Introduction"
        }
    }
}

