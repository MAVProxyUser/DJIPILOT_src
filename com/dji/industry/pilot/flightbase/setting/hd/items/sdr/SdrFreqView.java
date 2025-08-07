package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.HDInterference;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.FrequencyInterference;
import dji.common.airlink.OcuSyncBandwidth;
import dji.keysdk.DJIKey;
import java.util.ArrayList;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.LineChartData;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.view.LineChartView;

public class SdrFreqView extends RelativeLayout implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class FreqBand extends Enum {
        public static final enum FreqBand ecF;
        public static final enum FreqBand ecG;
        public static final enum FreqBand ecH;
        public static final enum FreqBand ecI;
        public static final enum FreqBand ecJ;
        private static final FreqBand[] ecK;

        static {
        }

        private FreqBand(String s, int v) {
        }

        public static FreqBand valueOf(String s) {
        }

        public static FreqBand[] values() {
        }
    }

    private static final String TAG;
    private KeyPresenter dtQ;
    private DJIKey eaF;
    private DJIKey eaG;
    private DJIKey ebA;
    private Integer[] ebL;
    private LineChartView ebS;
    private LineChartData ebT;
    private SdrFreqRangeRectView ebU;
    private SdrFreqRangeTextView ebV;
    private SdrRectCenterTextView ebW;
    private TextView ebX;
    private SdrChartRightYAxisView ebY;
    private SdrDistanceLineView ebZ;
    private int ebi;
    private float ebl;
    private DJIKey ebz;
    private Integer ecA;
    private Integer ecB;
    private boolean ecC;
    private boolean ecD;
    private static final int eca;
    private static final int ecb;
    public static final int ecc;
    public static final int ecd;
    public static final int ece;
    private final int ecf;
    private final int ecg;
    private final int ech;
    private final int eci;
    private int ecj;
    private final float eck;
    private final float ecl;
    private final float ecm;
    private final float ecn;
    private float eco;
    private final int ecp;
    private final int ecq;
    private final int ecr;
    private final int ecs;
    private FreqBand ect;
    private DJIKey ecu;
    private DJIKey ecv;
    private DJIKey ecw;
    private DJIKey ecx;
    private OcuSyncBandwidth ecy;
    private ChannelSelectionMode ecz;

    public SdrFreqView(Context context0) {
    }

    public SdrFreqView(Context context0, AttributeSet attributeSet0) {
    }

    static SdrRectCenterTextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrFreqView sdrFreqView0) {
    }

    static SdrFreqRangeTextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrFreqView sdrFreqView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelSelectionMode channelSelectionMode0) {
    }

    private void aGF() {
    }

    private void aGG() {
    }

    private void aGO() {
        int v1;
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(new PointValue(0.0f, 0.0f));
        for(int v = 0; true; ++v) {
            v1 = this.ecj;
            if(v >= v1) {
                break;
            }
            arrayList0.add(new PointValue(((float)v) + 0.5f, 0.0f));
        }
        arrayList0.add(new PointValue(((float)v1), 0.0f));
        Line line0 = new Line(arrayList0);
        line0.ZN(2);
        line0.xL(false);
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(line0);
        this.ebT = new LineChartData(arrayList1);
    }

    private void aGP() {
    }

    private void aGQ() {
    }

    private void aGR() {
    }

    private void asD() {
    }

    private void initView() {

        class com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqView.1 implements OnRangeChangedListener {
            final SdrFreqView ecE;

            com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqView.1(SdrFreqView sdrFreqView0) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqRangeRectView$OnRangeChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, boolean z) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqRangeRectView$OnRangeChangedListener
            public void hD(String s) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.RelativeLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    public void setChannels(HDInterference[] arr_hDInterference) {
    }

    private void setValues(FrequencyInterference[] arr_frequencyInterference) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

