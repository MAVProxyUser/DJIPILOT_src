package com.dji.industry.pilot.manualflight.accessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.object.Speaker;
import dji.common.accessory.SettingsDefinitions.PlayMode;
import dji.common.accessory.SpeakerState;
import dji.sdk.media.AudioMediaFile;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class FpvSpeakerVoiceListWidget extends FrameLayout {
    class MemosAdapter extends BaseQuickAdapter implements OnItemChildClickListener, OnItemClickListener {
        private Disposable dNh;
        final FpvSpeakerVoiceListWidget eWc;

        public MemosAdapter(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, int v) {
        }

        private void Ll(Throwable throwable0) throws Exception {
        }

        private void Lll(Throwable throwable0) throws Exception {
            FpvSpeakerVoiceListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eWc, true);
            this.notifyDataSetChanged();
        }

        private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioMediaFile audioMediaFile0, Boolean boolean0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioMediaFile audioMediaFile0) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, AudioMediaFile audioMediaFile0) {
        }

        private void aAV() {
            TimeUnit timeUnit0 = TimeUnit.MILLISECONDS;
            Scheduler scheduler0 = AndroidSchedulers.eiu();
            -..Lambda.FpvSpeakerVoiceListWidget.MemosAdapter.nlNkTCcIkwuRwNEPoXwZmAaK-BU -$$Lambda$FpvSpeakerVoiceListWidget$MemosAdapter$nlNkTCcIkwuRwNEPoXwZmAaK-BU0 = new -..Lambda.FpvSpeakerVoiceListWidget.MemosAdapter.nlNkTCcIkwuRwNEPoXwZmAaK-BU(this);
            this.eWc.dNe = Observable.just(Boolean.valueOf(true)).delay(2000L, timeUnit0).observeOn(scheduler0).subscribe(-$$Lambda$FpvSpeakerVoiceListWidget$MemosAdapter$nlNkTCcIkwuRwNEPoXwZmAaK-BU0);
        }

        private void bi(Boolean boolean0) throws Exception {
            FpvSpeakerVoiceListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eWc, true);
            this.notifyDataSetChanged();
        }

        private void bj(Boolean boolean0) throws Exception {
        }

        private ObservableSource bk(Boolean boolean0) throws Exception {
            return this.eWc.dMP.abt().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode.SINGLE_ONCE);
        }

        private ObservableSource bl(Boolean boolean0) throws Exception {
        }

        private void bm(Boolean boolean0) throws Exception {
        }

        private static void bn(Boolean boolean0) throws Exception {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        }

        public static void lambda$DCZ2GMmPXH4UoVzRXHkF2SK5-gw(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Throwable throwable0) {
        }

        public static ObservableSource lambda$F6al1lG4gkGkJv7hQtjykF5aLlw(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, AudioMediaFile audioMediaFile0, Boolean boolean0) {
        }

        public static void lambda$IaiGWy_iEaiV-qxxffLto2qRIzQ(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Boolean boolean0) {
        }

        public static ObservableSource lambda$ao8oB14zh7NZTliIesYWI8lMyeU(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Boolean boolean0) {
        }

        public static void lambda$bg9zFdCNrScN0CilALrvNQ49M00(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Boolean boolean0) {
        }

        public static void lambda$g1r2DpMbu_wDkB6zN1BlOKcS74Q(Boolean boolean0) {
        }

        public static void lambda$g6qvHtxAInVmOL9QbBmYGIFUJ78(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Throwable throwable0) {
        }

        public static ObservableSource lambda$isUhJdIbExN-MeNac6w_ZfBHawc(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Boolean boolean0) {
            return fpvSpeakerVoiceListWidget$MemosAdapter0.bk(boolean0);
        }

        public static void lambda$nlNkTCcIkwuRwNEPoXwZmAaK-BU(MemosAdapter fpvSpeakerVoiceListWidget$MemosAdapter0, Boolean boolean0) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        }
    }

    private static final int TIMEOUT;
    private Speaker cQy;
    private SpeakerState cSL;
    private boolean ccg;
    AccessoryRepository dMP;
    private int dNb;
    private int dNc;
    private boolean dNd;
    private Disposable dNe;
    private MemosAdapter eWb;
    private CompositeDisposable mCompositeDisposable;
    RecyclerView mMemoRecyclerView;
    TextView mNoMemosTv;

    public FpvSpeakerVoiceListWidget(Context context0) {
    }

    public FpvSpeakerVoiceListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FpvSpeakerVoiceListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static void OO00(Throwable throwable0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    static SpeakerState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    static Speaker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerState speakerState0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, boolean z) {
    }

    private void aAU() {
    }

    private void atQ() {
    }

    private void init() {
    }

    public static void lambda$IlNus1-adzOkM6Q2ZohpyvYduHg(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, SpeakerState speakerState0) {
    }

    public static void lambda$M7rogb__KRU8VzjDFcMpDvEdF-4(Throwable throwable0) {
    }

    public static void lambda$orEoHcpN82QpMsgoHz5TGMu-MWY(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, List list0) {
        fpvSpeakerVoiceListWidget0.q(list0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void q(List list0) throws Exception {
    }
}

