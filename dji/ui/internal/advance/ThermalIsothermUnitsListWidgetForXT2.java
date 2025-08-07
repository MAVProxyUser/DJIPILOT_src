package dji.ui.internal.advance;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.functions.Func1;
import dji.ui.base.ListViewWidget;

public class ThermalIsothermUnitsListWidgetForXT2 extends ListViewWidget {
    private static final String TAG;
    protected DJIKey mCJ;
    protected DJIKey mCK;
    protected DJIKey mCL;
    protected DJIKey mCM;
    private ThermalIsothermUnit mCP;
    protected int mCQ;
    protected int mCR;
    protected int mCS;
    private int[] mDD;
    private int mDF;
    private boolean mDG;
    private boolean mDH;
    private boolean mDI;
    private Handler mHandler;

    static {
    }

    public ThermalIsothermUnitsListWidgetForXT2(Context context0) {
    }

    public ThermalIsothermUnitsListWidgetForXT2(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ThermalIsothermUnitsListWidgetForXT2(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.4 implements SetCallback {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.4(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("ThermalIsothermUnitsListWidgetForXT2", "set unit successful", new Object[0]);
            }
        }


        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5 implements SetCallback {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;
            final KeyManager mDL;
            final ThermalIsothermUnit mDM;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5(KeyManager keyManager0, ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0) {
                ThermalIsothermUnitsListWidgetForXT2.this = thermalIsothermUnitsListWidgetForXT20;
                this.mDL = keyManager0;
                this.mDM = settingsDefinitions$ThermalIsothermUnit0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {

                class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5.1 implements SetCallback {
                    final dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5 mDN;

                    dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5.1(dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5 thermalIsothermUnitsListWidgetForXT2$50) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {

                        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5.1.1 implements Runnable {
                            final dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5.1 mDO;

                            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5.1.1() {
                                dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.5.1.this = thermalIsothermUnitsListWidgetForXT2$5$10;
                                super();
                            }

                            @Override
                            public void run() {
                            }
                        }

                    }
                }

            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.9 implements Func1 {
            final DJIKey cNT;
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.9(DJIKey dJIKey0) {
                ThermalIsothermUnitsListWidgetForXT2.this = thermalIsothermUnitsListWidgetForXT20;
                this.cNT = dJIKey0;
                super();
            }

            public Boolean ai(Throwable throwable0) {
                DJILog.e("ThermalIsothermUnitsListWidgetForXT2", this.cNT.toString() + " " + throwable0.getMessage(), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.ai(((Throwable)object0));
            }
        }


        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.10 implements OnSubscribe {
            final DJIKey cNT;
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;
            final Object val$value;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.10(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20, DJIKey dJIKey0, Object object0) {
            }

            public void call(Subscriber subscriber0) {

                class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.10.1 implements SetCallback {
                    final dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.10 mDK;
                    final Subscriber val$subscriber;

                    dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.10.1(dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.10 thermalIsothermUnitsListWidgetForXT2$100, Subscriber subscriber0) {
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
        super.Wwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0);
        if(dJIKey0.equals(this.mCJ)) {
            this.mtw.onItemClick(this.mCP.value());
        }
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20) {
        return thermalIsothermUnitsListWidgetForXT20.mHandler;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, SetCallback setCallback0) {

        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.6 implements Func1 {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;
            final int mDP;
            final int mDQ;
            final int mDR;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.6(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20, int v, int v1, int v2) {
            }

            public Boolean Wwwwwwwwwwwwwwww(DJIKey dJIKey0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        }


        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.8 implements Func1 {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;
            final int mDP;
            final int mDQ;
            final int mDR;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.8(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20, int v, int v1, int v2) {
            }

            public Observable Wwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
                return this.Wwwwwwwwwwwwwwwwww(((DJIKey)object0));
            }
        }


        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.7 implements Action1 {
            final int guc;
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;
            final int mDP;
            final int mDQ;
            final int mDR;
            final SetCallback mDS;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.7(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20, int v, int v1, int v2, int v3, SetCallback setCallback0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {

                class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.7.1 implements Runnable {
                    final dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.7 mDT;

                    dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.7.1(dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.7 thermalIsothermUnitsListWidgetForXT2$70) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20, int v, int v1, int v2, int v3, SetCallback setCallback0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    // String Decryptor: 3 succeeded, 0 failed
    static String access$000() {
        return "ThermalIsothermUnitsListWidgetForXT2";
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dZH() {

        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.1 implements Action1 {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.1() {
                ThermalIsothermUnitsListWidgetForXT2.this = thermalIsothermUnitsListWidgetForXT20;
                super();
            }

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.2 implements Action1 {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.2(ThermalIsothermUnitsListWidgetForXT2 thermalIsothermUnitsListWidgetForXT20) {
            }

            public void call(Boolean boolean0) {
                DJILog.e("ThermalIsothermUnitsListWidgetForXT2", "resend middle key " + boolean0, new Object[0]);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Boolean)object0));
            }
        }


        class dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.3 implements Action1 {
            final ThermalIsothermUnitsListWidgetForXT2 mDJ;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidgetForXT2.3() {
                ThermalIsothermUnitsListWidgetForXT2.this = thermalIsothermUnitsListWidgetForXT20;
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
    }
}

