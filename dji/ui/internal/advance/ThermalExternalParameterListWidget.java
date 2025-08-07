package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.sdk.camera.Camera;
import dji.ui.adapter.RecyclerAdapter.OnEditTextFocusListener;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.model.ListItem.ItemProperty;
import java.text.DecimalFormat;

public class ThermalExternalParameterListWidget extends ListViewWidget implements OnEditTextFocusListener {
    private static final String TAG;
    protected Camera camera;
    protected DecimalFormat iFW;
    private static final int mBA;
    private static final int mBB;
    private static final int mBC;
    private static final int mBD;
    private static final int mBE;
    private static final int mBF;
    private static final int mBG;
    private static final int mBH;
    private static final int mBI;
    private static final ItemProperty[] mBJ;
    private String[] mBK;
    private String[] mBL;
    private static final float[] mBM;
    private static final float[] mBN;
    private ItemProperty[] mBO;
    protected DJIKey mBP;
    protected DJIKey mBQ;
    protected DJIKey mBR;
    protected DJIKey mBS;
    protected DJIKey mBT;
    protected DJIKey mBU;
    protected DJIKey mBV;
    protected DJIKey mBW;
    protected DJIKey mBX;
    protected ThermalCustomExternalSceneSettingsProfile mBY;
    protected float mBZ;
    protected float mCa;
    protected float mCb;
    protected float mCc;
    protected float mCd;
    protected float mCe;
    protected float mCf;
    protected float mCg;

    static {
    }

    public ThermalExternalParameterListWidget(Context context0) {
    }

    public ThermalExternalParameterListWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ThermalExternalParameterListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Illlllllllll(String s, int v) {
    }

    private void Illllllllllll(String s, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    protected void Wwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwww(dJIKey0);
        if(dJIKey0.equals(this.mBQ)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mBZ, 1);
            return;
        }
        if(dJIKey0.equals(this.mBR)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCa, 2);
            return;
        }
        if(dJIKey0.equals(this.mBS)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCb, 3);
            return;
        }
        if(dJIKey0.equals(this.mBT)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCc, 4);
            return;
        }
        if(dJIKey0.equals(this.mBU)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCd, 6);
            return;
        }
        if(dJIKey0.equals(this.mBV)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCe, 5);
            return;
        }
        if(dJIKey0.equals(this.mBW)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCf, 7);
            return;
        }
        if(dJIKey0.equals(this.mBX)) {
            this.Wwwwwwwwwwwwwwwwwww(this.mCg, 8);
            return;
        }
        if(dJIKey0.equals(this.mBP)) {
            this.mtw.TZ(0).setSelectedIndex(this.mBY.value());
            this.mtw.notifyItemChanged(0);
        }
    }

    @Override  // dji.ui.adapter.RecyclerAdapter$OnEditTextFocusListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, float f) {
        KeyManager keyManager0 = KeyManager.getInstance();
        if(keyManager0 == null) {
            return;
        }
        keyManager0.setValue(dJIKey0, Float.valueOf(f), new SetCallback(dJIKey0) {
            final DJIKey cNT;
            final ThermalExternalParameterListWidget mCh;

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        });
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalExternalParameterListWidget thermalExternalParameterListWidget0) {
    }

    static RecyclerAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalExternalParameterListWidget thermalExternalParameterListWidget0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0) {

        class dji.ui.internal.advance.ThermalExternalParameterListWidget.2 implements SetCallback {
            final ThermalExternalParameterListWidget mCh;
            final ThermalCustomExternalSceneSettingsProfile mCi;

            dji.ui.internal.advance.ThermalExternalParameterListWidget.2(ThermalExternalParameterListWidget thermalExternalParameterListWidget0, ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, KeyEvent keyEvent0) {
        float f;
        if(((view0 instanceof EditText)) && v1 == 6) {
            String s = ((EditText)view0).getText().toString();
            if(this.Illlllllllll(s, v)) {
                try {
                    f = (float)Float.valueOf(s);
                }
                catch(Exception unused_ex) {
                    ((EditText)view0).setText(this.iFW.format(0.0));
                    this.Illllllllllll(s, v);
                    ((InputMethodManager)this.getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
                    return true;
                }
                ((EditText)view0).setText(this.iFW.format(((double)f)));
            }
            this.Illllllllllll(s, v);
            ((InputMethodManager)this.getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
        }
        return true;
    }

    static String access$000() {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    protected void bBJ() {
    }

    protected void dZx() {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void destroy() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

