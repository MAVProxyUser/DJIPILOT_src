package com.dji.industry.pilot.manualflight;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;

public class SlidingConfirmDialog extends BaseDialog {
    public static class Builder {
        private String content;
        private Context context;
        private String eMu;
        private OnSlidingConfirmChangeListener eVz;
        private String title;

        public Builder(Context context0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSlidingConfirmChangeListener slidingConfirmDialog$OnSlidingConfirmChangeListener0) {
        }

        public SlidingConfirmDialog bcj() {
            SlidingConfirmDialog slidingConfirmDialog0 = new SlidingConfirmDialog(this.context);
            if(!TextUtils.isEmpty(this.title)) {
                slidingConfirmDialog0.mTitleTv.setText(this.title);
            }
            if(!TextUtils.isEmpty(this.content)) {
                slidingConfirmDialog0.mContentTv.setText(this.content);
            }
            if(!TextUtils.isEmpty(this.eMu)) {
                slidingConfirmDialog0.mCancelTv.setText(this.eMu);
            }
            OnSlidingConfirmChangeListener slidingConfirmDialog$OnSlidingConfirmChangeListener0 = this.eVz;
            if(slidingConfirmDialog$OnSlidingConfirmChangeListener0 != null) {
                slidingConfirmDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(slidingConfirmDialog$OnSlidingConfirmChangeListener0);
            }
            return slidingConfirmDialog0;
        }

        public Builder jo(String s) {
        }

        public Builder jp(String s) {
        }

        public Builder jq(String s) {
        }
    }

    public interface OnSlidingConfirmChangeListener {
        void dq(boolean arg1);

        void onCancelClicked();
    }

    protected View dtP;
    private OnSlidingConfirmChangeListener eVx;
    protected TextView mCancelTv;
    protected TextView mContentTv;
    protected View mDivider;
    protected SeekBar mSlidingSeekBar;
    protected TextView mTitleTv;

    public SlidingConfirmDialog(Context context0) {
    }

    public SlidingConfirmDialog(Context context0, int v) {
        super(context0, v);
        this.initialize(context0);
    }

    protected SlidingConfirmDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    public void Cccccccccc(float f) {
    }

    static OnSlidingConfirmChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingConfirmDialog slidingConfirmDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SlidingConfirmDialog slidingConfirmDialog0) {
        slidingConfirmDialog0.bci();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSlidingConfirmChangeListener slidingConfirmDialog$OnSlidingConfirmChangeListener0) {
        this.eVx = slidingConfirmDialog$OnSlidingConfirmChangeListener0;
    }

    private void bci() {
    }

    private void hv(boolean z) {
        OnSlidingConfirmChangeListener slidingConfirmDialog$OnSlidingConfirmChangeListener0 = this.eVx;
        if(slidingConfirmDialog$OnSlidingConfirmChangeListener0 != null) {
            slidingConfirmDialog$OnSlidingConfirmChangeListener0.dq(z);
        }
    }

    private void initView() {
        if(this.getWindow() != null) {
            WindowManager.LayoutParams windowManager$LayoutParams0 = this.getWindow().getAttributes();
            windowManager$LayoutParams0.y = 0;
            windowManager$LayoutParams0.width = -1;
            windowManager$LayoutParams0.height = -1;
            windowManager$LayoutParams0.flags &= -3;
            windowManager$LayoutParams0.gravity = 17;
            windowManager$LayoutParams0.dimAmount = 0.0f;
            this.getWindow().setAttributes(windowManager$LayoutParams0);
            this.getWindow().setWindowAnimations(0x7F120277);  // style:dialogWindowAnim
            this.setCancelable(false);
            this.setCanceledOnTouchOutside(true);
            this.mSlidingSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                final SlidingConfirmDialog eVy;

                @Override  // android.widget.SeekBar$OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
                }

                @Override  // android.widget.SeekBar$OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar0) {
                }

                @Override  // android.widget.SeekBar$OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar0) {
                }
            });
            this.mCancelTv.setOnClickListener(new View.OnClickListener() {
                final SlidingConfirmDialog eVy;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            });
        }
    }

    private void initialize(Context context0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

