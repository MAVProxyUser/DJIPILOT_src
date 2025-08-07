package com.dji.industry.pilot.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.data.repository.object.NullValue;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.utils.CameraUtils;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class SDCardStateWidget extends FrameLayout implements KeyView {
    private DJIKey cBS;
    PayloadRepository dDW;
    protected KeyPresenter drg;
    private DJIKey dvq;
    private CameraMode dwF;
    private CameraType dwG;
    private long dwH;
    private int dwI;
    private boolean dwJ;
    private boolean dwL;
    private boolean dwM;
    private boolean dwN;
    private boolean dwO;
    private int dwP;
    private String dwQ;
    protected int dwT;
    private CameraType dwX;
    private DJIKey dwq;
    private DJIKey dws;
    private DJIKey dwt;
    private DJIKey dwu;
    private DJIKey dwv;
    private DJIKey dww;
    private DJIKey dwx;
    private DJIKey dwy;
    private DJIKey dwz;
    protected CameraIndex dzq;
    CameraInteractor dzs;
    private DJIKey eYp;
    private DJIKey faJ;
    private boolean fbH;
    private Disposable gHr;
    private DJIKey gJf;
    private boolean gJg;
    private final String gJh;
    private String gJi;
    private Disposable gJj;
    private StorageLocation gcg;
    protected CompositeDisposable mCompositeDisposable;
    TextView mSDCardTv;

    public SDCardStateWidget(Context context0) {
    }

    public SDCardStateWidget(Context context0, AttributeSet attributeSet0) {
    }

    public SDCardStateWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder diagnostics$Builder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Action diagnostics$Action0, int v) {
    }

    protected void aGF() {
    }

    private void aKl() {
    }

    protected void asD() {
    }

    protected void atd() {
    }

    protected void ate() {
        if((this.bPM()) && (this.atf())) {
            this.mSDCardTv.setText(ConvertUtil.je(this.dwI));
            return;
        }
        if(this.dwF == CameraMode.SHOOT_PHOTO) {
            this.mSDCardTv.setText(String.valueOf(this.dwH));
            return;
        }
        if(this.dwF == CameraMode.RECORD_VIDEO) {
            this.mSDCardTv.setText(ConvertUtil.je(this.dwI));
        }
    }

    protected boolean atf() {
    }

    protected void bPH() {
    }

    private void bPI() {
    }

    private boolean bPJ() {
    }

    private void bPK() {
    }

    private void bPL() {
    }

    protected boolean bPM() {
    }

    protected boolean bPr() {
    }

    private void dj(Boolean boolean0) throws Exception {
    }

    private void dk(Boolean boolean0) throws Exception {
    }

    public int getKeyIndex() {
    }

    protected boolean isInserted() {
    }

    public static void lambda$20aqDR-WNJXDYtz_iWYukknYlMI(SDCardStateWidget sDCardStateWidget0, String s) {
    }

    public static void lambda$3pAe3YqXBNzG8Vl3nQyndAeKJB0(SDCardStateWidget sDCardStateWidget0, CameraType settingsDefinitions$CameraType0) {
    }

    public static void lambda$9dLhNBRc9SH8Yqvxb-k3P09UeyA(Builder diagnostics$Builder0) {
    }

    public static void lambda$FkQMPHFhyIdoT5zKPgSjXKHdouI(SDCardStateWidget sDCardStateWidget0, Boolean boolean0) {
        sDCardStateWidget0.dk(boolean0);
    }

    public static void lambda$HbHf9ypBd38loIQJlKyecWqsRBI(SDCardStateWidget sDCardStateWidget0, Boolean boolean0) {
    }

    private void lh(String s) throws Exception {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_on_main_camera_index_changed")}, thread = EventThread.MAIN_THREAD)
    public void onMainCameraIndexChanged(CameraIndex cameraIndex0) {
        this.dzq = cameraIndex0;
        DJILog.e("SDCardStateWidget", "onMainCameraIndexChanged " + cameraIndex0, new Object[0]);
        if(this.drg != null) {
            CameraKey cameraKey0 = CameraKey.create("CameraType", this.dzq.value());
            Disposable disposable0 = this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cameraKey0, CameraType.class).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.SDCardStateWidget.3pAe3YqXBNzG8Vl3nQyndAeKJB0(this));
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            return;
        }
        this.atd();
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(!(object0 instanceof NullValue) && dJIKey0 != null) {
            LogUtil.d(("updateValue " + dJIKey0.toString() + " value " + object0), new Object[0]);
            if(dJIKey0.equals(this.dwy)) {
                this.dwF = (CameraMode)object0;
                return;
            }
            if(dJIKey0.equals(this.dws)) {
                this.dwH = (long)(((Long)object0));
                return;
            }
            if(dJIKey0.equals(this.dwt)) {
                this.dwI = (int)(((Integer)object0));
                return;
            }
            if(dJIKey0.equals(this.dwq)) {
                this.dwJ = ((Boolean)object0).booleanValue();
                return;
            }
            if(dJIKey0.equals(this.dvq)) {
                this.dwG = (CameraType)object0;
                if(!this.atf() && !CameraUtils.wY(this.dwT)) {
                    this.dwQ = (String)this.drg.getValue(this.faJ);
                    return;
                }
                this.dwQ = CameraUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwG);
                return;
            }
            if(dJIKey0.equals(this.dwu)) {
                this.dwL = ((Boolean)object0).booleanValue();
                return;
            }
            if(dJIKey0.equals(this.dwv)) {
                this.dwM = ((Boolean)object0).booleanValue();
                return;
            }
            if(dJIKey0.equals(this.dww)) {
                this.dwN = ((Boolean)object0).booleanValue();
                return;
            }
            if(dJIKey0.equals(this.dwx)) {
                this.dwP = (int)(((Integer)object0));
                return;
            }
            if(dJIKey0.equals(this.dwz)) {
                this.dwO = ((Boolean)object0).booleanValue();
                return;
            }
            if(dJIKey0.equals(this.eYp)) {
                this.gcg = (StorageLocation)object0;
                return;
            }
            if(dJIKey0.equals(this.faJ)) {
                if(!this.atf() && !CameraUtils.wY(this.dwT)) {
                    this.dwQ = (String)object0;
                    return;
                }
                this.dwQ = CameraUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwG);
                return;
            }
            if(dJIKey0.equals(this.gJf)) {
                this.gJg = ((Boolean)object0).booleanValue();
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

