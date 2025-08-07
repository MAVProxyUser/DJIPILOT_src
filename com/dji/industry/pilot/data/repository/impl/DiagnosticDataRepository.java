package com.dji.industry.pilot.data.repository.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.dji.diagnostic.DiagnosticManager;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.diagnostic.log.manager.callback.LogHistoryCallback;
import com.dji.diagnostic.log.manager.callback.LogInfoListCallback;
import com.dji.diagnostic.log.manager.callback.LogSizeCallback;
import com.dji.diagnostic.log.processor.LogAutoProcessCallback;
import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback;
import com.dji.diagnostic.log.processor.download.task.DownloadTask;
import com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback;
import com.dji.diagnostic.util.DiagnosticUtil;
import com.dji.diagnostic.util.QRCodeUtil;
import com.dji.industry.pilot.data.exception.DiagnosticErrorException;
import com.dji.industry.pilot.data.model.LogDownloadingType;
import com.dji.industry.pilot.data.model.LogInfoModel;
import com.dji.industry.pilot.data.model.LogInfoProgressModel;
import com.dji.industry.pilot.data.model.LogUploadResultModel;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.domain.model.User;
import dji.common.error.DJIError;
import dji.common.log.LogCmdReceiver;
import dji.common.product.Model;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DiagnosticDataRepository extends ComponentDataRepository implements DiagnosticRepository {
    private DiagnosticManager cQC;

    public DiagnosticDataRepository(DiagnosticManager diagnosticManager0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public void Illl(Context context0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Illllll(List list0) {
    }

    private void Illllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
        if(!observableEmitter0.isDisposed()) {
            observableEmitter0.onNext(this.cQC.Nj().No());
            observableEmitter0.onComplete();
        }
    }

    private void Illlllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illlllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.7 implements LogHistoryCallback {
            final ObservableEmitter cBN;
            final DiagnosticDataRepository cQD;

            com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.7(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogHistoryCallback
            public void Kkkkkkkkkkkkkkkkkk(List list0) {
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogHistoryCallback
            public void Oi() {
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogHistoryCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }
        }

    }

    private void Illllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Illlllllllllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private List Kkkkkkkkkkkkkkk(File file0) {
    }

    private Bitmap R(View view0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {

        class com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.1 implements Function {
            final DiagnosticDataRepository cQD;

            com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.1(DiagnosticDataRepository diagnosticDataRepository0) {
            }

            public CompletableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {
        observableEmitter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.DiagnosticDataRepository.HSIDXldCZoYqwzu73HMgI1UNoNs(this));
        this.cQC.Nk().Od().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LogInfoListCallback(observableEmitter0) {
            final ObservableEmitter cBN;
            final DiagnosticDataRepository cQD;

            @Override  // com.dji.diagnostic.log.manager.callback.LogInfoListCallback
            public void Kkkkkkkkkkkkkkkkk(List list0) {
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogInfoListCallback
            public void Oj() {
                this.cQD.ff("getLogInformations start");
                LogInfoProgressModel logInfoProgressModel0 = new LogInfoProgressModel();
                logInfoProgressModel0.progress = 0;
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(logInfoProgressModel0);
                }
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogInfoListCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
                this.cQD.ff("getLogInformations failed: " + dJIError0.getDescription());
                if(!this.cBN.isDisposed()) {
                    DiagnosticErrorException diagnosticErrorException0 = new DiagnosticErrorException(dJIError0);
                    this.cBN.onError(diagnosticErrorException0);
                }
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogInfoListCallback
            public void ff(int v) {
                LogInfoProgressModel logInfoProgressModel0 = new LogInfoProgressModel();
                logInfoProgressModel0.progress = v;
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(logInfoProgressModel0);
                }
            }
        }, z);
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
        if(!observableEmitter0.isDisposed()) {
            observableEmitter0.onNext(this.cQC.Nj().bN(s));
            observableEmitter0.onComplete();
        }
    }

    private Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogCmdReceiver logCmdReceiver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModuleModel moduleModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
        if(!observableEmitter0.isDisposed()) {
            observableEmitter0.onNext(this.cQC.Nj().bM(s));
            observableEmitter0.onComplete();
        }
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.4 implements LogDownloadCallback {
            final ObservableEmitter cBN;
            final DiagnosticDataRepository cQD;
            final LogProcessModel cQF;

            com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.4(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0, LogProcessModel logProcessModel0) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void Uuuuuuuuu(int v, int v1) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadTask downloadTask0) {
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void onDownloadFailed(DJIError dJIError0) {
                if(!this.cBN.isDisposed()) {
                    DiagnosticDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cQD).Nk().Oe().Ow();
                    this.cQD.ff("download failed: " + dJIError0.getDescription());
                    DiagnosticErrorException diagnosticErrorException0 = new DiagnosticErrorException(dJIError0);
                    this.cBN.onError(diagnosticErrorException0);
                }
            }

            @Override  // com.dji.diagnostic.log.processor.download.callback.LogDownloadCallback
            public void onDownloadSuccess() {
            }
        }

    }

    static DiagnosticManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticDataRepository diagnosticDataRepository0) {
    }

    static Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticDataRepository diagnosticDataRepository0, LogCmdReceiver logCmdReceiver0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, LogUploadResultModel logUploadResultModel0, SingleEmitter singleEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0, SingleEmitter singleEmitter0) throws Exception {
        if(!singleEmitter0.isDisposed()) {
            List list0 = DiagnosticUtil.Kkkkkkkkkkk(fAQModel0.action);
            if(list0.isEmpty()) {
                singleEmitter0.onSuccess(LogDownloadingType.UNKNOWN);
            }
            if(!list0.contains(LogCmdReceiver.PIGEON_GND)) {
                singleEmitter0.onSuccess(LogDownloadingType.DOWNLOADING_TYPE_NO_RC);
                return;
            }
            list0.remove(LogCmdReceiver.PIGEON_GND);
            list0.remove(LogCmdReceiver._3399);
            list0.remove(LogCmdReceiver.APP);
            singleEmitter0.onSuccess((list0.size() <= 0 ? LogDownloadingType.DOWNLOADING_TYPE_ONLY_RC : LogDownloadingType.DOWNLOADING_TYPE_BOTH));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModuleModel moduleModel0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.5 implements LogAutoProcessCallback {
            final ObservableEmitter cBN;
            final DiagnosticDataRepository cQD;

            com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.5(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
            }

            @Override  // com.dji.diagnostic.log.processor.LogAutoProcessCallback
            public void Wwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
            }

            @Override  // com.dji.diagnostic.log.processor.LogAutoProcessCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            @Override  // com.dji.diagnostic.log.processor.LogAutoProcessCallback
            public void onSuccess(String s) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProcessModel logProcessModel0, List list0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.6 implements LogUploadCallback {
            final ObservableEmitter cBN;
            final DiagnosticDataRepository cQD;
            final LogProcessModel cQF;

            com.dji.industry.pilot.data.repository.impl.DiagnosticDataRepository.6(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0, LogProcessModel logProcessModel0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void OC() {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void Uuuuuuuu(int v, int v1) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }

            @Override  // com.dji.diagnostic.log.processor.upload.callback.LogUploadCallback
            public void bV(String s) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0, ObservableEmitter observableEmitter0) throws Exception {
        if(!observableEmitter0.isDisposed()) {
            observableEmitter0.onNext(this.cQC.Nj().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(model0));
            observableEmitter0.onComplete();
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, ObservableEmitter observableEmitter0) throws Exception {
        Bitmap bitmap0 = QRCodeUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, v1);
        if(!observableEmitter0.isDisposed()) {
            observableEmitter0.onNext(bitmap0);
            observableEmitter0.onComplete();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, FAQModel fAQModel0, List list0, ObservableEmitter observableEmitter0) throws Exception {
        this.cQC.Nk().Od().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, z1, fAQModel0, list0, new LogSizeCallback(list0, observableEmitter0) {
            final ObservableEmitter cBN;
            final DiagnosticDataRepository cQD;
            final List cQE;

            {
                DiagnosticDataRepository.this = diagnosticDataRepository0;
                this.cQE = list0;
                this.cBN = observableEmitter0;
                super();
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogSizeCallback
            public void Wwwwwwwwwwwwwwwwwwwwww(Map map0) {
                DiagnosticDataRepository.this.ff("getLogSize success");
                LogInfoModel logInfoModel0 = new LogInfoModel();
                logInfoModel0.bYb = this.cQE;
                logInfoModel0.logNameSizeMap = map0;
                Iterator iterator0 = map0.values().iterator();
                long v;
                for(v = 0L; iterator0.hasNext(); v += (long)(((Long)object0))) {
                    Object object0 = iterator0.next();
                }
                logInfoModel0.cMa = (int)(v / 0x400L / 0x400L);
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(logInfoModel0);
                    this.cBN.onComplete();
                }
            }

            @Override  // com.dji.diagnostic.log.manager.callback.LogSizeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
            }
        });
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0, File file0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, FAQModel fAQModel0, List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModel logUploadResultModel0, View view0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable aZ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable acS() {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable acT() {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable acU() {
        return Observable.create(new -..Lambda.DiagnosticDataRepository.QiZaEHWAclUOJ1hUOS3XEO3QhWg(this));
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable acV() {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable acW() {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable acX() {
    }

    private void ahV() throws Exception {
    }

    private void ahW() throws Exception {
    }

    private void ahX() throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable eL(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable eM(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.DiagnosticRepository
    public Observable eN(String s) {
    }

    private void ff(String s) {
    }

    public static void lambda$8wocwgmH4gsKJL3VO2aqKrCvs88(DiagnosticDataRepository diagnosticDataRepository0) {
    }

    public static void lambda$9eEjgDGPSL1dhZlfCmjE-eufj9A(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$BKefFAce4QKvu3Wkqyj3mlNhBBc(DiagnosticDataRepository diagnosticDataRepository0, LogProcessModel logProcessModel0, List list0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$FL2_4FXzY_VmhEBnylYrBd-1up4(DiagnosticDataRepository diagnosticDataRepository0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$HSIDXldCZoYqwzu73HMgI1UNoNs(DiagnosticDataRepository diagnosticDataRepository0) {
    }

    public static void lambda$QiZaEHWAclUOJ1hUOS3XEO3QhWg(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$X4t6RprrAi5N1xnhIx4dWV0ECYg(DiagnosticDataRepository diagnosticDataRepository0, View view0, LogUploadResultModel logUploadResultModel0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$Y6qKyDJIQhVZNOSRAT1w2JAms9U(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$YFZgIlcPTqs7yzwey4BPDwnszM8(DiagnosticDataRepository diagnosticDataRepository0, ModuleModel moduleModel0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$YzwvNwwisic62BPyFUyvmicUsbM(DiagnosticDataRepository diagnosticDataRepository0, Model model0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$cw0gDRX2PjqnXWbRYvY5KJUOHQI(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
        diagnosticDataRepository0.Illllllllllllllllll(observableEmitter0);
    }

    public static void lambda$dz-WAp6LwJOMZ_jtFj3Zpr4Ghns(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$hCL_3z5iYsTeIHMlfHeHpcKLaWc(DiagnosticDataRepository diagnosticDataRepository0, String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$kw0NS25vWAyqcNGSpOCm1Mew5Qw(DiagnosticDataRepository diagnosticDataRepository0) {
        diagnosticDataRepository0.ahW();
    }

    public static void lambda$l_cxy1mjhqwCJh5LPfprMmUA7jU(DiagnosticDataRepository diagnosticDataRepository0, String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$n6dnI1hTIsL2Zz0OtNBMJtUkiQY(DiagnosticDataRepository diagnosticDataRepository0, List list0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$nLos7U9bScAiKksvBWQByg9UKWE(DiagnosticDataRepository diagnosticDataRepository0, ObservableEmitter observableEmitter0) {
        diagnosticDataRepository0.Illlllllllllllllllll(observableEmitter0);
    }

    public static void lambda$ngWc5eEqE_zL1jIYSbcNtqsL2vY(DiagnosticDataRepository diagnosticDataRepository0, String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$nicvO8NqN4qvQEvzkIYuieATJkU(DiagnosticDataRepository diagnosticDataRepository0, LogProcessModel logProcessModel0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$r_oAhLIDJGr-yuF7PGbrzqxd_4g(String s, int v, int v1, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$sRNKa0g3WFLa0dNZt2DYQfb-U7o(FAQModel fAQModel0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$u36WBB2SfRfqZn50EtyUv0P92B0(DiagnosticDataRepository diagnosticDataRepository0, LogProcessModel logProcessModel0, ObservableEmitter observableEmitter0) {
        diagnosticDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logProcessModel0, observableEmitter0);
    }

    public static void lambda$xiNgjDVzYWRekF48WNhGJ7VPXhM(DiagnosticDataRepository diagnosticDataRepository0, boolean z, boolean z1, FAQModel fAQModel0, List list0, ObservableEmitter observableEmitter0) {
    }
}

