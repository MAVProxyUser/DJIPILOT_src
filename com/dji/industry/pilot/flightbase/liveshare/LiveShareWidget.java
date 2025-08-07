package com.dji.industry.pilot.flightbase.liveshare;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.flightbase.liveshare.videoinfo.LiveVideoInfoWidget;
import com.mikepenz.iconics.view.IconicsImageView;

public class LiveShareWidget extends RelativeLayout implements View {
    private static final String TAG;
    Presenter dBI;
    private int dBJ;
    private int dBK;
    private int dBL;
    SeekBarCell mBitRateSc;
    TextView mBitRateTv;
    Button mCancelBtn;
    IconicsImageView mCloseBtn;
    Button mCompleteBtn;
    LiveVideoInfoWidget mLiveInfoWidget;
    SwitcherCell mOpenAudioSc;

    public LiveShareWidget(Context context0) {
        this(context0, null);
    }

    public LiveShareWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LiveShareWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareWidget liveShareWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareWidget liveShareWidget0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View.OnClickListener view$OnClickListener0) {
        if(view$OnClickListener0 != null) {
            this.mCompleteBtn.setOnClickListener(view$OnClickListener0);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View.OnClickListener view$OnClickListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$View
    public void dr(boolean z) {
    }

    private int getLayout() {
    }

    private void initialize() {

        class com.dji.industry.pilot.flightbase.liveshare.LiveShareWidget.1 implements OnSeekBarChangeListener {
            final LiveShareWidget dBM;

            com.dji.industry.pilot.flightbase.liveshare.LiveShareWidget.1(LiveShareWidget liveShareWidget0) {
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
        }

    }

    private void initializeInjector() {
        DaggerLiveShareComponent.auC().Wwwwwwwwwwwwwwwwwww(((AppActivity)this.getContext()).getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LiveShareModule(this)).auI().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$i9600Ou0hgssn8HcK11QjBHEngw(LiveShareWidget liveShareWidget0, SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareContract$View
    public void onFinish() {
    }
}

