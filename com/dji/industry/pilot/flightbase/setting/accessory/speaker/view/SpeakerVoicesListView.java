package com.dji.industry.pilot.flightbase.setting.accessory.speaker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pandora.uikit.dialog.AlertDialog.DialogAction;
import com.dji.industry.pandora.uikit.dialog.AlertDialog;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import dji.common.accessory.SettingsDefinitions.PlayMode;
import dji.common.accessory.SpeakerState;
import dji.sdk.media.AudioMediaFile;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class SpeakerVoicesListView extends LinearLayout {
    public class VoicesAdapter extends BaseQuickAdapter implements OnItemChildClickListener, OnItemClickListener {
        private AudioMediaFile dNg;
        private Disposable dNh;
        private EditText dNi;
        final SpeakerVoicesListView dNj;

        public VoicesAdapter(SpeakerVoicesListView speakerVoicesListView0) {
        }

        private ObservableSource IIl(Boolean boolean0) throws Exception {
        }

        private ObservableSource IIll(Boolean boolean0) throws Exception {
            return this.dNj.dMP.abt().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode.SINGLE_ONCE);
        }

        private void IIlll(Boolean boolean0) throws Exception {
        }

        private void IIllll(Boolean boolean0) throws Exception {
            SpeakerVoicesListView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dNj, true);
            this.notifyDataSetChanged();
        }

        private void Kkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
        }

        private void Kkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
        }

        private void O0000000000(Boolean boolean0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Boolean boolean0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioMediaFile audioMediaFile0) {
        }

        private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioMediaFile audioMediaFile0, Boolean boolean0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Throwable throwable0) throws Exception {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, AudioMediaFile audioMediaFile0) {
        }

        private void aAV() {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        }

        private void hg(String s) {
        }

        public static ObservableSource lambda$1gjr3t6FPtMN-wLuTTICKvRrBEE(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Boolean boolean0) {
        }

        public static void lambda$BCAxSXB-2B5ebkXKaTCPCsFqX5Q(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Boolean boolean0) {
        }

        public static ObservableSource lambda$LjUV71xKqmM083VIvQLirWj6Nes(VoicesAdapter speakerVoicesListView$VoicesAdapter0, AudioMediaFile audioMediaFile0, Boolean boolean0) {
            return speakerVoicesListView$VoicesAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(audioMediaFile0, boolean0);
        }

        public static void lambda$NuHtW-UFhAYlMySzQYlc4Jzh400(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Boolean boolean0) {
        }

        public static ObservableSource lambda$X-4ku3iecnx1OFRNI6FCgage_o4(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Boolean boolean0) {
        }

        public static void lambda$XsW4zdqoHmC3DJE55y2WyPZEMiE(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Throwable throwable0) {
        }

        public static void lambda$bC5aNuM4q5LgcFYjnyrDXJU7Mss(VoicesAdapter speakerVoicesListView$VoicesAdapter0, int v, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
        }

        public static void lambda$dn2-ota6VvqPcaUNs38VrN_4H3k(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Boolean boolean0) {
        }

        public static void lambda$n5rS9oSmgVhcM_XEW4bUP0urAQA(VoicesAdapter speakerVoicesListView$VoicesAdapter0, View view0, Throwable throwable0) {
        }

        public static void lambda$rL00rojDbkBNmX-GJnsAB7x6LxA(VoicesAdapter speakerVoicesListView$VoicesAdapter0, View view0, Boolean boolean0) {
            speakerVoicesListView$VoicesAdapter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, boolean0);
        }

        public static void lambda$xjYbXue5Z5t1bL_cwKqRg9jdXmc(VoicesAdapter speakerVoicesListView$VoicesAdapter0, Boolean boolean0) {
        }

        private void nx(int v) {
            this.hg(this.dNj.getResources().getString(v));
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        }
    }

    private static final int TIMEOUT;
    private SpeakerState cSL;
    private boolean ccg;
    AccessoryRepository dMP;
    private int dNb;
    private int dNc;
    private boolean dNd;
    private Disposable dNe;
    private VoicesAdapter dNf;
    private CompositeDisposable mCompositeDisposable;
    RecyclerView mMemoRecyclerView;

    public SpeakerVoicesListView(Context context0) {
    }

    public SpeakerVoicesListView(Context context0, AttributeSet attributeSet0) {
    }

    public SpeakerVoicesListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private String Ssssssssss(long v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    static SpeakerState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0, int v) {
    }

    static Disposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0, Disposable disposable0) {
        speakerVoicesListView0.dNe = disposable0;
        return disposable0;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerState speakerState0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0, boolean z) {
    }

    private void Xxxxxxxxxxx(List list0) throws Exception {
    }

    private void aAU() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dMP.abt().aiG().onErrorReturnItem(new ArrayList()).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.SpeakerVoicesListView.kn5iTyxLdEW9fdmO-CIHQD9v_yE(this)));
    }

    private void atQ() {
    }

    public static void lambda$kn5iTyxLdEW9fdmO-CIHQD9v_yE(SpeakerVoicesListView speakerVoicesListView0, List list0) {
    }

    public static void lambda$zNmrBKvcZEvjLkwoCi207onfCKw(SpeakerVoicesListView speakerVoicesListView0, SpeakerState speakerState0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dMP.abt().Zt().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.SpeakerVoicesListView.zNmrBKvcZEvjLkwoCi207onfCKw(this)));
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dNe);
        super.onDetachedFromWindow();
    }
}

