package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.util.DJIParamMinMaxCapability;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.publics.widget.DJIVSeekBar.OnVSBChangeListener;
import dji.publics.widget.DJIVSeekBar;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class XT2MsxOffsetWidget extends FrameLayout implements SeekBar.OnSeekBarChangeListener, KeyView, OnVSBChangeListener {
    private KeyPresenter drg;
    private int dwT;
    private DJIKey ftH;
    private DJIKey ftI;
    private DJIKey ftJ;
    private DJIKey ftK;
    private DJIKey ftL;
    private DJIKey ftM;
    private DJIKey ftN;
    private int ftO;
    private int ftP;
    private static final int ftQ;
    private static final int ftR;
    private int ftS;
    private int ftT;
    private DisplayMode ftU;
    private PIPPosition ftV;
    private int ftW;
    private boolean ftX;
    private boolean ftY;
    private List ftZ;
    private List fua;
    private boolean fub;
    private boolean fuc;
    private static final int fud;
    private DJIParamMinMaxCapability fue;
    private DJIParamMinMaxCapability fuf;
    private View.OnTouchListener fug;
    private CompositeDisposable mCompositeDisposable;
    ImageView mExitModeIv;
    private Handler mHandler;
    ImageView mHorizontalMinusBtn;
    ImageView mHorizontalPlusBtn;
    SeekBar mHorizontalSeekBar;
    TextView mHorizontalTv;
    LinearLayout mOffsetHorizontalView;
    ImageView mVerticalMinusBtn;
    ImageView mVerticalPlusBtn;
    DJIVSeekBar mVerticalSeekBar;
    TextView mVerticalTv;

    public XT2MsxOffsetWidget(Context context0) {
    }

    public XT2MsxOffsetWidget(Context context0, AttributeSet attributeSet0) {
    }

    public XT2MsxOffsetWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public XT2MsxOffsetWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void OO000000000(Context context0) {
        XT2MsxOffsetWidget.inflate(context0, 0x7F0D0404, this);  // layout:widget_xt2_msx_offset
        ButterKnife.bind(this);
        this.mHorizontalSeekBar.setOnSeekBarChangeListener(this);
        this.mVerticalSeekBar.setOnChangeListener(this);
        this.mHorizontalMinusBtn.setOnTouchListener(this.fug);
        this.mHorizontalPlusBtn.setOnTouchListener(this.fug);
        this.mVerticalMinusBtn.setOnTouchListener(this.fug);
        this.mVerticalPlusBtn.setOnTouchListener(this.fug);
        this.mCompositeDisposable = new CompositeDisposable();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        if(CommonUtil.isPM430Platform()) {
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)this.mOffsetHorizontalView.getLayoutParams();
            frameLayout$LayoutParams0.bottomMargin = (int)AndUtil.getDimension(0x7F070D5B);  // dimen:xt2_offset_h_seek_bar_margin_bottom2
            this.mOffsetHorizontalView.setLayoutParams(frameLayout$LayoutParams0);
        }
    }

    private void Ssssssssss(Integer integer0) {
    }

    private void Sssssssssss(Integer integer0) {
        if(this.ftZ.contains(integer0)) {
            return;
        }
        if(this.ftZ.size() > 0) {
            this.ftZ.remove(0);
        }
        if(((int)integer0) != this.ftO) {
            this.ftZ.add(integer0);
            if(!this.fub) {
                this.bjS();
            }
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0, boolean z) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBar seekBar0, TextView textView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0, TextView textView0) {
        textView0.setText("" + (dJIVSeekBar0.getProgress() - dJIVSeekBar0.getMax() / 2));
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2MsxOffsetWidget xT2MsxOffsetWidget0, boolean z) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
    }

    @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0, int v, boolean z) {
    }

    private void asD() {
        int v = CommonUtil.getIrLensIndex(this.dwT);
        this.ftH = CameraKey.createLensKey("DualFeedHorizontalAlignmentOffset", this.dwT, v);
        this.ftI = CameraKey.createLensKey("DualFeedVerticalAlignmentOffset", this.dwT, v);
        this.ftJ = CameraKey.createLensKey("DisplayModeForXT2", this.dwT, v);
        this.ftK = CameraKey.createLensKey("PipModeForXT2", this.dwT, v);
        this.ftL = CameraKey.createLensKey("BlendingLevel", this.dwT, v);
        this.ftM = CameraKey.createLensKey("DualFeedHorizontalAlignmentOffsetRange", this.dwT, v);
        this.ftN = CameraKey.createLensKey("DualFeedVerticalAlignmentOffsetRange", this.dwT, v);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftH);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftI);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftJ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftK);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftL);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftM);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ftN);
        this.drg.onStart();
    }

    private void bY(Boolean boolean0) throws Exception {
    }

    private void bZ(Boolean boolean0) throws Exception {
    }

    private void bjS() {
    }

    private void bjT() {
    }

    private void bjU() {
        this.mHorizontalSeekBar.setProgress(-this.ftO + this.ftS);
    }

    private void exit() {
    }

    public static void lambda$208fUkWsYnWypaz42_K3tUV8CdQ(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
    }

    public static void lambda$FGijLp8SlED7baHfQwhIl6BSlUU(XT2MsxOffsetWidget xT2MsxOffsetWidget0, Boolean boolean0) {
        xT2MsxOffsetWidget0.bZ(boolean0);
    }

    public static void lambda$HXh7y7Q3rftTnKfuPCFSdf5SqPE(XT2MsxOffsetWidget xT2MsxOffsetWidget0, int v) {
    }

    public static void lambda$Nsgv0HP8E1FpuGHQzwqfjKABLVQ(XT2MsxOffsetWidget xT2MsxOffsetWidget0, Boolean boolean0) {
    }

    public static void lambda$zVOawxdTdoPOHo1jfaa2IEVTFoo(XT2MsxOffsetWidget xT2MsxOffsetWidget0, int v) {
    }

    public void onClickReset(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar0) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar0) {
    }

    private void ro(int v) {
    }

    private void rp(int v) {
    }

    private void rq(int v) {
    }

    private void rr(int v) {
        if(this.mHorizontalPlusBtn.isPressed()) {
            this.ro(v + 1);
            return;
        }
        if(this.mHorizontalMinusBtn.isPressed()) {
            this.ro(v - 1);
        }
    }

    public void setKeyIndex(int v) {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        this.dwT = v;
        this.asD();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        int v = 0;
        if(dJIKey0 != this.ftH && dJIKey0 != this.ftM) {
            if(dJIKey0 == this.ftI || dJIKey0 == this.ftN) {
                goto label_9;
            }
            if(dJIKey0 == this.ftJ || dJIKey0 == this.ftK || dJIKey0 == this.ftL) {
                if(this.ftU == DisplayMode.MSX && this.ftW > 0 || this.ftU == DisplayMode.PIP && this.ftV == PIPPosition.ALIGN) {
                    v = 1;
                }
                if(v == 0) {
                    this.exit();
                    return;
                label_9:
                    this.fuc = false;
                    if(this.fua.size() == 0) {
                        this.mVerticalSeekBar.setProgress(-this.ftP + this.ftT);
                        return;
                    }
                    this.bjT();
                    return;
                }
            }
        }
        else {
            this.fub = false;
            if(this.ftZ.size() == 0) {
                this.mHorizontalSeekBar.post(new -..Lambda.XT2MsxOffsetWidget.208fUkWsYnWypaz42_K3tUV8CdQ(this));
                return;
            }
            this.bjS();
        }
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxOffsetWidget.1 implements View.OnTouchListener {
        final XT2MsxOffsetWidget fuh;

        com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxOffsetWidget.1(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
        }

        @Override  // android.view.View$OnTouchListener
        public boolean onTouch(View view0, MotionEvent motionEvent0) {
        }
    }

}

