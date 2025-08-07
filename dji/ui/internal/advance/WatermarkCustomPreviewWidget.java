package dji.ui.internal.advance;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import dji.common.camera.WatermarkDisplayContentSettings;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.keysdk.DJIKey;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.functions.Function;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.base.OldFrameLayoutWidget;
import dji.ui.internal.Events.WatermarkCustomPreviewWidgetEvent;
import dji.ui.utils.DJIUnitUtil;
import dji.ui.utils.UILibSharedPreferences;
import java.text.SimpleDateFormat;

public class WatermarkCustomPreviewWidget extends OldFrameLayoutWidget {
    private static final String MANUFACTURER;
    private static final String TAG;
    private LocationCoordinate3D aircraftLocation;
    private static SimpleDateFormat cOd;
    private String eGc;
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
    private static final String fgz;
    private GPSSignalLevel gpsSignalLevel;
    private DJIKey gpz;
    private Disposable jKK;
    private static final int mEW;
    private static final int mEX;
    private DJIKey mEZ;
    private DJIKey mFa;
    private WatermarkDisplayContentSettings mFb;
    private String mFc;
    private boolean[] mFd;
    private boolean[] mFe;
    private int mFf;
    private int mFg;
    private int mFh;
    private DJIKey mFn;
    private DJIKey mFo;
    private DJIKey mFp;
    private DJIKey mFq;
    private String mFr;
    private String mFs;
    private String mFt;
    private String mFu;
    private String[] mFv;
    private TextView mFw;
    protected CompositeSubscription subscription;
    private float takeOffAltitude;

    static {
    }

    public WatermarkCustomPreviewWidget(Context context0) {
    }

    public WatermarkCustomPreviewWidget(Context context0, AttributeSet attributeSet0) {
    }

    public WatermarkCustomPreviewWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomPreviewWidget watermarkCustomPreviewWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomPreviewWidget watermarkCustomPreviewWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomPreviewWidget watermarkCustomPreviewWidget0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void atD() {
        this.mFg = DJIUnitUtil.Vq(UILibSharedPreferences.do(this.context));
        this.mFf = DJIUnitUtil.Illllllllllll(this.context, UILibSharedPreferences.dp(this.context));
    }

    private void bhA() {
    }

    private void bhC() {
    }

    private void bhD() {
    }

    private Boolean bhz() {
    }

    private void dZV() {
    }

    private void dZW() {

        class dji.ui.internal.advance.WatermarkCustomPreviewWidget.2 implements Consumer {
            final WatermarkCustomPreviewWidget mFx;

            dji.ui.internal.advance.WatermarkCustomPreviewWidget.2(WatermarkCustomPreviewWidget watermarkCustomPreviewWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.ui.internal.advance.WatermarkCustomPreviewWidget.3 implements Function {
            final WatermarkCustomPreviewWidget mFx;

            dji.ui.internal.advance.WatermarkCustomPreviewWidget.3(WatermarkCustomPreviewWidget watermarkCustomPreviewWidget0) {
            }

            public Boolean QQOOOOOO(Long long0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void dZX() {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < 5; ++v) {
            if(this.mFd[v]) {
                if(!TextUtils.isEmpty(stringBuilder0)) {
                    if(v == 1) {
                        stringBuilder0.append(' ');
                    }
                    else {
                        stringBuilder0.append('\n');
                    }
                }
                stringBuilder0.append(this.mFv[v]);
            }
        }
        this.mFw.setText(stringBuilder0.toString());
    }

    private void dZY() {
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.internal.advance.WatermarkCustomPreviewWidget.1 implements Action1 {
            final WatermarkCustomPreviewWidget mFx;

            dji.ui.internal.advance.WatermarkCustomPreviewWidget.1(WatermarkCustomPreviewWidget watermarkCustomPreviewWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WatermarkCustomPreviewWidgetEvent events$WatermarkCustomPreviewWidgetEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onDetachedFromWindow() {
    }

    class dji.ui.internal.advance.WatermarkCustomPreviewWidget.4 {
        static final int[] mFy;

        static {
        }
    }

}

