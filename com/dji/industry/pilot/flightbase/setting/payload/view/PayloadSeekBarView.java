package com.dji.industry.pilot.flightbase.setting.payload.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.PayloadWidgetModel.TypeEnum;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dji.keysdk.DJIKey;
import dji.keysdk.PayloadKey;
import io.reactivex.disposables.CompositeDisposable;

public class PayloadSeekBarView extends SeekBarCell implements OnSeekBarChangeListener, KeyView {
    private static final String TAG;
    private Paint chx;
    private int currentValue;
    private PayloadDataRepository dLW;
    private CompositeDisposable dTP;
    private KeyPresenter drg;
    private PayloadWidgetModel eha;
    private DJIKey ehb;
    private final int ehl;
    private int ehm;
    private int ehn;
    private int eho;
    private int ehp;

    public PayloadSeekBarView(Context context0, PayloadWidgetModel payloadWidgetModel0) {
        super(context0);
        this.ehl = 100;
        this.ehm = 0;
        this.ehn = 100;
        this.eho = 100;
        this.currentValue = 0;
        this.chx = new Paint();
        this.ehp = this.getResources().getColor(0x7F0600D6);  // color:dic_color_c20_divider
        this.eha = payloadWidgetModel0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetModel0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.eha.setValue(v);
            this.jr(v);
            return;
        }
        this.currentValue = v1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0) {
        if(payloadWidgetModel0 != null && payloadWidgetModel0.aak() == TypeEnum.SEEK_BAR) {
            this.dLW = PayloadDataRepository.getInstance();
            this.setVisibility(0);
            this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
            this.ehb = PayloadKey.create("setValueForWidget", this.dLW.getPayloadIndex());
            this.cpF.setText((TextUtils.isEmpty(payloadWidgetModel0.getName()) ? AndUtil.iY(0x7F11163E) : payloadWidgetModel0.getName()));  // string:payload_wodget_default_name "Default Name"
            this.mSeekBar.setMax(100);
            this.ehm = (int)ConvertUtil.IIll(Integer.valueOf(payloadWidgetModel0.getMinValue()));
            this.ehn = (int)ConvertUtil.IIll(Integer.valueOf(payloadWidgetModel0.getMaxValue()));
            if(this.ehm >= this.ehn || this.ehm < 0) {
                this.ehm = 0;
                this.ehn = 100;
            }
            this.eho = this.ehn - this.ehm;
            this.currentValue = payloadWidgetModel0.getValue();
            this.jr(this.currentValue);
            this.setLayoutParams(new LayoutParams(-1, -2));
            this.chx.setColor(this.ehp);
            this.dTP = new CompositeDisposable();
            return;
        }
        this.setVisibility(8);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v, boolean z) {
    }

    private void jr(int v) {
        int v1 = 100;
        int v2 = (v - this.ehm) * 100 / this.eho;
        if(v2 <= 100) {
            v1 = v2 >= 0 ? v2 : 0;
        }
        this.setOnSeekBarChangeListener(null);
        this.setProgress(v1);
        this.setOnSeekBarChangeListener(this);
    }

    public static void lambda$fzKSlzfbCoToeHZv54BJXfUZ51o(PayloadSeekBarView payloadSeekBarView0, int v, Throwable throwable0) {
    }

    public static void lambda$jjt3-4myOi_vfQUAmwGdNLTgh0Y(PayloadSeekBarView payloadSeekBarView0, int v, int v1, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.drg.onStop();
        if(this.dTP != null && !this.dTP.isDisposed()) {
            this.dTP.dispose();
        }
        super.onDetachedFromWindow();
    }

    @Override  // com.dji.industry.pandora.uikit.layout.DividerConstraintLayout
    public void onDraw(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

