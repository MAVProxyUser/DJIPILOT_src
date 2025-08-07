package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;
import com.dji.industry.pilot.R.styleable;
import com.dji.industry.pilot.diagnostic.hms.model.HMSDiagnostics;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleStatusViewObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public abstract class AbstractHmsModuleStatusView extends ConstraintLayout implements View.OnClickListener {
    public @interface ModuleStatus {
    }

    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModuleStatusViewObject arg1);
    }

    protected CompositeDisposable cCd;
    private static final float deE;
    protected static final int deF;
    protected Disposable deG;
    private Disposable deH;
    protected static final int deI;
    protected static final int deJ;
    protected static final int deK;
    protected static final int deL;
    protected static final int deM;
    protected int deN;
    protected int deO;
    protected int deP;
    protected HmsModuleStatusViewObject deQ;
    protected View deR;
    protected View deS;
    protected View deT;
    protected OnItemClickListener deU;
    protected boolean mIsConnected;
    protected ViewStub mLeftTopViewStub;
    protected ViewStub mRightTopViewStub;
    protected TextView mTvModuleName;
    protected TextView mTvModuleStatus;
    protected ViewStub mUnderModuleNameViewStub;

    public AbstractHmsModuleStatusView(Context context0) {
    }

    public AbstractHmsModuleStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public AbstractHmsModuleStatusView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mIsConnected = false;
        this.deN = 0;
        AbstractHmsModuleStatusView.inflate(context0, 0x7F0D0346, this);  // layout:view_hms_module_status
        ButterKnife.bind(this);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.AbstractHmsModuleStatusView);
        this.deO = typedArray0.getResourceId(1, 0);
        this.deP = typedArray0.getResourceId(0, 0);
        typedArray0.recycle();
        this.amc();
        this.setBackgroundResource(0x7F08010A);  // drawable:background_hms_item
        if(Build.VERSION.SDK_INT >= 21) {
            this.setClipToOutline(true);
        }
        this.setOnClickListener(this);
    }

    private boolean QQOOO(List list0) throws Exception {
    }

    protected void QQOOOO(List list0) {
        if(this.deQ != null && !list0.isEmpty()) {
            this.lv(this.lz(((HMSDiagnostics)list0.get(0)).getLevel()));
            return;
        }
        this.lv(1);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0) {
    }

    private void alR() {
    }

    protected abstract Observable alS();

    protected abstract View alT();

    protected abstract View alU();

    protected abstract View alV();

    protected void alW() {
        this.mTvModuleStatus.setBackgroundColor(this.getResources().getColor(this.lx(this.deN)));
        this.mTvModuleStatus.setText(this.ly(this.deN));
        this.mTvModuleStatus.setTextColor(this.getResources().getColor(this.getModuleStatusTextColorResource()));
        float f = this.getModuleDisconnectAlpha();
        this.mTvModuleName.setAlpha(f);
        this.amc();
    }

    protected void alX() {
    }

    protected void alY() {
    }

    protected void alZ() {
    }

    protected void ama() {
    }

    protected void amb() {
    }

    protected void amc() {
    }

    protected void bU(boolean z) {
    }

    protected float getModuleDisconnectAlpha() {
        return this.isConnected() ? 1.0f : 0.4f;
    }

    protected int getModuleStatusTextColorResource() {
    }

    protected boolean isConnected() {
    }

    public static boolean lambda$6SXVsyNPIlnGEqwD19_IB9Nl30w(AbstractHmsModuleStatusView abstractHmsModuleStatusView0, List list0) {
    }

    protected void lv(int v) {
        if(v != this.deN && ((this.isConnected()) || v == 0)) {
            this.deN = v;
            this.lw(v);
        }
    }

    private void lw(int v) {
    }

    protected int lx(int v) {
    }

    protected int ly(int v) {
        if(!this.isConnected()) {
            return 0x7F110E40;  // string:hms_module_status_disconnect "Disconnected"
        }
        switch(v) {
            case 2: {
                return 0x7F110E43;  // string:hms_module_status_tips "Notice"
            }
            case 3: {
                return 0x7F110E44;  // string:hms_module_status_warning "Caution"
            }
            case 4: {
                return 0x7F110E42;  // string:hms_module_status_serious "Warning"
            }
            default: {
                return 0x7F110E41;  // string:hms_module_status_normal "Normal"
            }
        }
    }

    protected final int lz(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.alR();
        this.lw(this.deN);
        Observable observable0 = this.alS();
        if(observable0 != null) {
            this.deG = observable0.observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.WwJDti2jN2nPr2NQbU-JkRLCrbM(this));
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    protected void onConnected() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    protected void onDisconnect() {
    }

    public void setModuleObject(HmsModuleStatusViewObject hmsModuleStatusViewObject0) {
    }

    public void setOnItemClickListener(OnItemClickListener abstractHmsModuleStatusView$OnItemClickListener0) {
    }
}

