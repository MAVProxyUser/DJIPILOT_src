package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.LengthUnit;
import dji.common.camera.LonLatFormat;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.WatermarkDisplayContentSettings;
import dji.common.camera.WatermarkSettings;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.WatermarkWidgetEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

public class WatermarkWidget extends AppCompatTextView implements KeyView {
    private static final String MANUFACTURER;
    private static final String TAG;
    private DisplayMode cKM;
    private static SimpleDateFormat cOd;
    private Disposable cSR;
    private DJIKey dJf;
    private boolean dLE;
    private DJIKey dSV;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey duy;
    private int dwT;
    private GPSSignalLevel dyY;
    private DJIKey dyZ;
    private DJIKey dza;
    private DJIKey eNZ;
    private boolean eOc;
    private Subscription eTF;
    private DJIKey fcz;
    private static final String fgA;
    private static final int fgB;
    private static final int fgC;
    private static final int fgD;
    private static final int fgE;
    private static final int fgF;
    private static final int fgG;
    private static final int fgH;
    private static final int fgI;
    private static final int fgJ;
    private static final int fgK;
    private static final int fgL;
    private static final int fgM;
    private static final int fgN;
    private static final int fgO;
    private static final int fgP;
    private static final int fgQ;
    private static final int fgR;
    private DJIKey fgS;
    private DJIKey fgT;
    private DJIKey fgU;
    private DJIKey fgV;
    private DJIKey fgW;
    private WatermarkSettings fgX;
    private WatermarkDisplayContentSettings fgY;
    private String fgZ;
    private static final String fgy;
    private static final String fgz;
    private String fha;
    private String fhb;
    private String fhc;
    private String fhd;
    private String[] fhe;
    private boolean[] fhf;
    private boolean[] fhg;
    private LocationCoordinate3D fhh;
    private float fhi;
    private int fhj;
    private int fhk;
    private boolean mHidden;

    static {
    }

    public WatermarkWidget(Context context0) {
    }

    public WatermarkWidget(Context context0, AttributeSet attributeSet0) {
    }

    public WatermarkWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fhb = "N/A";
        this.fhc = "N/A";
        this.fhd = "N/A N/A";
        this.dyY = GPSSignalLevel.LEVEL_0;
        this.fhh = new LocationCoordinate3D(NaN, NaN, NaNf);
        this.fhi = NaNf;
        this.fhj = LengthUnit.METER.value();
        this.fhk = LonLatFormat.DECIMAL_DEGREE.value();
        this.mHidden = true;
        this.dwT = -1;
        this.eOc = false;
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.duy = ProductKey.create("ModelName");
        this.dyZ = FlightControllerKey.create("AircraftLocation");
        this.dJf = FlightControllerKey.create("GPSSignalLevel");
        this.fgW = FlightControllerKey.createRTKKey("RTKFusionTakeOffAltitude");
        this.dSV = ProductKey.create("Connection");
        this.fgV = FlightControllerKey.create("SerialNumber");
        this.dza = FlightControllerKey.createRTKKey("RTKFusionLocation");
        this.eNZ = FlightControllerKey.createRTKKey("RTKEnabled");
        this.fhf = new boolean[10];
        this.fhg = new boolean[5];
        this.fhe = new String[5];
    }

    private Boolean Illlllllllllllllllllll(Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkWidgetEvent events$WatermarkWidgetEvent0) {
    }

    private void asD() {
    }

    private void atD() {
    }

    private void bM(Boolean boolean0) throws Exception {
    }

    private void bhA() {
    }

    private void bhB() {
    }

    private void bhC() {
    }

    private void bhD() {
    }

    private void bhx() {
        if(this.cSR != null && !this.cSR.isDisposed()) {
            this.cSR.dispose();
        }
        this.cSR = Observable.interval(200L, TimeUnit.MILLISECONDS).map(new -..Lambda.WatermarkWidget.iso6az3nweCVMrGdDxz0wW7D8WI(this)).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.WatermarkWidget.9H770-8XJdWxLD3mqkMJlzfDmsI(this));
    }

    private void bhy() {
    }

    private Boolean bhz() {
    }

    public int getKeyIndex() {
    }

    private void hide() {
    }

    public void il(boolean z) {
        if(z) {
            this.show();
            return;
        }
        this.hide();
    }

    public static void lambda$5u-csdjnUbWdV_BinYUTm-LvpuE(WatermarkWidget watermarkWidget0, WatermarkWidgetEvent events$WatermarkWidgetEvent0) {
        watermarkWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$WatermarkWidgetEvent0);
    }

    public static void lambda$9H770-8XJdWxLD3mqkMJlzfDmsI(WatermarkWidget watermarkWidget0, Boolean boolean0) {
    }

    public static Boolean lambda$iso6az3nweCVMrGdDxz0wW7D8WI(WatermarkWidget watermarkWidget0, Long long0) {
        return watermarkWidget0.Illlllllllllllllllllll(long0);
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.TextView
    protected void onDraw(Canvas canvas0) {
    }

    public void setKeyIndex(int v) {
        if(this.dwT != v) {
            this.dwT = v;
            this.asD();
        }
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }

    private void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

