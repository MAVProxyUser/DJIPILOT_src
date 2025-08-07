package dji.ui.panel;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.internal.logics.BatteryLogic.BatteryEvent;
import dji.internal.logics.CompassLogic.CompassEvent;
import dji.internal.logics.ESCLogic.ESCEvent;
import dji.internal.logics.FPVTipLogic.FPVTipEvent;
import dji.internal.logics.GimbalLogic.GimbalEvent;
import dji.internal.logics.IMULogic.IMUEvent;
import dji.internal.logics.Message;
import dji.internal.logics.RadioChannelQualityLogic.RadioChannelQualityEvent;
import dji.internal.logics.VisionLogic.VisionEvent;
import dji.keysdk.BatteryKey;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.RemoteControllerKey;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.R.drawable;
import dji.ui.R.string;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.Events.PreFlightCheckListControlEvent;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.ListItem;
import dji.ui.utils.ViewUtils;
import java.util.concurrent.atomic.AtomicBoolean;

public class PreFlightCheckListPanel extends ListViewWidget {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ExcludeItem extends Enum {
        public static final enum ExcludeItem mRA;
        public static final enum ExcludeItem mRB;
        public static final enum ExcludeItem mRC;
        public static final enum ExcludeItem mRD;
        public static final enum ExcludeItem mRE;
        public static final enum ExcludeItem mRF;
        public static final enum ExcludeItem mRG;
        public static final enum ExcludeItem mRH;
        public static final enum ExcludeItem mRI;
        public static final enum ExcludeItem mRJ;
        public static final enum ExcludeItem mRK;
        private static final ExcludeItem[] mRL;
        public static final enum ExcludeItem mRx;
        public static final enum ExcludeItem mRy;
        public static final enum ExcludeItem mRz;
        private final int value;

        static {
        }

        private ExcludeItem(String s, int v, int v1) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ExcludeItem preFlightCheckListPanel$ExcludeItem0) {
        }

        public int value() {
        }

        public static ExcludeItem valueOf(String s) {
        }

        public static ExcludeItem[] values() {
            return (ExcludeItem[])ExcludeItem.mRL.clone();
        }
    }

    private static final String UNKNOWN;
    private SlidingDialog dwR;
    private static final int mQL;
    private DJIKey mQM;
    private DJIKey mQN;
    private DJIKey mQO;
    private DJIKey mQP;
    private DJIKey mQQ;
    private DJIKey mQR;
    private ListItem mQS;
    private ListItem mQT;
    private ListItem mQU;
    private ListItem mQV;
    private ListItem mQW;
    private ListItem mQX;
    private ListItem mQY;
    private ListItem mQZ;
    private ListItem mRa;
    private ListItem mRb;
    private ListItem mRc;
    private ListItem mRd;
    private ListItem mRe;
    private ListItem mRf;
    private AtomicBoolean mRg;
    private Subscription mRh;
    private Observable mRi;
    private Observable mRj;
    private Observable mRk;
    private Observable mRl;
    private Observable mRn;
    private Observable mRo;
    private Observable mRp;
    private Observable mRq;
    private boolean mRr;
    private int mRs;
    private SlidingDialog mRt;
    private CompositeSubscription subscriptions;

    public PreFlightCheckListPanel(Context context0) {
    }

    public PreFlightCheckListPanel(Context context0, AttributeSet attributeSet0) {
    }

    public PreFlightCheckListPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        if(this.mtw.TZ(v) == this.mRb) {
            this.ece();
            return;
        }
        if(this.mtw.TZ(v) == this.mQV) {
            this.bpn();
        }
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMappingStyle aircraftMappingStyle0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    static ListItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecyclerAdapter recyclerAdapter0, int v) {
        Resources resources0 = this.getResources();
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRy)) {
            String s = resources0.getString(string.overall_status);
            this.mQS = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_overall, s, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQS);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRz)) {
            String s1 = resources0.getString(string.flight_mode);
            this.mQY = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_topbar_flight_mode, s1, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQY);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRA)) {
            String s2 = resources0.getString(string.compass);
            this.mQV = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_compass, s2, "Unknown", 0xFF888888);
            this.mQV.BT(resources0.getString(string.compass_calibrate));
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQV);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRB)) {
            String s3 = resources0.getString(string.imu);
            this.mQU = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_imu, s3, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQU);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRC)) {
            String s4 = resources0.getString(string.esc_status);
            this.mRd = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_esc, s4, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRd);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRD)) {
            String s5 = resources0.getString(string.vision_status);
            this.mRe = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.visual_enable, s5, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRe);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRE)) {
            String s6 = resources0.getString(string.radio_quality);
            this.mQT = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_radio_channel_quality, s6, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQT);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRF)) {
            String s7 = resources0.getString(string.remote_controller_mode);
            this.mQZ = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_camera_setting_remote, s7, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQZ);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRG)) {
            String s8 = resources0.getString(string.aircraft_battery);
            this.mQW = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_camera_setting_battery, s8, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQW);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRH)) {
            String s9 = resources0.getString(string.remote_controller_battery);
            this.mQX = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_controler_battery, s9, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mQX);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRI)) {
            String s10 = resources0.getString(string.aircraft_battery_temperature);
            this.mRa = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_aircraft_battery_temperature, s10, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRa);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRJ)) {
            String s11 = resources0.getString(string.sd_card_capacity);
            this.mRb = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_sdcard, s11, "Unknown", 0xFF888888);
            this.mRb.BT(resources0.getString(string.sd_card_format));
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRb);
        }
        if(!ExcludeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ExcludeItem.mRK)) {
            String s12 = resources0.getString(string.preflight_checklist_gimbal_status);
            this.mRc = ListItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable.ic_checklist_gimbal, s12, "Unknown", 0xFF888888);
            recyclerAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRc);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListItem listItem0, Message message0, Resources resources0) {

        class dji.ui.panel.PreFlightCheckListPanel.10 implements Runnable {
            final PreFlightCheckListPanel mRu;
            final int mRv;

            dji.ui.panel.PreFlightCheckListPanel.10(int v) {
                PreFlightCheckListPanel.this = preFlightCheckListPanel0;
                this.mRv = v;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListPanel preFlightCheckListPanel0, ListItem listItem0, Message message0, Resources resources0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mQM = FlightControllerKey.create("FlightModeString");
        this.Wwwwwwwwwwwwwwwwwww(this.mQM);
        this.mQN = RemoteControllerKey.create("AircraftMappingStyle");
        this.Wwwwwwwwwwwwwwwwwww(this.mQN);
        this.mQO = RemoteControllerKey.create("ChargeRemaining");
        this.Wwwwwwwwwwwwwwwwwww(this.mQO);
        this.mQP = BatteryKey.create("Temperature");
        this.Wwwwwwwwwwwwwwwwwww(this.mQP);
        this.mQQ = CameraKey.create("SDCardRemainingSpaceInMB");
        this.Wwwwwwwwwwwwwwwwwww(this.mQQ);
        this.mQR = CameraKey.create("SDCardIsConnectedToPC");
        this.Wwwwwwwwwwwwwwwwwww(this.mQR);
    }

    private void bpn() {
        SlidingDialog slidingDialog0 = this.mRt;
        if(slidingDialog0 != null) {
            boolean z = slidingDialog0.isShowing();
            return;
        }
        dji.ui.panel.PreFlightCheckListPanel.12 preFlightCheckListPanel$120 = new OnEventListener() {
            final PreFlightCheckListPanel mRu;

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        };
        this.mRt = ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), this.getContext().getString(string.compass_calibration_confirm), preFlightCheckListPanel$120);
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public boolean dXU() {
        return true;
    }

    private void eca() {

        class dji.ui.panel.PreFlightCheckListPanel.2 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.2(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVTipEvent fPVTipLogic$FPVTipEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.3 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.3(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalEvent gimbalLogic$GimbalEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.4 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.4(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioChannelQualityEvent radioChannelQualityLogic$RadioChannelQualityEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.5 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.5(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUEvent iMULogic$IMUEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.6 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.6(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ESCEvent eSCLogic$ESCEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ESCEvent)object0));
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.7 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.7(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionEvent visionLogic$VisionEvent0) {
                ListItem listItem0 = PreFlightCheckListPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRu);
                PreFlightCheckListPanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mRu, listItem0, visionLogic$VisionEvent0.getMessage(), this.mRw);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.8 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.8(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompassEvent compassLogic$CompassEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.panel.PreFlightCheckListPanel.9 implements Action1 {
            final PreFlightCheckListPanel mRu;
            final Resources mRw;

            dji.ui.panel.PreFlightCheckListPanel.9(PreFlightCheckListPanel preFlightCheckListPanel0, Resources resources0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryEvent batteryLogic$BatteryEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void ecb() {
        if((this.mRg.compareAndSet(true, false)) && !this.subscriptions.isUnsubscribed()) {
            this.subscriptions.unsubscribe();
        }
    }

    private String ecc() {
    }

    private int ecd() {
    }

    private void ece() {

        class dji.ui.panel.PreFlightCheckListPanel.11 implements OnEventListener {
            final PreFlightCheckListPanel mRu;

            dji.ui.panel.PreFlightCheckListPanel.11(PreFlightCheckListPanel preFlightCheckListPanel0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.panel.PreFlightCheckListPanel.1 implements Action1 {
            final PreFlightCheckListPanel mRu;

            dji.ui.panel.PreFlightCheckListPanel.1(PreFlightCheckListPanel preFlightCheckListPanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightCheckListControlEvent events$PreFlightCheckListControlEvent0) {
                if(this.mRu.getVisibility() == 0) {
                    this.mRu.setVisibility(8);
                    return;
                }
                this.mRu.setVisibility(0);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PreFlightCheckListControlEvent)object0));
            }
        }

    }

    @Override  // android.view.View
    protected void onWindowVisibilityChanged(int v) {
    }

    class dji.ui.panel.PreFlightCheckListPanel.13 {
        static final int[] dtb;

        static {
        }
    }

}

