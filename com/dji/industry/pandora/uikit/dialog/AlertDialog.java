package com.dji.industry.pandora.uikit.dialog;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.dji.industry.pandora.R.id;
import com.dji.industry.pandora.uikit.widget.EditText;
import java.util.Map;

public class AlertDialog extends BaseDialog implements View.OnClickListener {
    public static class Builder {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class ColorStyle extends Enum {
            public static final enum ColorStyle DANGER;
            public static final enum ColorStyle NORMAL;
            public static final enum ColorStyle PRIMARY;
            private static final ColorStyle[] cfY;

            static {
            }

            private ColorStyle(String s, int v) {
            }

            public static ColorStyle valueOf(String s) {
            }

            public static ColorStyle[] values() {
            }
        }

        protected String bJT;
        protected int cfH;
        protected int cfI;
        protected int cfJ;
        protected Map cfK;
        protected int cfL;
        protected int cfM;
        protected boolean cfN;
        protected SingleButtonCallback cfO;
        protected SingleButtonCallback cfP;
        protected String cfQ;
        protected int cfR;
        protected String cfS;
        protected int cfT;
        protected String cfU;
        protected String cfV;
        protected int cfW;
        protected InputCallback cfX;
        protected View dK;
        protected boolean mCancelable;
        protected Context mContext;
        protected String mTitle;
        protected int mWidth;

        public Builder(Context context0) {
        }

        public AlertDialog QA() {
        }

        public Builder V(boolean z) {
        }

        public Builder W(boolean z) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStyle alertDialog$Builder$ColorStyle0) {
            this.cfT = (int)(((Integer)this.cfK.get(alertDialog$Builder$ColorStyle0)));
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStyle alertDialog$Builder$ColorStyle0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStyle alertDialog$Builder$ColorStyle0) {
            this.cfM = (int)(((Integer)this.cfK.get(alertDialog$Builder$ColorStyle0)));
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback alertDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, InputCallback alertDialog$InputCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStyle alertDialog$Builder$ColorStyle0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleButtonCallback alertDialog$SingleButtonCallback0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, InputCallback alertDialog$InputCallback0) {
        }

        public Builder cT(String s) {
        }

        public Builder cU(String s) {
            this.bJT = s;
            return this;
        }

        public Builder cV(String s) {
            this.cfQ = s;
            return this;
        }

        public Builder cW(String s) {
        }

        public Builder fD(int v) {
        }

        public Builder fE(int v) {
        }

        public Builder fF(int v) {
        }

        public Builder fG(int v) {
        }

        public Builder fH(int v) {
            this.cfM = v;
            return this;
        }

        public Builder fI(int v) {
        }

        public Builder fJ(int v) {
        }

        public Builder fK(int v) {
        }

        public Builder fL(int v) {
        }

        public Builder fM(int v) {
        }

        public Builder fN(int v) {
            this.cfT = v;
            return this;
        }

        public Builder fO(int v) {
        }

        public Builder fP(int v) {
        }

        public Builder fQ(int v) {
        }

        public Builder y(View view0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DialogAction extends Enum {
        public static final enum DialogAction NEGATIVE;
        public static final enum DialogAction POSITIVE;
        private static final DialogAction[] cfZ;

        static {
        }

        private DialogAction(String s, int v) {
        }

        public static DialogAction valueOf(String s) {
        }

        public static DialogAction[] values() {
        }
    }

    public interface InputCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog arg1, CharSequence arg2);
    }

    public interface SingleButtonCallback {
        void onClick(AlertDialog arg1, DialogAction arg2);
    }

    protected final Builder cfA;
    private TextView cfB;
    private TextView cfC;
    private TextView cfD;
    private View cfE;
    private TextView cfF;
    private EditText mEditText;
    private TextView mTitleView;
    private View mView;

    public AlertDialog(Builder alertDialog$Builder0) {
    }

    private void EA() {
    }

    protected void EC() {
    }

    protected void Qy() {
        this.cfC = (TextView)this.mView.findViewById(id.pilot_dialog_button_positive_btn);
        this.cfD = (TextView)this.mView.findViewById(id.pilot_dialog_button_negative_btn);
        this.cfE = this.mView.findViewById(id.pilot_dialog_button_divider);
        this.cfC.setTag(DialogAction.POSITIVE);
        this.cfC.setOnClickListener(this);
        this.cfD.setTag(DialogAction.NEGATIVE);
        this.cfD.setOnClickListener(this);
        this.cfD.setVisibility((this.cfA.cfS == null ? 8 : 0));
        if(this.cfC.getVisibility() == 8 || this.cfD.getVisibility() == 8) {
            this.cfE.setVisibility(8);
        }
        if(this.cfA.cfS != null) {
            this.cfD.setText(this.cfA.cfS);
            this.cfD.setTextColor(this.cfA.cfT);
        }
        if(this.cfA.cfQ != null) {
            this.cfC.setText(this.cfA.cfQ);
            this.cfC.setTextColor(this.cfA.cfR);
        }
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    protected void Qz() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder alertDialog$Builder0) {
    }

    public void cS(String s) {
        EditText editText0 = this.mEditText;
        if(editText0 != null) {
            editText0.setErrorState(true);
        }
        TextView textView0 = this.cfF;
        if(textView0 != null) {
            textView0.setText(s);
            this.cfF.setVisibility(0);
        }
    }

    public void clearError() {
        EditText editText0 = this.mEditText;
        if(editText0 != null) {
            editText0.setErrorState(false);
        }
        TextView textView0 = this.cfF;
        if(textView0 != null) {
            textView0.setText("");
            this.cfF.setVisibility(8);
        }
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
        this.EA();
        super.dismiss();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    class com.dji.industry.pandora.uikit.dialog.AlertDialog.1 {
        static final int[] cfG;

        static {
        }
    }

}

