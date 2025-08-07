package com.dji.industry.pilot.view;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.utils.AndUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

public class FlatLandingDialog extends BaseDialog {
    static class FlatLandingHandler extends Handler {
        WeakReference gHz;

        FlatLandingHandler(FlatLandingDialog flatLandingDialog0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    public interface onLandingClickListener {
        void aut();

        void auu();
    }

    private final String TAG;
    private View bOP;
    private Disposable csu;
    private int fgb;
    private int gHt;
    private onLandingClickListener gHu;
    private boolean gHv;
    private FlatLandingHandler gHw;
    private static final int gHx;
    private static final int gHy;
    TextView mContentTv;
    private Context mContext;
    TextView mLeftBtn;
    TextView mRightBtn;
    ImageView mTitleImg;
    TextView mTitleTv;

    public FlatLandingDialog(Context context0) {
        super(context0, 0x7F120100);  // style:NoTitleDialog
        this.TAG = "FlatLandingDialog";
        this.fgb = 5;
        this.gHt = 0;
        this.gHv = true;
        this.mContext = context0;
        this.initView();
    }

    public FlatLandingDialog(Context context0, int v) {
    }

    private void E(View view0) {
    }

    private void O000000(Long long0) throws Exception {
    }

    private void W(Throwable throwable0) throws Exception {
        LogUtil.e("FlatLandingDialog", "show error:" + throwable0.getMessage());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onLandingClickListener flatLandingDialog$onLandingClickListener0) {
    }

    private void bF(View view0) {
    }

    private void initView() {
        this.bOP = this.findViewById(0x7F0D00D3);  // layout:dialog_flat_landing
        this.bOP = LayoutInflater.from(this.mContext).inflate(0x7F0D00D3, null);  // layout:dialog_flat_landing
        ButterKnife.bind(this, this.bOP);
        int v = 0;
        this.gHv = this.fgb <= 0;
        this.mLeftBtn.setOnClickListener(new -..Lambda.FlatLandingDialog.93nv3x4VL_7h0SJHYxS-0X8FXGU(this));
        this.mRightBtn.setOnClickListener(new -..Lambda.FlatLandingDialog.bTDq-owq7CT9ZZKwNjkTCAYtQKw(this));
        this.mq((this.fgb <= 0 ? "" : AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111076, new Object[]{((int)this.fgb)})));  // string:landing_check_dlg_confirm "Confirm (%d)"
        this.mLeftBtn.setTextColor(AndUtil.jb((this.fgb <= 0 ? 0x7F0600B7 : 0x7F0600B6)));  // color:dialog_btn_gray
        TextView textView0 = this.mLeftBtn;
        if(this.fgb <= 0) {
            v = 0x7F0807EA;  // drawable:selector_blue_rect_mask
        }
        textView0.setBackgroundResource(v);
        this.mr("");
        this.gHw = new FlatLandingHandler(this);
    }

    public static void lambda$93nv3x4VL_7h0SJHYxS-0X8FXGU(FlatLandingDialog flatLandingDialog0, View view0) {
    }

    public static void lambda$Er9_47YUdMpWvuMFsYuXyEEf91s(FlatLandingDialog flatLandingDialog0, Throwable throwable0) {
    }

    public static void lambda$bTDq-owq7CT9ZZKwNjkTCAYtQKw(FlatLandingDialog flatLandingDialog0, View view0) {
        flatLandingDialog0.bF(view0);
    }

    public static void lambda$d46UB0iYpH36ZZ3cFQXGw6HcR30(FlatLandingDialog flatLandingDialog0, Long long0) {
    }

    public void mq(String s) {
        this.mLeftBtn.setText(s);
    }

    public void mr(String s) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    public void setContent(String s) {
        this.mContentTv.setText(s);
    }

    public void setTitle(String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
        super.show();
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        this.csu = null;
        if(this.fgb > 0) {
            this.gHt = 0;
            this.gHv = false;
            this.csu = Observable.interval(1L, TimeUnit.SECONDS, Schedulers.ekL()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FlatLandingDialog.d46UB0iYpH36ZZ3cFQXGw6HcR30(this), new -..Lambda.FlatLandingDialog.Er9_47YUdMpWvuMFsYuXyEEf91s(this));
        }
    }
}

