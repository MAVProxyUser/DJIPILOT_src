package com.dji.industry.pilot.flightbase.checklist;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.TabModeWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell.OnValueChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.utils.UnitUtils;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.keysdk.DJIKey;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.text.DecimalFormat;
import java.util.List;

public class FlightCheckList extends LinearLayout implements OnValueChangedListener, KeyView, View {
    public interface OnStatusChangedListener {
        void onClosed();
    }

    private static final String TAG;
    private KeyPresenter drg;
    private boolean dtA;
    private OnTabChangeListener dtB;
    private OnTabChangeListener dtC;
    private Disposable dtD;
    private SimpleDialog dti;
    Presenter dtj;
    FlyZoneRepository dtk;
    private OnStatusChangedListener dtl;
    private int dtm;
    private float dtn;
    private Boolean dto;
    private Boolean dtp;
    private ThermalIsothermUnit dtq;
    private int dtr;
    private DJIKey dts;
    private DJIKey dtt;
    private DJIKey dtu;
    private DJIKey dtv;
    private DJIKey dtw;
    private boolean dtx;
    private volatile boolean dty;
    private int dtz;
    TextView mBatteryTempStatus;
    TextView mCompassAction;
    TextView mCompassStatusTv;
    private final CompositeDisposable mCompositeDisposable;
    private DecimalFormat mDecimalFormat;
    EditorCell mGoHomeEditCell;
    TextView mIMUAction;
    TextView mIMUStatusTv;
    TabModeWidget mRCModeWidget;
    android.view.View mRcModeLayout;
    TextView mRcModeTv;
    android.view.View mRcSlaveModeLayout;
    TextView mRcSlaveModeTv;
    TabModeWidget mSlaverRCModePM430Widget;
    TabModeWidget mSlaverRCModeWidget;

    static {
        FlightCheckList.TAG = "FlightCheckList";
    }

    public FlightCheckList(Context context0) {
    }

    public FlightCheckList(Context context0, AttributeSet attributeSet0) {
    }

    public FlightCheckList(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mCompositeDisposable = new CompositeDisposable();
        this.dty = false;
        this.dtz = 2000;
        this.dtB = new OnTabChangeListener() {
            final FlightCheckList dtE;

            @Override  // com.dji.industry.pandora.uikit.widget.TabModeWidget$OnTabChangeListener
            public void onTabChanged(int v, int v1) {
            }
        };
        this.dtC = new OnTabChangeListener() {
            final FlightCheckList dtE;

            {
                FlightCheckList.this = flightCheckList0;
                super();
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
            }

            public static void lambda$gSy9o3yM1B8p1cSDsA3dtjqeKPg(com.dji.industry.pilot.flightbase.checklist.FlightCheckList.4 flightCheckList$40, int v, Boolean boolean0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.TabModeWidget$OnTabChangeListener
            public void onTabChanged(int v, int v1) {
            }
        };
        this.initialize(context0);
    }

    public FlightCheckList(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.mCompositeDisposable = new CompositeDisposable();
        this.dty = false;
        this.dtz = 2000;
        this.dtB = new OnTabChangeListener() {
            final FlightCheckList dtE;

            @Override  // com.dji.industry.pandora.uikit.widget.TabModeWidget$OnTabChangeListener
            public void onTabChanged(int v, int v1) {
            }
        };
        this.dtC = new OnTabChangeListener() {
            final FlightCheckList dtE;

            {
                FlightCheckList.this = flightCheckList0;
                super();
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
            }

            public static void lambda$gSy9o3yM1B8p1cSDsA3dtjqeKPg(com.dji.industry.pilot.flightbase.checklist.FlightCheckList.4 flightCheckList$40, int v, Boolean boolean0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.TabModeWidget$OnTabChangeListener
            public void onTabChanged(int v, int v1) {
            }
        };
        this.initialize(context0);
    }

    private void Illlllllllllllllllllllllll(Boolean boolean0) throws Exception {

        class com.dji.industry.pilot.flightbase.checklist.FlightCheckList.1 implements Consumer {
            final FlightCheckList dtE;

            com.dji.industry.pilot.flightbase.checklist.FlightCheckList.1(FlightCheckList flightCheckList0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
            }
        }

    }

    private void Illllllllllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$View
    public void Kkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$View
    public void Kkkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    private String Lllll(float f) {
    }

    private void Oooooooo(List list0) throws Exception {
    }

    private void Wwwwww(Throwable throwable0) throws Exception {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightCheckList flightCheckList0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightCheckList flightCheckList0) {
        return flightCheckList0.mCompositeDisposable;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {

        class com.dji.industry.pilot.flightbase.checklist.FlightCheckList.3 implements Consumer {
            final FlightCheckList dtE;
            final int dtF;

            com.dji.industry.pilot.flightbase.checklist.FlightCheckList.3(FlightCheckList flightCheckList0, int v) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, SingleEmitter singleEmitter0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightCheckList flightCheckList0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightCheckList flightCheckList0, int v, int v1) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.EditorCell$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, int v, int v1) {

        class com.dji.industry.pilot.flightbase.checklist.FlightCheckList.5 implements OnClickListener {
            final FlightCheckList dtE;
            final int dtG;

            com.dji.industry.pilot.flightbase.checklist.FlightCheckList.5(FlightCheckList flightCheckList0, int v) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.checklist.FlightCheckList.6 implements OnClickListener {
            final FlightCheckList dtE;

            com.dji.industry.pilot.flightbase.checklist.FlightCheckList.6(FlightCheckList flightCheckList0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void X(android.view.View view0) throws Exception {
    }

    private void Zzzz(int v, int v1) {
        if(this.dti != null && (this.dti.isShowing())) {
            return;
        }
        this.dti = new Builder(this.getContext()).Kkkkkkkkk("Switching the control stick mode changes how the aircraft is operated. Fly with caution").gA(0x7F110294).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FlightCheckList.ugtvjW-ESdPoSwHZBQuQtr1vBlE(this, v)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FlightCheckList.RycNyNBn9CXnC8yy-yeevk4gxoA(this, v1, v)).ad(false).QY();  // string:cancel "Cancel"
        if(!this.dti.isShowing()) {
            this.dti.show();
        }
    }

    private void ajs() {
    }

    private void asA() {
        this.asv();
    }

    private void asv() {
    }

    public void asw() {
    }

    private void asx() {
    }

    private void asy() {
    }

    private void asz() {
    }

    private int getMaxHeightLimitValue() {
    }

    protected String getUnitStr() {
    }

    private void initialize(Context context0) {
    }

    private void initializeInjector() {
    }

    public static void lambda$5AlPm46VdZLVf9Cf1RxcHU987h8(FlightCheckList flightCheckList0, Boolean boolean0) {
    }

    public static void lambda$JtNNXNrXytTgfh_x5ArnxXJ5IT4(FlightCheckList flightCheckList0, android.view.View view0) {
    }

    public static void lambda$O12UTA7BnpPf-X7h2SmVZzMQZKs(FlightCheckList flightCheckList0, int v, Boolean boolean0) {
    }

    public static void lambda$RycNyNBn9CXnC8yy-yeevk4gxoA(FlightCheckList flightCheckList0, int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        flightCheckList0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, materialDialog0, dialogAction0);
    }

    public static void lambda$gVatWaLK4eomb8g-vIEitcH9LcY(FlightCheckList flightCheckList0, Context context0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$o4lJYWlgCDFqd-lVoA-ihhNSS3E(FlightCheckList flightCheckList0, List list0) {
        flightCheckList0.Oooooooo(list0);
    }

    public static void lambda$qFmYuerasge0-HH7fRjnJZrz4OI(FlightCheckList flightCheckList0, Throwable throwable0) {
    }

    public static void lambda$ugtvjW-ESdPoSwHZBQuQtr1vBlE(FlightCheckList flightCheckList0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$View
    public void mN(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$View
    public void mO(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$View
    public void mP(int v) {
    }

    private void mS(int v) {
    }

    private int mT(int v) {
        return this.dtA ? Math.round(((float)v) * 3.2808f) : v;
    }

    private int mU(int v) {
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        RxBus.aWN().register(this);
        this.asz();
        super.onAttachedToWindow();
    }

    @OnClick({0x7F0A0264})  // id:checklist_manual_close_btn
    public void onClickClose() {
        OnStatusChangedListener flightCheckList$OnStatusChangedListener0 = this.dtl;
        if(flightCheckList$OnStatusChangedListener0 != null) {
            flightCheckList$OnStatusChangedListener0.onClosed();
        }
    }

    public void onClickCompassCalibrate() {
    }

    public void onClickIMUCalibrate() {
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    public void onEventTemperatureUnitChanged(Integer integer0) {
    }

    @Subscribe(tags = {@Tag("tag_on_unit_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventUnitChanged(Integer integer0) {
        int v = this.mU(this.mGoHomeEditCell.getValue());
        this.dtA = UnitUtils.bOR() == 0;
        this.asx();
        this.mP(v);
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setOnStatusChangedListener(OnStatusChangedListener flightCheckList$OnStatusChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dts)) {
            this.dtn = (float)(((Float)object0));
            return;
        }
        if(dJIKey0.equals(this.dtt)) {
            this.dtq = (ThermalIsothermUnit)object0;
            return;
        }
        if(dJIKey0.equals(this.dtu)) {
            this.dtx = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.checklist.FlightCheckList.7 {
        static final int[] dtH;

        static {
        }
    }

}

