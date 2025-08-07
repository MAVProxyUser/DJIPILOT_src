package com.dji.industry.pilot.manualflight;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton.OnCheckedChangeListener;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class FlightControlWidget extends LinearLayout implements View.OnClickListener, OnCheckedChangeListener {
    public interface OnViewClickListener {
        void hj(boolean arg1);
    }

    private String[] dWA;
    private Presenter eRi;
    private int eSo;
    private int eSp;
    private int eSq;
    private PopupWindow eSr;
    private OnViewClickListener eSs;
    ImageButton eSt;
    ImageButton eSu;
    ImageButton eSv;
    protected CompositeDisposable mCompositeDisposable;
    ImageButton mGimbalBtn;
    CheckableImageButton mSpotlightBtn;

    public FlightControlWidget(Context context0) {
        this(context0, null);
    }

    public FlightControlWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FlightControlWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public FlightControlWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void aZB() {
    }

    private void aZC() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CheckableImageButton$OnCheckedChangeListener
    public void onCheckedChanged(CheckableImageButton checkableImageButton0, boolean z, boolean z1) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(0x7F0A0444 == view0.getId()) {  // id:flight_widget_gimbal
            this.aZC();
            return;
        }
        if(0x7F0A0A67 == view0.getId()) {  // id:popup_gimbal_ibtn_reset
            if(this.eRi != null) {
                this.eSr.dismiss();
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRi.aZH().take(1L).observeOn(AndroidSchedulers.eiu()).subscribe(new Consumer() {
                    final FlightControlWidget eSw;

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                        Boolean boolean0 = (Boolean)object0;
                    }
                }));
                return;
            }
        }
        else if(this.eRi != null) {
            int v = 0x7F0A0A66 == view0.getId() ? 0 : 2;  // id:popup_gimbal_ibtn_free
            this.eSr.dismiss();
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eRi.qu(v).subscribe(new Consumer(v) {
                final FlightControlWidget eSw;
                final int eSx;

                {
                    FlightControlWidget.this = flightControlWidget0;
                    this.eSx = v;
                    super();
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
                }
            }));
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void setOnViewClickListener(OnViewClickListener flightControlWidget$OnViewClickListener0) {
        this.eSs = flightControlWidget$OnViewClickListener0;
    }

    public void setPresenter(Presenter manualContract$Presenter0) {
    }
}

