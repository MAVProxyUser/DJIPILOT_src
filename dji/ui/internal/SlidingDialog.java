package dji.ui.internal;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import dji.ui.base.BaseDialog;
import dji.ui.utils.DJIUnitUtil.UnitType;

public class SlidingDialog extends BaseDialog implements View.OnClickListener {
    class EditTextWatcher implements TextWatcher {
        private EditText editText;
        private int len;
        final SlidingDialog mxF;

        public EditTextWatcher(SlidingDialog slidingDialog0, EditText editText0, int v) {
        }

        @Override  // android.text.TextWatcher
        public void afterTextChanged(Editable editable0) {
        }

        @Override  // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }

        @Override  // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }
    }

    public interface OnEventListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface arg1, boolean arg2, int arg3);
    }

    public static final int TYPE_ERROR;
    public static final int TYPE_NONE;
    public static final int TYPE_NORMAL;
    private EditText editText;
    public static final int gqw;
    private TextView mrO;
    protected static UnitType msF;
    private int mwI;
    private SeekBar.OnSeekBarChangeListener mxA;
    private boolean mxB;
    private int mxC;
    private int mxD;
    private OnEventListener mxE;
    public static final int mxk;
    public static final int mxl;
    public static final int mxm;
    public static final int mxn;
    private ImageView mxo;
    private TextView mxp;
    private TextView mxq;
    private TextView mxr;
    private LinearLayout mxs;
    private TextView mxt;
    private RelativeLayout mxu;
    private TextView mxv;
    private SeekBar mxw;
    private TextView mxx;
    private TextView mxy;
    private ImageView mxz;

    static {
    }

    public SlidingDialog(Context context0) {
    }

    public SlidingDialog(Context context0, int v) {
        super(context0);
        this.mxo = null;
        this.mrO = null;
        this.mxp = null;
        this.mxq = null;
        this.mxr = null;
        this.mxs = null;
        this.editText = null;
        this.mxt = null;
        this.mxu = null;
        this.mxv = null;
        this.mxw = null;
        this.mxx = null;
        this.mxy = null;
        this.mxz = null;
        this.mxA = null;
        this.mxB = false;
        this.mxC = 0;
        this.mxD = 0;
        this.mxE = null;
        this.mwI = v;
        this.init();
    }

    public SlidingDialog BM(String s) {
    }

    public SlidingDialog BN(String s) {
        this.mxy.setText(s);
        this.mxy.setVisibility((TextUtils.isEmpty(s) ? 8 : 0));
        return this;
    }

    public SlidingDialog BO(String s) {
    }

    public SlidingDialog BP(String s) {
    }

    public SlidingDialog BQ(String s) {
    }

    public SlidingDialog BR(String s) {
        this.mxv.setText(s);
        return this;
    }

    public SlidingDialog Kkkkkkkkkkk(int v, String s) {
    }

    public SlidingDialog Kkkkkkkkkkkk(int v, String s) {
    }

    public SlidingDialog UA(int v) {
    }

    public SlidingDialog UB(int v) {
        this.mxw.setProgress(0);
        this.mxu.setVisibility(v);
        return this;
    }

    public SlidingDialog Us(int v) {
    }

    public SlidingDialog Ut(int v) {
    }

    public SlidingDialog Uv(int v) {
    }

    public SlidingDialog Uw(int v) {
    }

    public SlidingDialog Ux(int v) {
    }

    public SlidingDialog Uy(int v) {
    }

    public SlidingDialog Uz(int v) {
    }

    public SlidingDialog Wwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
        this.mxB = z;
        this.mxD = v;
        this.mxC = v1;
        return this;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingDialog slidingDialog0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingDialog slidingDialog0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingDialog slidingDialog0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingDialog slidingDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingDialog slidingDialog0) {
    }

    public SlidingDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnEventListener slidingDialog$OnEventListener0) {
    }

    private void aKm() {
        this.mxA = new SeekBar.OnSeekBarChangeListener() {
            final SlidingDialog mxF;

            {
                SlidingDialog.this = slidingDialog0;
                super();
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
                SlidingDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingDialog.this);
            }
        };
    }

    private void akK() {
    }

    public String dYG() {
        return this.editText.getText().toString();
    }

    private void dYH() {
    }

    private void dYI() {
        if(this.mxE != null) {
            this.akK();
            this.mxE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0);
        }
    }

    private void dYJ() {
    }

    public void dYK() {
    }

    public SlidingDialog ds(int v, int v1) {
    }

    public SlidingDialog dw(float f) {
    }

    private void init() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    public static void setWidgetUnitType(UnitType dJIUnitUtil$UnitType0) {
    }

    @Override  // android.app.Dialog
    public void show() {
    }

    private void wk(boolean z) {
    }
}

