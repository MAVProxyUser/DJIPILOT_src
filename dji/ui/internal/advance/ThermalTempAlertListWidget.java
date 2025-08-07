package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import dji.common.bus.UXSDKEventBus;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.Events.TempAlertEvent;
import dji.ui.internal.Events.TemperatureUnitChangedEvent;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.utils.DJIUnitUtil;
import dji.ui.utils.UILibSharedPreferences;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class ThermalTempAlertListWidget extends ListViewWidget {
    private static final String TAG;
    private DecimalFormat dzj;
    private static final ItemProperty[] mBJ;
    private ItemProperty[] mBO;
    protected int mCT;
    private DecimalFormatSymbols mEA;
    public static final int mEB;
    public static final int mEC;
    public static float mED;
    public static float mEE;
    private static final int mEF;
    private static final int mEG;
    private static final int mEH;
    protected int mEI;
    protected CompositeSubscription subscription;

    static {
    }

    public ThermalTempAlertListWidget(Context context0) {
    }

    public ThermalTempAlertListWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ThermalTempAlertListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {

        class dji.ui.internal.advance.ThermalTempAlertListWidget.4 implements Runnable {
            final ThermalTempAlertListWidget mEJ;

            dji.ui.internal.advance.ThermalTempAlertListWidget.4(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
        if(v == v1) {
            return this.dz(f);
        }
        switch(v) {
            case 0: {
                return v1 == 1 ? this.dz(DJIUnitUtil.aa(f)) : this.dz(DJIUnitUtil.dG(f));
            }
            case 2: {
                return v1 == 1 ? this.dz(f + 273.149994f) : this.dz(DJIUnitUtil.dH(f));
            }
            default: {
                return v1 == 0 ? this.dz(DJIUnitUtil.ab(f)) : this.dz(f - 273.149994f);
            }
        }
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
        return thermalTempAlertListWidget0.mtw;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalTempAlertListWidget thermalTempAlertListWidget0, int v, int v1, float f) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
        return thermalTempAlertListWidget0.mtw;
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, KeyEvent keyEvent0) {
        float f;
        if((view0 instanceof EditText)) {
            EditText editText0 = (EditText)view0;
            if(v1 == 6) {
                try {
                    f = this.dz(Float.parseFloat(editText0.getText().toString()));
                    if(((f > ThermalTempAlertListWidget.mED)) || ((f < ThermalTempAlertListWidget.mEE))) {
                        f = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCT, 1, UILibSharedPreferences.dm(this.getContext()));
                        editText0.setText(String.valueOf(f));
                    }
                }
                catch(Exception unused_ex) {
                    f = ThermalTempAlertListWidget.mED;
                    editText0.setText(String.valueOf(f));
                }
                float f1 = this.dA(f);
                UILibSharedPreferences.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), f1);
                UXSDKEventBus.getInstance().post(new TempAlertEvent(UILibSharedPreferences.dl(this.getContext()), f1));
                ((InputMethodManager)this.getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
                this.mtw.TZ(1).setValue(String.valueOf(this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCT, 1, UILibSharedPreferences.dm(this.getContext()))));
                this.post(new Runnable() {
                    final ThermalTempAlertListWidget mEJ;

                    @Override
                    public void run() {
                    }
                });
                return true;
            }
        }
        return false;
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    protected void bBJ() {

        class dji.ui.internal.advance.ThermalTempAlertListWidget.5 implements Runnable {
            final ThermalTempAlertListWidget mEJ;

            dji.ui.internal.advance.ThermalTempAlertListWidget.5(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private float dA(float f) {
        int v = this.mCT;
        if(v == 0) {
            f = DJIUnitUtil.ab(f);
        }
        else if(v == 2) {
            f -= 273.149994f;
        }
        int v1 = ThermalTempAlertListWidget.mEB;
        if((f > ((float)v1))) {
            return (float)v1;
        }
        return f < 0.0f ? 0.0f : f;
    }

    protected void dZx() {
    }

    private float dz(float f) {
    }

    protected static int getMaxTempCelsius() {
    }

    protected String getUnitStr() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mEA = new DecimalFormatSymbols();
        this.dzj = new DecimalFormat("##.0", new DecimalFormatSymbols(Locale.US));
        this.mEA.setDecimalSeparator('.');
        this.dzj.setDecimalFormatSymbols(this.mEA);
        this.mCT = UILibSharedPreferences.dn(context0);
        ThermalTempAlertListWidget.mED = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCT, 1, ((float)ThermalTempAlertListWidget.mEB));
        ThermalTempAlertListWidget.mEE = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCT, 1, 0.0f);
        this.mEI = this.mCT;
        this.mBO = ThermalTempAlertListWidget.mBJ;
        this.bBJ();
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.internal.advance.ThermalTempAlertListWidget.1 implements Action1 {
            final ThermalTempAlertListWidget mEJ;

            dji.ui.internal.advance.ThermalTempAlertListWidget.1(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnitChangedEvent events$TemperatureUnitChangedEvent0) {
                this.mEJ.mCT = UILibSharedPreferences.dn(this.mEJ.getContext());
                if(this.mEJ.mCT == 1) {
                    ThermalTempAlertListWidget.mED = (float)ThermalTempAlertListWidget.mEB;
                    ThermalTempAlertListWidget.mEE = 0.0f;
                }
                else {
                    ThermalTempAlertListWidget.mED = ThermalTempAlertListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mEJ, this.mEJ.mCT, this.mEJ.mEI, ThermalTempAlertListWidget.mED);
                    ThermalTempAlertListWidget.mEE = ThermalTempAlertListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mEJ, this.mEJ.mCT, this.mEJ.mEI, ThermalTempAlertListWidget.mEE);
                }
                this.mEJ.Wwwwwwwwwwwwwwwwwwwwwwwww(null);
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }


        class dji.ui.internal.advance.ThermalTempAlertListWidget.2 implements Action1 {
            final ThermalTempAlertListWidget mEJ;

            dji.ui.internal.advance.ThermalTempAlertListWidget.2(ThermalTempAlertListWidget thermalTempAlertListWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempAlertEvent events$TempAlertEvent0) {

                class dji.ui.internal.advance.ThermalTempAlertListWidget.2.1 implements Runnable {
                    final dji.ui.internal.advance.ThermalTempAlertListWidget.2 mEK;

                    dji.ui.internal.advance.ThermalTempAlertListWidget.2.1(dji.ui.internal.advance.ThermalTempAlertListWidget.2 thermalTempAlertListWidget$20) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void onDetachedFromWindow() {
        if(this.subscription != null && !this.subscription.isUnsubscribed()) {
            this.subscription.unsubscribe();
        }
        super.onDetachedFromWindow();
    }
}

