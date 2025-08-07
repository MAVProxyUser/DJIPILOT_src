package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.HDInterference;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.SDRHdOffsetParams;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class SdrInfoTextCell extends TextCell {
    static class LbSignalInfo extends SignalInfo {
        public int channel;
        public LightbridgeDataRate ecR;
        public int strength;

        private LbSignalInfo() {
        }

        LbSignalInfo(com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.1 sdrInfoTextCell$10) {
        }

        @Override
        public String toString() {
        }
    }

    public static class LbSignalStrengthCollector extends SignalStrengthCollector implements KeyView {
        private KeyPresenter drg;
        private SignalStrengthReceiver ecN;
        private final int ecS;
        private final int ecT;
        private LbSignalInfo ecU;
        AirLinkRepository ecV;
        private DJIKey ecW;
        private DJIKey ecX;
        private HDInterference[] ecY;
        private CompositeDisposable mCompositeDisposable;

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDInterference[] arr_hDInterference) throws Exception {
            this.ecY = arr_hDInterference;
            this.aGS();
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignalStrengthReceiver sdrInfoTextCell$SignalStrengthReceiver0) {
        }

        private void aGS() {
        }

        private void atQ() {
        }

        public static void lambda$lob6zcKNHIpX_GtssG4XwnyzD60(LbSignalStrengthCollector sdrInfoTextCell$LbSignalStrengthCollector0, HDInterference[] arr_hDInterference) {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onAttachedToWindow() {
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ecW);
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ecX);
            this.drg.onStart();
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.ecV.abZ().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.SdrInfoTextCell.LbSignalStrengthCollector.lob6zcKNHIpX_GtssG4XwnyzD60(this)));
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onCreate() {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onDestroy() {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onDetachedFromWindow() {
        }

        @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
        public void transformValue(DJIKey dJIKey0, Object object0) {
        }

        @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
        public void updateWidget(DJIKey dJIKey0, Object object0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class LinkType extends Enum {
        public static final enum LinkType ecZ;
        public static final enum LinkType eda;
        private static final LinkType[] edb;

        static {
        }

        private LinkType(String s, int v) {
        }

        public static LinkType valueOf(String s) {
        }

        public static LinkType[] values() {
        }
    }

    static class SdrSignalInfo extends SignalInfo {
        private static final String edc;
        public float edd;
        public OcuSyncBandwidth ede;
        public float edf;

        private SdrSignalInfo() {
        }

        SdrSignalInfo(com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.1 sdrInfoTextCell$10) {
        }

        @Override
        public String toString() {
        }
    }

    public static class SdrSignalStrengthCollector extends SignalStrengthCollector implements KeyView {
        private KeyPresenter drg;
        private DJIKey eaF;
        private DJIKey ebA;
        private DJIKey ebB;
        private Integer[] ebL;
        private SDRHdOffsetParams ebM;
        private float ebj;
        private int ebk;
        private Integer ebm;
        private float ebn;
        private FrequencyInterference[] ebu;
        private DJIKey eby;
        private DJIKey ebz;
        private SignalStrengthReceiver ecN;
        private final int ecS;
        private final int ecT;
        private SdrSignalInfo edg;
        private DJIKey edh;
        private float edi;
        private CompositeDisposable mCompositeDisposable;

        public SdrSignalStrengthCollector() {
            this.ecS = 0xFFFFFFA1;
            this.ecT = -85;
            this.ebm = (int)0x7FFFFFFF;
            this.ebk = 5;
            this.edi = 3.402823E+38f;
            this.ebj = 2400.5f;
            this.ebn = 3.402823E+38f;
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignalStrengthReceiver sdrInfoTextCell$SignalStrengthReceiver0) {
        }

        public void aGG() {
            if(this.edg.ede != null && this.ebL != null) {
                float f = 5.0f;
                if(this.edg.ede == OcuSyncBandwidth.Bandwidth20MHz) {
                    f = 10.0f;
                }
                else if(this.edg.ede == OcuSyncBandwidth.Bandwidth40MHZ) {
                    f = 20.0f;
                }
                float f1 = (float)(((int)this.ebL[0]));
                switch(f1) {
                    case 0x45160000: 
                    case 0x45AAF000: {
                        break;
                    }
                    default: {
                        f1 -= f;
                    }
                }
                this.ebj = f1;
            }
        }

        private void aGI() {
        }

        private void aGT() {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onAttachedToWindow() {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onCreate() {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onDestroy() {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthCollector
        public void onDetachedFromWindow() {
        }

        @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
        public void transformValue(DJIKey dJIKey0, Object object0) {
            if(this.ebz.equals(dJIKey0)) {
                this.ebu = (FrequencyInterference[])object0;
                return;
            }
            if(this.eby.equals(dJIKey0)) {
                this.ebm = (Integer)object0;
                return;
            }
            if(this.ebA.equals(dJIKey0)) {
                this.ebL = (Integer[])object0;
                return;
            }
            if(this.ebB.equals(dJIKey0)) {
                this.ebM = (SDRHdOffsetParams)object0;
            }
        }

        @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
        public void updateWidget(DJIKey dJIKey0, Object object0) {
        }
    }

    static class SignalInfo {
        private SignalInfo() {
        }

        SignalInfo(com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.1 sdrInfoTextCell$10) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SignalLevel extends Enum {
        public static final enum SignalLevel edj;
        public static final enum SignalLevel edk;
        public static final enum SignalLevel edl;
        public static final enum SignalLevel edm;
        private static final SignalLevel[] edn;

        static {
        }

        private SignalLevel(String s, int v) {
        }

        public static SignalLevel valueOf(String s) {
        }

        public static SignalLevel[] values() {
        }
    }

    public static abstract class SignalStrengthCollector {
        public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignalStrengthReceiver arg1);

        public void onAttachedToWindow() {
        }

        public abstract void onCreate();

        public abstract void onDestroy();

        public void onDetachedFromWindow() {
        }
    }

    interface SignalStrengthReceiver {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkType arg1, SignalInfo arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignalLevel arg1);
    }

    private static final String TAG;
    private String ecL;
    private SignalStrengthCollector ecM;
    private SignalStrengthReceiver ecN;

    public SdrInfoTextCell(Context context0) {
    }

    public SdrInfoTextCell(Context context0, AttributeSet attributeSet0) {
    }

    public SdrInfoTextCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        SignalStrengthCollector sdrInfoTextCell$SignalStrengthCollector0 = this.ecM;
        if(sdrInfoTextCell$SignalStrengthCollector0 != null) {
            sdrInfoTextCell$SignalStrengthCollector0.onDetachedFromWindow();
        }
        super.onDetachedFromWindow();
    }

    class com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2 {
        static final int[] ecP;
        static final int[] ecQ;

        static {
            com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecQ = new int[LightbridgeDataRate.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecQ[LightbridgeDataRate.BANDWIDTH_4_MBPS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecQ[LightbridgeDataRate.BANDWIDTH_6_MBPS.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecQ[LightbridgeDataRate.BANDWIDTH_8_MBPS.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecQ[LightbridgeDataRate.BANDWIDTH_10_MBPS.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecP = new int[SignalLevel.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecP[SignalLevel.edl.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecP[SignalLevel.edj.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.2.ecP[SignalLevel.edk.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.1 implements SignalStrengthReceiver {
        final SdrInfoTextCell ecO;

        com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell.1() {
            SdrInfoTextCell.this = sdrInfoTextCell0;
            super();
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthReceiver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkType sdrInfoTextCell$LinkType0, SignalInfo sdrInfoTextCell$SignalInfo0) {
        }

        @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrInfoTextCell$SignalStrengthReceiver
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignalLevel sdrInfoTextCell$SignalLevel0) {
        }
    }

}

