package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.product.Model;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

public class SdrBandWidthSelectCell extends TabSelectCell implements OnTabChangeListener, KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Bandwidth extends Enum {
        public static final enum Bandwidth BANDWIDTH_10MHz;
        public static final enum Bandwidth BANDWIDTH_20MHz;
        public static final enum Bandwidth BANDWIDTH_40MHz;
        public static final enum Bandwidth UNKNOWN;
        private static final Bandwidth[] eaN;
        private String mName;
        private int mValue;

        static {
            Bandwidth.BANDWIDTH_20MHz = new Bandwidth("BANDWIDTH_20MHz", 0, "20HMZ", 0);
            Bandwidth.BANDWIDTH_10MHz = new Bandwidth("BANDWIDTH_10MHz", 1, "10HMZ", 1);
            Bandwidth.BANDWIDTH_40MHz = new Bandwidth("BANDWIDTH_40MHz", 2, "40HMZ", 2);
            Bandwidth.UNKNOWN = new Bandwidth("UNKNOWN", 3, "", -1);
            Bandwidth.eaN = new Bandwidth[]{Bandwidth.BANDWIDTH_20MHz, Bandwidth.BANDWIDTH_10MHz, Bandwidth.BANDWIDTH_40MHz, Bandwidth.UNKNOWN};
        }

        private Bandwidth(String s, int v, String s1, int v1) {
        }

        public static Bandwidth find(int v) {
        }

        public String getName() {
        }

        public int getValue() {
        }

        public static Bandwidth valueOf(String s) {
        }

        public static Bandwidth[] values() {
            return (Bandwidth[])Bandwidth.eaN.clone();
        }
    }

    private DJIKey dZu;
    private KeyPresenter drg;
    private DJIKey eaF;
    private DJIKey eaG;
    private DJIKey eaH;
    private OcuSyncBandwidth eaI;
    private Model eaJ;
    private List eaK;
    private ChannelSelectionMode eaL;
    private OcuSyncFrequencyBand eaM;
    private CompositeDisposable mCompositeDisposable;

    public SdrBandWidthSelectCell(Context context0) {
        this(context0, null);
    }

    public SdrBandWidthSelectCell(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public SdrBandWidthSelectCell(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.eaK = new ArrayList();
        this.init();
    }

    private void Lll(Boolean boolean0) throws Exception {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncBandwidth ocuSyncBandwidth0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    private void aCU() {
        if(this.eaL != ChannelSelectionMode.AUTO && !GlobalParamsManager.getInstance().bNF() && !CommonUtil.isP4RTK(null) && this.eaM != OcuSyncFrequencyBand.FREQUENCY_BAND_840M_1_DOT_4_GHZ) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    private void aGC() {
    }

    private void aGD() {
    }

    private void aGE() {
    }

    private void init() {
    }

    public static void lambda$Vsu2ceEj_wkVHIj8vpN2WWFuF1U(SdrBandWidthSelectCell sdrBandWidthSelectCell0, Boolean boolean0) {
        sdrBandWidthSelectCell0.Lll(boolean0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

