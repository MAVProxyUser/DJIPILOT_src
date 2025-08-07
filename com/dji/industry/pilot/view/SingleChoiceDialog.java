package com.dji.industry.pilot.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class SingleChoiceDialog extends BaseDialog implements View.OnClickListener {
    public static class Builder {
        String bJT;
        String cfQ;
        String cfS;
        String[] gJm;
        int gJn;
        OnDialogButtonClickListener gJo;
        Context mContext;
        String mTitle;

        public Builder(Context context0) {
        }

        public Builder Wwwwwwwwwwwwwwwwww(String[] arr_s) {
            this.gJm = arr_s;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDialogButtonClickListener singleChoiceDialog$OnDialogButtonClickListener0) {
        }

        public Dialog bPN() {
            return new SingleChoiceDialog(this);
        }

        public Builder ms(String s) {
        }

        public Builder mt(String s) {
        }

        public Builder mu(String s) {
            this.cfQ = s;
            return this;
        }

        public Builder mv(String s) {
        }

        public Builder xK(int v) {
            this.gJn = v;
            return this;
        }

        public Builder xL(int v) {
        }

        public Builder xM(int v) {
        }

        public Builder xN(int v) {
        }

        public Builder xO(int v) {
        }

        public Builder xP(int v) {
            return this.mv(this.mContext.getString(v));
        }
    }

    public interface OnDialogButtonClickListener {
        void amk();

        void lF(int arg1);
    }

    private final Builder gJl;
    RadioGroup mRadioGroup;
    TextView mTvContent;
    TextView mTvNegative;
    TextView mTvPositive;
    TextView mTvTitle;

    public SingleChoiceDialog(Builder singleChoiceDialog$Builder0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    private void initView() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }
}

