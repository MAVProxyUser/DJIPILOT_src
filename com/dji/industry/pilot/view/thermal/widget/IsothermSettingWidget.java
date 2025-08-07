package com.dji.industry.pilot.view.thermal.widget;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.RangeSeekBar.OnChangedListener;
import com.dji.industry.pilot.view.RangeSeekBar;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.GainModeTemperatureRange;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.Disposable;
import java.util.Queue;
import java.util.Stack;

public class IsothermSettingWidget extends ConstraintLayout implements KeyView {
    class SendModel {
        DJIKey cBC;
        final IsothermSettingWidget gLs;
        int value;

        public SendModel(IsothermSettingWidget isothermSettingWidget0, DJIKey dJIKey0, int v) {
        }
    }

    private KeyPresenter drg;
    private DJIKey dsT;
    private boolean dvR;
    private DJIKey dvq;
    private CameraType dwG;
    private int dwT;
    private boolean fiJ;
    private DJIKey flM;
    private DJIKey flN;
    private DJIKey flQ;
    private int flU;
    private int flV;
    private int flY;
    private static final int fsi;
    private Stack gLc;
    private Stack gLd;
    private DJIKey gLe;
    private DJIKey gLf;
    private ThermalGainMode gLg;
    private GainModeTemperatureRange gLh;
    private boolean gLi;
    private Disposable gLj;
    private Disposable gLk;
    private static final int gLl;
    private static final int gLm;
    private static final int gLn;
    private static final int gLo;
    private HandlerThread gLp;
    private Handler gLq;
    private Queue gLr;
    ToggleButton mIsothermEnableBtn;
    IsothermSeekBar mRangeSeekBar;
    ImageButton mZoomInBtn;
    ImageButton mZoomOutBtn;

    public IsothermSettingWidget(Context context0) {
    }

    public IsothermSettingWidget(Context context0, AttributeSet attributeSet0) {
    }

    public IsothermSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
        isothermSettingWidget0.aLa();
    }

    static KeyPresenter Wwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
        return isothermSettingWidget0.drg;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
    }

    static Queue Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
        return isothermSettingWidget0.flM;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
        return isothermSettingWidget0.flU;
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0, Disposable disposable0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            compoundButton0.setChecked(((boolean)(((int)z) ^ 1)));
        }
        compoundButton0.setEnabled(true);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0) {
        isothermSettingWidget0.bQp();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0, DJIKey dJIKey0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IsothermSettingWidget isothermSettingWidget0, boolean z) {
    }

    private void aLa() {
    }

    private void asD() {
    }

    private void bQn() {
    }

    private void bQo() {
        if(!this.canZoomOut()) {
            return;
        }
        int v = (int)(((Integer)this.gLc.pop()));
        int v1 = (int)(((Integer)this.gLd.pop()));
        this.mRangeSeekBar.xJ(v);
        this.mRangeSeekBar.xI(v1);
        this.bQp();
    }

    private void bQp() {
    }

    private void bQq() {
        this.gLp = new HandlerThread("send-thread");
        this.gLp.start();
        this.gLq = new Handler(this.gLp.getLooper()) {
            final IsothermSettingWidget gLs;

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SendModel isothermSettingWidget$SendModel0, Boolean boolean0) throws Exception {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                if(message0.what == 0) {
                    SendModel isothermSettingWidget$SendModel0 = (SendModel)message0.obj;
                    if(IsothermSettingWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gLs).size() > 2) {
                        IsothermSettingWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gLs).poll();
                    }
                    IsothermSettingWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gLs).add(isothermSettingWidget$SendModel0);
                    this.send();
                }
            }

            public static void lambda$o-PhOZ5GJM-4M_CF4EvG5uBqM40(com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget.2 isothermSettingWidget$20, SendModel isothermSettingWidget$SendModel0, Boolean boolean0) {
                isothermSettingWidget$20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(isothermSettingWidget$SendModel0, boolean0);
            }

            private void send() {
            }
        };
    }

    private boolean canZoomIn() {
        return (this.gLi) && (this.mRangeSeekBar.getLeftValue() != this.mRangeSeekBar.getMin() || this.mRangeSeekBar.getRightValue() != this.mRangeSeekBar.getMax());
    }

    private boolean canZoomOut() {
        return (this.gLi) && this.gLc.size() > 0;
    }

    public int getKeyIndex() {
    }

    public static void lambda$M1-IIDptx50JRkeYRxTJaC-VFao(CompoundButton compoundButton0, boolean z, Boolean boolean0) {
    }

    public static String lambda$mTdaekQcNh1X9rhAH2cHn2nAZ10(IsothermSettingWidget isothermSettingWidget0, int v) {
    }

    private void lz(boolean z) {
    }

    private void mG() {
        if(this.gLh != null && this.gLg != null) {
            switch(com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget.3.gLt[this.gLg.ordinal()]) {
                case 1: {
                    this.mRangeSeekBar.setMax(((int)this.gLh.getLowGainMax()));
                    this.mRangeSeekBar.setMin(((int)this.gLh.getLowGainMin()));
                    break;
                }
                case 2: {
                    this.mRangeSeekBar.setMax(((int)this.gLh.getHighGainMax()));
                    this.mRangeSeekBar.setMin(((int)this.gLh.getHighGainMin()));
                }
            }
            this.mRangeSeekBar.setLeftValue(this.flU);
            this.mRangeSeekBar.setRightValue(this.flV);
            if(this.flU != this.mRangeSeekBar.getLeftValue()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.flM, this.mRangeSeekBar.getLeftValue());
            }
            if(this.flV != this.mRangeSeekBar.getRightValue()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.flN, this.mRangeSeekBar.getRightValue());
            }
            return;
        }
        if(this.dwG == CameraType.DJICameraTypeFC2403) {
            this.mRangeSeekBar.setMax(400);
            this.mRangeSeekBar.setMin(-10);
            return;
        }
        if(this.dwG == CameraType.DJICameraTypeGD610TripleLight) {
            this.mRangeSeekBar.setMax(550);
            this.mRangeSeekBar.setMin(-40);
        }
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        RxBus.aWN().register(this);
    }

    public void onChecked(CompoundButton compoundButton0, boolean z) {
    }

    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_on_temperature_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventTemperatureUnitChanged(Integer integer0) {
        this.flY = (int)integer0;
        this.mRangeSeekBar.postInvalidate();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        ButterKnife.bind(this);
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dvq = CameraKey.create("CameraType");
        this.dwG = (CameraType)this.drg.getValue(this.dvq);
        this.asD();
        this.flY = PreferencesUtil.getInt("pref_key_temperature_unit", 1);
        this.mG();
        this.mRangeSeekBar.setOnChangedListener(new OnChangedListener() {
            final IsothermSettingWidget gLs;

            @Override  // com.dji.industry.pilot.view.RangeSeekBar$OnChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeSeekBar rangeSeekBar0) {
            }

            @Override  // com.dji.industry.pilot.view.RangeSeekBar$OnChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeSeekBar rangeSeekBar0) {
            }

            @Override  // com.dji.industry.pilot.view.RangeSeekBar$OnChangedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeSeekBar rangeSeekBar0, int v, int v1, boolean z) {
            }
        });
        this.mRangeSeekBar.setTextFormatCallback(new -..Lambda.IsothermSettingWidget.mTdaekQcNh1X9rhAH2cHn2nAZ10(this));
        this.bQp();
        this.bQq();
    }

    public void setComponentIndex(int v) {
        this.dwT = v;
        this.asD();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    private String xQ(int v) {
    }

    class com.dji.industry.pilot.view.thermal.widget.IsothermSettingWidget.3 {
        static final int[] gLt;

        static {
        }
    }

}

