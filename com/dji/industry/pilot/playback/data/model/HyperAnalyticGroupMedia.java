package com.dji.industry.pilot.playback.data.model;

import android.graphics.Bitmap;
import com.dji.industry.pandora.media.FileUtils;
import com.dji.industry.pilot.playback.data.MediaStore;
import com.dji.industry.pilot.playback.data.error.DJIErrorException;
import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.log.DJILog;
import dji.sdk.media.MediaFile;
import dji.sdk.media.SuperResInfoBean;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.Subject;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class HyperAnalyticGroupMedia extends HyperAnalyticMedia {
    private DecimalFormat mDecimalFormat;
    private List mMissedMediaList;
    private String mOriginPath;
    private List mSubMediaList;
    private Media mWideMedia;
    private List mZoomMediaList;

    public HyperAnalyticGroupMedia(MediaFile mediaFile0, MediaFetcher mediaFetcher0) {
    }

    private void Ll(long v) throws Exception {
    }

    private void Lll(long v) throws Exception {
    }

    private String Llll(long v) {
    }

    private void QQOOOO(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void QQOOOOO(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.1 implements CompletionCallbackWith {
            final WeakObservableEmitter geM;
            final FetchCompleteCallback geN;
            final HyperAnalyticGroupMedia geU;

            com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.1(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((List)object0));
            }

            public void onSuccess(List list0) {
                ArrayList arrayList0 = new ArrayList();
                HyperAnalyticGroupMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geU, arrayList0);
                for(Object object0: list0) {
                    HyperAnalyticMedia hyperAnalyticMedia0 = new HyperAnalyticMedia(((MediaFile)object0), this.geU.getMediaFetcher());
                    PlaybackUtils.LOGD(("hyper media namekey=" + hyperAnalyticMedia0.getOriginName() + " folder exist=" + this.geU.isOriginExist()));
                    if(this.geU.isOriginExist()) {
                        String s = MediaStore.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hyperAnalyticMedia0.getOriginName(), new File(this.geU.getOriginPath()));
                        PlaybackUtils.LOGD(("hyper media namekey=" + hyperAnalyticMedia0.getOriginName() + " path=" + s));
                        if(s != null) {
                            hyperAnalyticMedia0.setOriginPath(s);
                        }
                    }
                    HyperAnalyticGroupMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geU).add(hyperAnalyticMedia0);
                }
                HyperAnalyticGroupMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geU, new ArrayList(HyperAnalyticGroupMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geU)));
                this.geU.mWideMedia = (Media)HyperAnalyticGroupMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geU).remove(0);
                this.geM.onNext(HyperAnalyticGroupMedia.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geU));
                this.geM.onComplete();
                this.geN.onComplete();
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, DJIError dJIError0) {
        if(dJIError0 == null) {
            weakObservableEmitter0.onNext(this.getMediaFile().getSuperResInfoBean());
            weakObservableEmitter0.onComplete();
        }
        else {
            weakObservableEmitter0.onError(new DJIErrorException(dJIError0));
        }
        fetchCompleteCallback0.onComplete();
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, List list0) throws Exception {

        class com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.2 implements ObservableOnSubscribe {
            final File cPv;
            long cTa;
            long geR;
            List geS;
            final HyperAnalyticGroupMedia geU;
            int index;

            com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.2(File file0) {
                HyperAnalyticGroupMedia.this = hyperAnalyticGroupMedia0;
                this.cPv = file0;
                super();
                this.index = 0;
                this.geS = new ArrayList();
            }

            private void QQOOOOOO(ObservableEmitter observableEmitter0) throws Exception {
            }

            private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressModel progressModel0) throws Exception {
                return progressModel0.bAb() == State.SUCCESS;
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressModel progressModel0) throws Exception {
                this.geR += progressModel0.getTotal();
            }

            private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Media media0) throws Exception {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, ProgressModel progressModel0) throws Exception {
            }

            private boolean bAa() throws Exception {
            }

            public static boolean lambda$-ZWkcH0Ssijgjph1f8y6XQwDPBw(com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.2 hyperAnalyticGroupMedia$20) {
                return hyperAnalyticGroupMedia$20.bAa();
            }

            public static ObservableSource lambda$LddpedSkJb_u4NOE61KNx7PRYhM(File file0, Media media0) {
            }

            public static void lambda$M71mP1ode8bh2MffUDgR1Oljhko(com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.2 hyperAnalyticGroupMedia$20, ProgressModel progressModel0) {
            }

            public static boolean lambda$SdvDLqaNcw_xZjcx-tbwTjgNTqM(ProgressModel progressModel0) {
            }

            public static void lambda$d4aQ5G4b5PInEbS4BtJxMNAANQE(com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.2 hyperAnalyticGroupMedia$20, ObservableEmitter observableEmitter0) {
            }

            public static void lambda$rfHxXHDJT3UjzZ0lDobVO8FP9rs(com.dji.industry.pilot.playback.data.model.HyperAnalyticGroupMedia.2 hyperAnalyticGroupMedia$20, ObservableEmitter observableEmitter0, ProgressModel progressModel0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompositeDisposable compositeDisposable0) throws Exception {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, List list0, List list1, int v, Subject subject0, CompositeDisposable compositeDisposable0, Throwable throwable0) throws Exception {
        DJILog.e(("checkIfMediaMissed " + media0.getName() + " throwable=" + throwable0.getMessage()), new Object[0]);
        list0.add(media0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list1, v + 1, list0, subject0, compositeDisposable0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, List list1, Subject subject0, CompositeDisposable compositeDisposable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, List list1, Subject subject0, CompositeDisposable compositeDisposable0, Bitmap bitmap0) throws Exception {
    }

    private ObservableSource bI(List list0) throws Exception {
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList(this.mZoomMediaList);
        CompositeDisposable compositeDisposable0 = new CompositeDisposable();
        BehaviorSubject behaviorSubject0 = BehaviorSubject.ekQ();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList1, 0, arrayList0, behaviorSubject0, compositeDisposable0);
        return behaviorSubject0.hide().doOnDispose(new -..Lambda.HyperAnalyticGroupMedia.a2wJzWXKdDr8UMnv2LHy2gdxgmI(compositeDisposable0));
    }

    private static Boolean bJ(List list0) throws Exception {
    }

    private ObservableSource bK(List list0) throws Exception {
    }

    private ObservableSource bL(List list0) throws Exception {
    }

    private ObservableSource bM(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean canDownload() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean canEdit() {
        return false;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public Observable download(File file0) {
        return this.fetchSubMediaList().flatMap(new -..Lambda.HyperAnalyticGroupMedia.SuHyiz-dKK83xQ-tSgcxl1NRDlQ(this)).flatMap(new -..Lambda.HyperAnalyticGroupMedia.mHGPFGozWFiIrMYXkmvIL6xlY-4(this, file0));
    }

    public Observable fetchHyperAnalyticInfo() {
    }

    public Observable fetchMissedMediaList() {
    }

    public Observable fetchSubMediaList() {
    }

    public String getHyperAnalyticGroupNameKey() {
    }

    public SuperResInfoBean getHyperAnalyticInfo() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public String getMediaTypeName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public String getOriginName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public String getOriginPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public Observable getPreview() {
    }

    public List getSubMediaList() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public Observable getThumbnail() {
    }

    public Media getWideMedia() {
    }

    public int getZoomMediaCount() {
        return this.getMediaFile().getGroupNum();
    }

    public List getZoomMediaList() {
        return this.mZoomMediaList;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean isDownloadSupported() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean isGroupMedia() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean isOriginExist() {
        return this.mOriginPath != null && (FileUtils.X(this.mOriginPath));
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean isPreviewExist() {
    }

    public Observable isSubImagesExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public boolean isThumbnailExist() {
        return this.mWideMedia == null ? false : this.mWideMedia.isThumbnailExist();
    }

    public static void lambda$-Tu4dMXc7pgAstBtC9V7-fwF5iE(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, long v) {
    }

    public static void lambda$5x9y3a_4h9l5U8znecDRPd6W3gc(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0, DJIError dJIError0) {
        hyperAnalyticGroupMedia0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(weakObservableEmitter0, fetchCompleteCallback0, dJIError0);
    }

    public static void lambda$CLi9E0pad3y1-yVOQpopal2kFTk(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
        hyperAnalyticGroupMedia0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(weakObservableEmitter0, fetchCompleteCallback0);
    }

    public static void lambda$ErYB9RPCV13an1NeTn6mYBbQDr0(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, ObservableEmitter observableEmitter0) {
    }

    public static ObservableSource lambda$SuHyiz-dKK83xQ-tSgcxl1NRDlQ(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) {
    }

    public static void lambda$XCM0kEtCOVK2bIFTtlP2HRbaa3Y(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, WeakObservableEmitter weakObservableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$_7ctOPkVka6MInuS46arw830KT0(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0, int v, List list1, Subject subject0, CompositeDisposable compositeDisposable0, Bitmap bitmap0) {
    }

    public static void lambda$a2wJzWXKdDr8UMnv2LHy2gdxgmI(CompositeDisposable compositeDisposable0) {
    }

    public static ObservableSource lambda$gaULFSQ-zluys_etnMvEnQNvWTA(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) {
    }

    public static void lambda$h2msXfwusOr_GpvsTipRnjdoUSE(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, Media media0, List list0, List list1, int v, Subject subject0, CompositeDisposable compositeDisposable0, Throwable throwable0) {
        hyperAnalyticGroupMedia0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(media0, list0, list1, v, subject0, compositeDisposable0, throwable0);
    }

    public static ObservableSource lambda$mHGPFGozWFiIrMYXkmvIL6xlY-4(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, File file0, List list0) {
        return hyperAnalyticGroupMedia0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, list0);
    }

    public static void lambda$mVC12xfGZ8QIea_S67wCxHWC0aQ(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, ObservableEmitter observableEmitter0) {
    }

    public static ObservableSource lambda$nJS9vB79_zJQhAKZClE_pMsNzBU(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) {
    }

    public static Boolean lambda$pV9ed8YjveXRxWHW2ZkFl63DeNE(List list0) {
    }

    public static void lambda$roeMYWFagNXeMJg1Ubg7XyR92PM(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, long v) {
        hyperAnalyticGroupMedia0.Lll(v);
    }

    public static ObservableSource lambda$vviHRaIx3nKG0qKJumfPzKPfoX0(HyperAnalyticGroupMedia hyperAnalyticGroupMedia0, List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public void setIsLastFile(boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    public void setOriginPath(String s) {
        this.mOriginPath = s;
    }
}

