package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.error.DJIError;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.ui.R.id;
import dji.ui.adapter.RecyclerAdapter.OnSeekBarChangeListener;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.DULSeekBar;
import dji.ui.internal.DULSwitchButton;
import dji.ui.internal.Events.TemperatureUnitChangedEvent;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem.ItemType;
import dji.ui.model.ListItem;
import java.util.List;

public class ThermalIsothermListWidget extends ListViewWidget implements OnSeekBarChangeListener {
    final class DJIKeyValuePair {
        final ThermalIsothermListWidget mDt;
        public DJIKey mDw;
        public Object mDx;

        public DJIKeyValuePair(ThermalIsothermListWidget thermalIsothermListWidget0, DJIKey dJIKey0, Object object0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SearchType extends Enum {
        public static final enum SearchType mDA;
        private static final SearchType[] mDC;
        public static final enum SearchType mDy;
        public static final enum SearchType mDz;

        static {
        }

        private SearchType(String s, int v) {
            super(s, v);
        }

        public static SearchType valueOf(String s) {
            return (SearchType)Enum.valueOf(SearchType.class, s);
        }

        public static SearchType[] values() {
        }
    }

    private static final String TAG;
    private static final int gLl;
    private static final int gLm;
    private static final int gLn;
    private static final int gLo;
    private static final ItemProperty[] mBJ;
    private ItemProperty[] mBO;
    private static final int mCA;
    private static final int mCB;
    private static final int mCC;
    private static final int mCD;
    private static final int mCE;
    private static final int mCF;
    private static final int mCG;
    private static final int mCH;
    protected DJIKey mCI;
    protected DJIKey mCJ;
    protected DJIKey mCK;
    protected DJIKey mCL;
    protected DJIKey mCM;
    protected DJIKey mCN;
    protected Boolean mCO;
    protected ThermalIsothermUnit mCP;
    protected int mCQ;
    protected int mCR;
    protected int mCS;
    protected int mCT;
    protected ThermalGainMode mCU;
    private static final int mCV;
    private static final int mCW;
    private static final int mCX;
    private static final int mCY;
    private static int mCZ;
    protected DJIKey mCp;
    private static int mDa;
    private static final int mDc;
    private static final int mDd;
    private static final int mDe;
    private static final int mDf;
    private static final int mDg;
    private static final int mDh;
    private static final int mDi;
    private static final int mDj;
    private static final int mDk;
    private static final int mDl;
    private static final int mDm;
    private static final int mDn;
    private static final int mDo;
    private static final int mDp;
    private int mDq;
    private int mDr;
    private SearchType mDs;
    private int maxValue;
    private int minValue;
    private Subscription subscription;

    static {
    }

    public ThermalIsothermListWidget(Context context0) {
    }

    public ThermalIsothermListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalIsothermListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        if(v != 1) {
            switch(v) {
                case 0: {
                    if((view0 instanceof DULSwitchButton)) {
                        this.setIsothermEnableToCamera(((DULSwitchButton)view0).isChecked());
                        return;
                    }
                    return;
                }
                case 2: {
                    if(!CommonUtil.isOnlyDoubleISOSupported(this.keyIndex)) {
                    }
                    this.Kkkkkkkkkkkkkkk(0, 41, 0x20, 27);
                    this.mDs = SearchType.mDz;
                    this.Wwwwwwwwwwwwwwwwwwwwwwwww(this.mCK);
                    this.mtw.onItemClick(2);
                    this.setCustomRangeVisible(false);
                    return;
                }
                case 3: {
                    if(CommonUtil.isOnlyDoubleISOSupported(this.keyIndex)) {
                        this.Kkkkkkkkkkkkkkk(0, this.mDr, 0x95, this.mDq);
                    }
                    else {
                        this.Kkkkkkkkkkkkkkk(0, 538, 0x95, 66);
                    }
                    this.mDs = SearchType.mDA;
                    this.Wwwwwwwwwwwwwwwwwwwwwwwww(this.mCK);
                    this.mtw.onItemClick(3);
                    this.setCustomRangeVisible(false);
                    return;
                }
                case 4: {
                    this.mtw.onItemClick(4);
                    this.setCustomRangeVisible(true);
                    this.mDs = SearchType.mDy;
                    return;
                }
                case 5: 
                case 6: 
                case 7: {
                    if((view0 instanceof DULSeekBar)) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DULSeekBar)view0), ((DULSeekBar)view0).getProgress(), v);
                        return;
                    }
                    if((view0 instanceof ImageView)) {
                        ListItem listItem0 = this.mtw.TZ(v);
                        if(view0.getId() != id.list_item_plus) {
                            if(view0.getId() == id.list_item_minus && listItem0.getProgress() - 1 >= 0) {
                                listItem0.setProgress(listItem0.getProgress() - 1);
                            }
                        }
                        else if(listItem0.getProgress() + 1 <= listItem0.RZ()) {
                            listItem0.setProgress(listItem0.getProgress() + 1);
                        }
                        if(v != 5) {
                            if(v == 6) {
                                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCL, listItem0.getProgress() + this.mCS);
                            }
                            else {
                                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCM, listItem0.getProgress() + this.minValue);
                            }
                        }
                        else if(CommonUtil.isOnlyDoubleISOSupported(this.keyIndex)) {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCK, listItem0.getProgress() + this.mCS);
                        }
                        else {
                            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCK, listItem0.getProgress() + this.mCR);
                        }
                        this.mtw.notifyItemChanged(v);
                    }
                    return;
                }
                default: {
                    return;
                }
            }
        }
        else if(KeyManager.getInstance() != null && KeyManager.getInstance().getValue(this.mCN) != null) {
            if(((CameraType)KeyManager.getInstance().getValue(this.mCN)) == CameraType.DJICameraTypeFC1705) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalIsothermUnitsListWidgetForXT2(this.getContext()));
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalIsothermUnitsListWidget(this.getContext()));
            return;
        }
    }

    private void Kkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    protected String UI(int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.advance.ThermalIsothermListWidget.5 implements Func1 {
            final DJIKey cNT;
            final ThermalIsothermListWidget mDt;

            dji.ui.internal.advance.ThermalIsothermListWidget.5(ThermalIsothermListWidget thermalIsothermListWidget0, DJIKey dJIKey0) {
            }

            public Boolean ai(Throwable throwable0) {
                DJILog.e("ThermalIsothermListWidget", this.cNT.toString() + " " + throwable0.getMessage(), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }


        class dji.ui.internal.advance.ThermalIsothermListWidget.6 implements OnSubscribe {
            final DJIKey cNT;
            final ThermalIsothermListWidget mDt;
            final Object val$value;

            dji.ui.internal.advance.ThermalIsothermListWidget.6(ThermalIsothermListWidget thermalIsothermListWidget0, DJIKey dJIKey0, Object object0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.ui.internal.advance.ThermalIsothermListWidget.6.1 implements SetCallback {
                    final dji.ui.internal.advance.ThermalIsothermListWidget.6 mDv;
                    final Subscriber val$subscriber;

                    dji.ui.internal.advance.ThermalIsothermListWidget.6.1(dji.ui.internal.advance.ThermalIsothermListWidget.6 thermalIsothermListWidget$60, Subscriber subscriber0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Subscriber)object0));
            }
        }

    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, int v) {

        class dji.ui.internal.advance.ThermalIsothermListWidget.4 implements SetCallback {
            final DJIKey cNT;
            final ThermalIsothermListWidget mDt;

            dji.ui.internal.advance.ThermalIsothermListWidget.4(ThermalIsothermListWidget thermalIsothermListWidget0, DJIKey dJIKey0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.e("ThermalIsothermListWidget", "setIsothermValueToCamera failed " + dJIError0.getDescription(), new Object[0]);
                this.mDt.Wwwwwwwwwwwwwwwwwwwwwwwww(this.cNT);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermListWidget thermalIsothermListWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermListWidget thermalIsothermListWidget0) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermListWidget thermalIsothermListWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermListWidget thermalIsothermListWidget0, List list0) {
        thermalIsothermListWidget0.gq(list0);
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, int v1) {
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULSeekBar dULSeekBar0, int v, boolean z, int v1) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    protected void aEz() {
    }

    // String Decryptor: 2 succeeded, 0 failed
    static String access$400() {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    protected void bBJ() {
        this.mtw = new RecyclerAdapter(this);
        this.mtw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.mtw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        if(this.mBO != null && this.mBO.length > 0) {
            for(int v = 0; v < this.mBO.length; ++v) {
                ListItem listItem0 = new ListItem();
                listItem0.setTitle(this.getResources().getString(this.mBO[v].mLA));
                listItem0.mLo = this.mBO[v].mLC;
                listItem0.setEnabled(false);
                if(listItem0.mLo == ItemType.PARENT_TYPE || listItem0.mLo == ItemType.TEXT_TYPE) {
                    listItem0.setEnabled(true);
                }
                this.mtw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listItem0);
            }
            this.dZx();
            this.mtv.setAdapter(this.mtw);
        }
    }

    private void dZA() {
    }

    private boolean dZB() {
    }

    private boolean dZC() {
        return CommonUtil.isOnlyDoubleISOSupported(this.keyIndex) ? this.mCP == ThermalIsothermUnit.CELSIUS && (this.mCU == ThermalGainMode.AUTO || (CommonUtil.isTP1810Camera(this.keyIndex)) || (CommonUtil.isGD610SlaveCamera(this.keyIndex))) && this.mCS == 66 && this.mCR == 0x95 && this.mCQ == 400 : this.mCP == ThermalIsothermUnit.CELSIUS && this.mCU == ThermalGainMode.AUTO && this.mCS == 66 && this.mCR == 0x95 && this.mCQ == 538;
    }

    private boolean dZD() {
    }

    protected void dZE() {
    }

    private void dZF() {
    }

    private void dZG() {
    }

    protected void dZx() {
    }

    protected String getUnitStr() {
    }

    private void gq(List list0) {

        class dji.ui.internal.advance.ThermalIsothermListWidget.2 implements Action1 {
            final ThermalIsothermListWidget mDt;
            final List mDu;

            dji.ui.internal.advance.ThermalIsothermListWidget.2(List list0) {
                ThermalIsothermListWidget.this = thermalIsothermListWidget0;
                this.mDu = list0;
                super();
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.internal.advance.ThermalIsothermListWidget.1 implements Action1 {
            final ThermalIsothermListWidget mDt;

            dji.ui.internal.advance.ThermalIsothermListWidget.1() {
                ThermalIsothermListWidget.this = thermalIsothermListWidget0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnitChangedEvent events$TemperatureUnitChangedEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private boolean isCustom() {
    }

    protected void mG() {
        this.minValue = 0;
        this.maxValue = 100;
        int v = 0;
        int v1 = 100;
        int v2 = this.mCQ;
        int v3 = this.mCR;
        int v4 = this.mCS;
        if(this.mCP == ThermalIsothermUnit.CELSIUS) {
            this.dZF();
            v = this.rd(0);
            v1 = this.rd(100);
            v2 = this.rd(this.mCQ);
            v3 = this.rd(this.mCR);
            v4 = this.rd(this.mCS);
        }
        if(CommonUtil.isOnlyDoubleISOSupported(this.keyIndex)) {
            ListItem listItem0 = this.mtw.TZ(5);
            listItem0.setTitle(this.UI(5) + " (" + v4 + this.getUnitStr() + "~" + v1 + this.getUnitStr() + ")");
            listItem0.il(100 - this.mCS);
            listItem0.setProgress(this.mCQ - this.mCS);
            this.mtw.notifyItemChanged(5);
            ListItem listItem1 = this.mtw.TZ(7);
            listItem1.setTitle(this.UI(7) + " (" + v + this.getUnitStr() + "~" + v2 + this.getUnitStr() + ")");
            listItem1.il(this.mCQ);
            listItem1.setProgress(this.mCS);
            this.mtw.notifyItemChanged(7);
            return;
        }
        ListItem listItem2 = this.mtw.TZ(5);
        listItem2.setTitle(this.UI(5) + " (" + v3 + this.getUnitStr() + "~" + v1 + this.getUnitStr() + ")");
        listItem2.il(100 - this.mCR);
        listItem2.setProgress(this.mCQ - this.mCR);
        this.mtw.notifyItemChanged(5);
        ListItem listItem3 = this.mtw.TZ(6);
        listItem3.setTitle(this.UI(6) + " (" + v4 + this.getUnitStr() + "~" + v2 + this.getUnitStr() + ")");
        listItem3.il(this.mCQ - this.mCS);
        listItem3.setProgress(this.mCR - this.mCS);
        this.mtw.notifyItemChanged(6);
        ListItem listItem4 = this.mtw.TZ(7);
        listItem4.setTitle(this.UI(7) + " (" + v + this.getUnitStr() + "~" + v3 + this.getUnitStr() + ")");
        listItem4.il(this.mCR);
        DJILog.d(("max " + this.mCR), new Object[0]);
        listItem4.setProgress(this.mCS);
        this.mtw.notifyItemChanged(7);
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void onDetachedFromWindow() {
        if(this.subscription != null && !this.subscription.isUnsubscribed()) {
            this.subscription.unsubscribe();
        }
        super.onDetachedFromWindow();
    }

    private int rd(int v) {
    }

    private void setCustomRangeVisible(boolean z) {
        boolean z1 = CommonUtil.isOnlyDoubleISOSupported(this.keyIndex) ? false : z;
        if(this.mCO.booleanValue()) {
            this.mtw.TZ(7).setVisible(z);
            this.mtw.TZ(6).setVisible(z1);
            this.mtw.TZ(5).setVisible(z);
            this.mtw.notifyDataSetChanged();
        }
    }

    protected void setIsothermEnableToCamera(boolean z) {

        class dji.ui.internal.advance.ThermalIsothermListWidget.3 implements SetCallback {
            final ThermalIsothermListWidget mDt;

            dji.ui.internal.advance.ThermalIsothermListWidget.3(ThermalIsothermListWidget thermalIsothermListWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }
}

