package com.dji.industry.pilot.view.diagnostics;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics;
import com.dji.industry.pilot.injection.components.DaggerObjectComponent;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class DiagnosticsRecyclerView extends RecyclerView {
    class DiagnosticsAdapter extends BaseQuickAdapter {
        private Disposable gKC;
        private Disposable gKD;
        private Handler gKE;
        final DiagnosticsRecyclerView gKF;

        public DiagnosticsAdapter(DiagnosticsRecyclerView diagnosticsRecyclerView0, List list0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
        }

        private Diagnostics Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
            Diagnostics diagnostics1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics0);
            Diagnostics diagnostics2 = this.gKF.gKA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics0);
            if(diagnostics0.apk() == Action.Remove) {
                if(diagnostics1 != null && (diagnostics0.apn())) {
                    this.mData.remove(diagnostics1);
                    this.notifyDataSetChanged();
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics2, diagnostics0.apj());
                return;
            }
            if(diagnostics1 == null) {
                if(diagnostics2 == null || !diagnostics2.equals(diagnostics0)) {
                    this.mData.add(0, diagnostics0);
                }
            }
            else if(!diagnostics1.equals(diagnostics0)) {
                this.mData.remove(diagnostics1);
                this.mData.add(0, diagnostics0);
            }
            if(diagnostics2 == null) {
                if(diagnostics0.apm()) {
                    this.gKF.gKA.Wwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics0);
                }
            }
            else if(!diagnostics2.equals(diagnostics0)) {
                this.gKF.gKA.Wwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics2);
                this.gKF.gKA.Wwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics0);
            }
            diagnostics0.cw(true);
            this.notifyDataSetChanged();
            this.gKE.postDelayed(new -..Lambda.DiagnosticsRecyclerView.DiagnosticsAdapter.OigRUbREISG-xdwVdi5bfCeLkhg(this, diagnostics0), ((long)(diagnostics0.apj() * 1000)));
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, FAQModel fAQModel0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0, int v) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, Diagnostics diagnostics0) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void addData(Object object0) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        }

        private Observable go(String s) {
        }

        public static void lambda$7TMQxnl6ams3m71MuVBVwj2MWHY(DiagnosticsAdapter diagnosticsRecyclerView$DiagnosticsAdapter0, BaseViewHolder baseViewHolder0, FAQModel fAQModel0) {
        }

        public static void lambda$OigRUbREISG-xdwVdi5bfCeLkhg(DiagnosticsAdapter diagnosticsRecyclerView$DiagnosticsAdapter0, Diagnostics diagnostics0) {
        }

        public static void lambda$UWl_8_HUnbWdyUPzfgCwufxQfpg(DiagnosticsAdapter diagnosticsRecyclerView$DiagnosticsAdapter0, Diagnostics diagnostics0) {
        }

        public static void lambda$eqeKl3awbowCIgUSVhO-Ai1e79s(DiagnosticsAdapter diagnosticsRecyclerView$DiagnosticsAdapter0, FAQModel fAQModel0) {
        }

        private boolean mx(String s) {
        }

        @Override  // com.chad.library.adapter.base.BaseQuickAdapter
        public void setOnItemClick(View view0, int v) {
        }
    }

    DiagnosticRepository dct;
    public MessageBoxManager gKA;
    private DiagnosticsAdapter gKB;
    public static final String gKz;
    AircraftInteractor mAircraftInteractor;

    public DiagnosticsRecyclerView(Context context0) {
    }

    public DiagnosticsRecyclerView(Context context0, AttributeSet attributeSet0) {
    }

    public DiagnosticsRecyclerView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void atQ() {
        DaggerObjectComponent.aVx().Kkkk(((PilotApplication)Pandora.getContext().getApplicationContext()).getAppComponent()).aVC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void bQc() {
    }

    public void clearDiagnostics(Boolean boolean0) {
    }

    public Point getContentPositionOnScreen() {
    }

    protected void init() {
    }

    public static void lambda$GO7OJwyY9Qp8CLmiisg7RBWluFo(DiagnosticsRecyclerView diagnosticsRecyclerView0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public void onDetachedFromWindow() {
    }

    public void onShowDiagnostics(Diagnostics diagnostics0) {
    }
}

