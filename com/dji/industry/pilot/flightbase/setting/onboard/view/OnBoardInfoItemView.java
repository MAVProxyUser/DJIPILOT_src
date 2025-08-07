package com.dji.industry.pilot.flightbase.setting.onboard.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.common.flightcontroller.GPIOWorkModeOnBoard;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class OnBoardInfoItemView extends DividerLinearLayout implements SeekBar.OnSeekBarChangeListener, KeyView {
    private static final String TAG;
    private boolean cLV;
    private CompositeDisposable dTP;
    private KeyPresenter dtQ;
    private boolean egA;
    private boolean egB;
    private ButtonAction egC;
    private CustomizableButton egD;
    private List egE;
    FlightControllerDataRepository egp;
    private IOStatesOnBoard egq;
    private int egr;
    private int egs;
    private int egt;
    private int egu;
    private final int egv;
    private final int egw;
    private DJIKey egx;
    private DJIKey egy;
    private DJIKey egz;
    ImageView mCategoryRadioImageView;
    private int mCurrentIndex;
    TabModeWidget mGpioElectricTabWidget;
    RelativeLayout mGpioLayout;
    TextView mGpioModeTipTextView;
    TextView mGpioModeValueTextView;
    TextView mInfoItemBtnTextView;
    TextView mInfoItemIndexTextView;
    View mInfoItemMidView;
    IconicsImageView mInfoItemTopArrow;
    RelativeLayout mInfoItemTopView;
    TextView mPwmDutyTipTextView;
    TextView mPwmDutyValueTextView;
    TextView mPwmFrequencyTipTextView;
    TextView mPwmFrequencyValueTextView;
    LinearLayout mPwmLayout;
    SeekBar mPwmSeekBar;
    private View mView;

    public OnBoardInfoItemView(Context context0) {
    }

    public OnBoardInfoItemView(Context context0, int v, boolean z) {
        this(context0);
        if(!z) {
            this.oT(v);
        }
    }

    public void Mmmmmmm(int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    public void Wwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPIOWorkModeOnBoard gPIOWorkModeOnBoard0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SeekBar seekBar0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, int v, SeekBar seekBar0, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.Wwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, seekBar0, this.cLV);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, int v, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            this.Wwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0);
            return;
        }
        this.oU(v);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SeekBar seekBar0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SeekBar seekBar0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBar seekBar0, float f, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, int v, SeekBar seekBar0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, int v, Boolean boolean0) throws Exception {
    }

    private void aIx() {
    }

    private void aIy() {
        if(this.dTP == null || (this.dTP.isDisposed())) {
            this.dTP = new CompositeDisposable();
        }
    }

    public void aIz() {
    }

    private void ajs() {
    }

    private void initView() {
    }

    public static void lambda$3k_pdtfKJhsf1q0tWaG3ZLZiL5Q(SeekBar seekBar0, float f, Boolean boolean0) {
    }

    public static void lambda$AXSz7y_M-XX7u2iVjhU1GGEIHdw(OnBoardInfoItemView onBoardInfoItemView0, int v, Throwable throwable0) {
    }

    public static void lambda$EBjcpk-a5WeCUOmEu8ZMDY8AXv4(OnBoardInfoItemView onBoardInfoItemView0, IOStatesOnBoard iOStatesOnBoard0, int v, Boolean boolean0) {
    }

    public static void lambda$JutnO6R3DO1lzVIQ7XWykXzS9Xg(OnBoardInfoItemView onBoardInfoItemView0, int v, Throwable throwable0) {
    }

    public static void lambda$MUJMAnEgsd-pTpc0epXCH5JQC8w(OnBoardInfoItemView onBoardInfoItemView0, int v, SeekBar seekBar0, Throwable throwable0) {
    }

    public static void lambda$R5M1vdGQwnjquyruYcwFinRI95M(OnBoardInfoItemView onBoardInfoItemView0, int v, SeekBar seekBar0, Throwable throwable0) {
    }

    public static void lambda$VLUsE7xMN0u9er7iGD0GUT9ZFD8(OnBoardInfoItemView onBoardInfoItemView0, IOStatesOnBoard iOStatesOnBoard0, int v, SeekBar seekBar0, Boolean boolean0) {
    }

    public static void lambda$WXWzjLrwEyWXmWjKlfsFDzDN6P8(OnBoardInfoItemView onBoardInfoItemView0, IOStatesOnBoard iOStatesOnBoard0, int v, SeekBar seekBar0, Boolean boolean0) {
    }

    public static void lambda$asZek9ed8JJyPnoBVMjecI5yrLA(OnBoardInfoItemView onBoardInfoItemView0, IOStatesOnBoard iOStatesOnBoard0, int v, Boolean boolean0) {
    }

    public void oT(int v) {
        this.egA = true;
        this.mCurrentIndex = v;
        this.ajs();
    }

    private void oU(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        if(this.dTP != null && !this.dTP.isDisposed()) {
            this.dTP.dispose();
        }
        this.dTP = null;
        this.dtQ.onStop();
        RxBusUtil.unregister(this);
        super.onDetachedFromWindow();
    }

    public void onHeadClick(View view0) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
        if(z) {
            int v1 = v * this.egu / seekBar0.getMax() + this.egs;
            this.mPwmDutyValueTextView.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1115C4, new Object[]{((float)(((float)v1) * 1.0f * ((float)seekBar0.getMax()) / 1000.0f))}));  // string:onboard_item_duty_value_format "%.1f %%"
            if(this.cLV) {
                this.egr = 1000 - v1;
                return;
            }
            this.egr = v1;
        }
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar0) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar0) {
        IOStatesOnBoard iOStatesOnBoard0 = this.egq;
        if(iOStatesOnBoard0 != null) {
            int v = iOStatesOnBoard0.getDutyRatioOfPWM();
            IOStatesOnBoard iOStatesOnBoard1 = IOStatesOnBoard.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.egq.getIndex(), this.egr, this.egq.getFrequencyOfPWM(), this.egq.isInitiated(), this.egq.ZZ(), this.egq.aac(), this.egq.aaa(), this.egq.aab(), this.egq.WG(), this.egq.getFunctionID());
            Disposable disposable0 = this.egq.isInitiated() ? this.egp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard1).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OnBoardInfoItemView.VLUsE7xMN0u9er7iGD0GUT9ZFD8(this, iOStatesOnBoard1, v, seekBar0), new -..Lambda.OnBoardInfoItemView.MUJMAnEgsd-pTpc0epXCH5JQC8w(this, v, seekBar0)) : this.egp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard1).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.OnBoardInfoItemView.WXWzjLrwEyWXmWjKlfsFDzDN6P8(this, iOStatesOnBoard1, v, seekBar0), new -..Lambda.OnBoardInfoItemView.R5M1vdGQwnjquyruYcwFinRI95M(this, v, seekBar0));
            this.dTP.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
        }
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if((dJIKey0.equals(this.egx)) || (dJIKey0.equals(this.egz))) {
            this.Wwwwwwwwwwwwwwwwww(this.egq);
        }
    }

    class com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardInfoItemView.1 {
        static final int[] ege;

        static {
        }
    }

}

