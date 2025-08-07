package com.dji.industry.pilot.manualflight.accessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.transition.ChangeBounds;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.model.LiveVideoInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;

public class FpvLiveSharePanel extends ConstraintLayout implements OnTabChangeListener {
    private Observable dCD;
    private boolean eVI;
    private ChangeBounds eVJ;
    private int eVK;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;
    TextView mLiveShareBitRateTv;
    TextView mLiveShareCacheQueueLengthTv;
    ViewGroup mLiveShareContainer;
    TextView mLiveShareDropRateTv;
    TextView mLiveShareFinishBtn;
    TextView mLiveShareFrameRateTv;
    TextView mLiveShareJitterTv;
    TextView mLiveShareNetworkStatusTv;
    ImageView mLiveShareParamCloseIv;
    TextView mLiveShareQualityDescTv;
    TabGroupWidget mLiveShareQualityLevelTab;
    TextView mLiveShareRTTTv;
    ImageView mLiveShareTrendLineIv;

    public FpvLiveSharePanel(Context context0) {
    }

    public FpvLiveSharePanel(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public FpvLiveSharePanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllllllllllllllll(Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoInfo liveVideoInfo0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvLiveSharePanel fpvLiveSharePanel0) {
    }

    private static void aa(View view0) {
    }

    private void atQ() {
    }

    private void bcp() {
    }

    private String bcq() {
        switch(NetworkUtil.QQOOOOOOOOO(this.mContext)) {
            case 1: {
                return "Wi-Fi";
            }
            case 2: {
                return "2G";
            }
            case 3: {
                return "3G";
            }
            case 4: {
                return "4G";
            }
            case 6: {
                return "Use Cellular Data to Upload";
            }
            case 7: {
                return "Ethernet";
            }
            default: {
                return "N/A";
            }
        }
    }

    private ConstraintSet hw(boolean z) {
    }

    private void init(Context context0) {

        class com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel.1 extends TransitionListenerAdapter {
            final FpvLiveSharePanel eVL;

            com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel.1(FpvLiveSharePanel fpvLiveSharePanel0) {
            }

            @Override  // androidx.transition.TransitionListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(transition0);
                if(!FpvLiveSharePanel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eVL)) {
                    this.eVL.setVisibility(8);
                }
            }
        }

    }

    public static void lambda$0J60GO8AuWN0gTSTbpsx0ZeYjxo(View view0) {
    }

    public static void lambda$LthVF137TxJmJBTavDqtD6NzKWA(FpvLiveSharePanel fpvLiveSharePanel0, LiveVideoInfo liveVideoInfo0) {
        fpvLiveSharePanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveVideoInfo0);
    }

    public static void lambda$l-uQJCcrqn57f_MIJ1KKoAEUT-M(FpvLiveSharePanel fpvLiveSharePanel0, Long long0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    public void onClickButton(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventShowSpeakerPanel(SimpleEvent simpleEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.TabGroupWidget$OnTabChangeListener
    public void onTabChanged(int v, int v1) {
    }

    private String qE(int v) {
        switch(v) {
            case 0: {
                return "(540P 30FPS 0.5M)";
            }
            case 1: {
                return "(720P 30FPS 1.0M)";
            }
            case 2: {
                return "(720P 30FPS 1.5M)";
            }
            case 3: {
                return "(1080P 30FPS 3.0M)";
            }
            default: {
                return "";
            }
        }
    }
}

