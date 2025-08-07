package com.dji.industry.pilot.playback;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferListener;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferObserver;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferState;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferUtility;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.model.AWSCognitoInfo;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.media.Album;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.sdk.media.MediaManager.FileListState;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PlayBackPresenter implements Presenter {
    private static final String TAG;
    private String bpW;
    private CompositeDisposable csJ;
    FlightControllerInteractor csP;
    private int current;
    AccessoryRepository dMP;
    FlightHubInteractor dQJ;
    AirLinkInteractor dYJ;
    CameraInteractor dzs;
    MediaRepository eTY;
    private boolean eyD;
    private boolean gcA;
    private static final ObjectMetadata gcs;
    public static final String gct;
    public static final String gcu;
    private static final File gcv;
    private static ArrayList gcw;
    private static Map gcx;
    private float gcy;
    View gcz;
    private Context mContext;
    private String mSn;

    static {
    }

    public PlayBackPresenter(Context context0) {
    }

    private void Kkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkk(Float float0) throws Exception {
    }

    private void Mmm(Throwable throwable0) throws Exception {
    }

    private void Mmmm(Throwable throwable0) throws Exception {
    }

    private void Mmmmm(Throwable throwable0) throws Exception {
        this.gcz.byc();
    }

    private void Mmmmmm(Throwable throwable0) throws Exception {
    }

    private void Mmmmmmm(Throwable throwable0) throws Exception {
        this.gcz.byc();
    }

    private static Boolean Mmmmmmmm(Throwable throwable0) throws Exception {
    }

    private static StorageLocation Sss(Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private static Album Wwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
        this.eTY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getCameraIndex(), media0);
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private static DownloadingModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Throwable throwable0) throws Exception {
        LogUtil.e("downloadMedia", throwable0.getMessage() + " " + media0.getMimeType());
        DownloadingModel downloadingModel0 = new DownloadingModel();
        downloadingModel0.cS(throwable0.getMessage());
        return downloadingModel0;
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0) {
    }

    private static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Throwable throwable0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListState mediaManager$FileListState0) throws Exception {
    }

    private TransferObserver Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Team team0, String s, Media media0, TransferUtility transferUtility0) throws Exception {
    }

    private Album Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Album album0) throws Exception {
    }

    private static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Throwable throwable0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z, Boolean boolean0) throws Exception {
        return this.eTY.Wwwwwwwwwwwwwwwwwwwwwwwwww(cameraIndex0, z).observeOn(AndroidSchedulers.eiu()).map(new -..Lambda.PlayBackPresenter.FSJ3Hvnki_sksdXtytZkMFFPmL0(this, cameraIndex0));
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Album album0) throws Exception {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Team team0, String s) {
    }

    static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, Media media0, Team team0, String s) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TransferUtility transferUtility0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, DownloadingModel downloadingModel0) throws Exception {
        if(downloadingModel0.isSuccess()) {
            String[] arr_s = media0.getName().split("\\.");
            if(arr_s.length > 1) {
                String s = arr_s[arr_s.length - 1];
                Intent intent0 = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent0.setData(Uri.fromFile(new File(this.getCachePath() + media0.getLocalName() + "." + s)));
                this.mContext.sendBroadcast(intent0);
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, ObservableEmitter observableEmitter0, TransferObserver transferObserver0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlowableEmitter flowableEmitter0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, TransferObserver transferObserver0) {

        class com.dji.industry.pilot.playback.PlayBackPresenter.2 implements TransferListener {
            final ObservableEmitter cBN;
            final DownloadingModel cPx;
            final PlayBackPresenter gcC;

            com.dji.industry.pilot.playback.PlayBackPresenter.2(PlayBackPresenter playBackPresenter0, DownloadingModel downloadingModel0, ObservableEmitter observableEmitter0) {
            }

            @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onError(int v, Exception exception0) {
            }

            @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onProgressChanged(int v, long v1, long v2) {
            }

            @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferListener
            public void onStateChanged(int v, TransferState transferState0) {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Media media0, FlowableEmitter flowableEmitter0, Media media1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FlowableEmitter flowableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, boolean z, Team team0) {

        class com.dji.industry.pilot.playback.PlayBackPresenter.1 implements Function {
            final Team gcB;
            final PlayBackPresenter gcC;

            com.dji.industry.pilot.playback.PlayBackPresenter.1(PlayBackPresenter playBackPresenter0, Team team0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
                LogUtil.e("Luca", "upload " + media0.getPreview() + " " + media0.getFile().getAbsolutePath());
                return PlayBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gcC, media0, this.gcB, "pic").ehB().flatMap(new Function() {
                    final com.dji.industry.pilot.playback.PlayBackPresenter.1 gcD;

                    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransferObserver transferObserver0, ObservableEmitter observableEmitter0) throws Exception {
                    }

                    public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TransferObserver transferObserver0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TransferObserver)object0));
                    }

                    public static void lambda$UycOtgxIfe9UCd735n47KjwBOqU(com.dji.industry.pilot.playback.PlayBackPresenter.1.1 playBackPresenter$1$10, TransferObserver transferObserver0, ObservableEmitter observableEmitter0) {
                        playBackPresenter$1$10.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(transferObserver0, observableEmitter0);
                    }
                });
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private Observable X(CameraIndex cameraIndex0) {
    }

    private Observable Y(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Single aOw() {
        return this.dQJ.afd().fF(new ArrayList()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean aZG() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean apH() {
    }

    private void bbD() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable by(List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean byA() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public int byB() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean byC() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean byD() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable byE() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean byF() {
    }

    private void byK() {
    }

    private void byL() {
    }

    private Single byM() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void byo() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void byt() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Observable byu() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public ArrayList byv() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public int byw() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public Album byx() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void byy() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean byz() {
        return this.dQJ.aoI();
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void bz(List list0) {
    }

    private void cp(Boolean boolean0) throws Exception {
    }

    private void cq(Boolean boolean0) throws Exception {
    }

    private void gV(String s) throws Exception {
        this.mSn = s;
    }

    private String getCachePath() {
        return "/sdcard/DJI/DJIPilot/medias/";
    }

    private CameraIndex getCameraIndex() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public boolean isDownloadSupported() {
        return this.eTY.Zzzz(CameraIndex.find(this.byB()));
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void kh(boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void ki(boolean z) {
    }

    private Single kj(boolean z) {

        class com.dji.industry.pilot.playback.PlayBackPresenter.3 implements Function {
            final PlayBackPresenter gcC;

            com.dji.industry.pilot.playback.PlayBackPresenter.3(PlayBackPresenter playBackPresenter0) {
            }

            public SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AWSCognitoInfo aWSCognitoInfo0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    public static void lambda$-u4YSeLuYqqQRgORACTTVA2Be3c(PlayBackPresenter playBackPresenter0, Float float0) {
    }

    public static void lambda$-x4zGkMhCxWRAz1NMUFzei9ojmE(PlayBackPresenter playBackPresenter0, Boolean boolean0) {
        playBackPresenter0.cp(boolean0);
    }

    public static void lambda$0YCKKRhaCGPjlpXuX4vQ1GkS-Vs(PlayBackPresenter playBackPresenter0, Album album0) {
    }

    public static void lambda$0oyNA6nx9Mi7LcV5SQdP2trGyY8(PlayBackPresenter playBackPresenter0, Boolean boolean0) {
    }

    public static void lambda$5gH4-zWnlNhAscOwaBeHSLXfS7w(PlayBackPresenter playBackPresenter0, Throwable throwable0) {
        playBackPresenter0.Mmmm(throwable0);
    }

    public static void lambda$9FYMPejoKQfRmnoa8tILDt0zNAA(PlayBackPresenter playBackPresenter0, Album album0) {
        playBackPresenter0.Wwwwwwwwwwwwwwwwwwwwwwww(album0);
    }

    public static void lambda$CBKgZcH6fyyNrXPpizT8Ylqhawc(PlayBackPresenter playBackPresenter0, Media media0, DownloadingModel downloadingModel0) {
    }

    public static void lambda$DJCyLZY2UCiykq_MHfutsh0-pIQ(PlayBackPresenter playBackPresenter0, Throwable throwable0) {
    }

    public static Album lambda$FSJ3Hvnki_sksdXtytZkMFFPmL0(PlayBackPresenter playBackPresenter0, CameraIndex cameraIndex0, Album album0) {
    }

    public static ObservableSource lambda$Gg5TAzTAhMC64-OpiWwOj0xqEek(PlayBackPresenter playBackPresenter0, CameraIndex cameraIndex0, boolean z, Boolean boolean0) {
    }

    public static void lambda$HuPRuSavwaeuUSl2Kj_7AQNGtkA(PlayBackPresenter playBackPresenter0, Album album0) {
    }

    public static DownloadingModel lambda$J9spYJnSMxVytvVR8ve6cXQ-GHE(Media media0, Throwable throwable0) {
    }

    public static StorageLocation lambda$KRtpEv7ZYKOEt-40NugLWhS8OmI(Integer integer0) {
    }

    public static void lambda$RfP-pOa17hs-sK0gB5kYN8biUt8(PlayBackPresenter playBackPresenter0, List list0, FlowableEmitter flowableEmitter0) {
    }

    public static void lambda$SFw2vvFxVq2l0pl86cSDyCNoJro(PlayBackPresenter playBackPresenter0, String s) {
    }

    public static ObservableSource lambda$T0x6CHB6aruXVo5i18AQdNaDCLo(PlayBackPresenter playBackPresenter0, Album album0) {
        return playBackPresenter0.Wwwwwwwwwwwwwwwwwwwwwww(album0);
    }

    public static TransferObserver lambda$VJq1ATHDpIDPGd07bm5u6gXVuz0(PlayBackPresenter playBackPresenter0, Team team0, String s, Media media0, TransferUtility transferUtility0) {
    }

    public static ObservableSource lambda$Vayty1HIkJbeNz-Qqgrdo9Z4TQk(PlayBackPresenter playBackPresenter0, CameraIndex cameraIndex0, Boolean boolean0) {
    }

    public static ObservableSource lambda$XA0ZMY_O20EapLTHmRc3KDEUR9k(PlayBackPresenter playBackPresenter0, boolean z, Album album0) {
    }

    public static void lambda$XU-H-XfvpqB5FCXFkv2hWkbxW5k(PlayBackPresenter playBackPresenter0, Throwable throwable0) {
    }

    public static void lambda$YFl8vbEB-5Xh0fcSm_B9qTx6nt8(int v, TransferUtility transferUtility0) {
    }

    public static void lambda$bPaJf8pv06fwgs6nJpxI1-05Wj0(PlayBackPresenter playBackPresenter0, Album album0) {
    }

    public static void lambda$baE7LWx7bVoPmtXqzQdeq8OckTs(List list0, Media media0, FlowableEmitter flowableEmitter0, Media media1) {
    }

    public static Media lambda$fksMsdti9DZWF_HtpRR9rdJPurw(Media media0, Throwable throwable0) {
    }

    public static void lambda$j0H65ljNzBMpWnJRupq1GphErRU(PlayBackPresenter playBackPresenter0, List list0, List list1) {
    }

    public static void lambda$kdGnQzgfqiZeJuyVoYhloQQm4pE(FlowableEmitter flowableEmitter0, Throwable throwable0) {
        PlayBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flowableEmitter0, throwable0);
    }

    public static boolean lambda$lhV1ylg3J9D6bl0puvQFJkkQqxk(FileListState mediaManager$FileListState0) {
    }

    public static void lambda$nSlhhheJw2wbL5cULYcADAKb7gw(PlayBackPresenter playBackPresenter0, Throwable throwable0) {
    }

    public static Boolean lambda$uj2wCnG8reUim9D4ftbngJf800Y(Throwable throwable0) {
    }

    public static Album lambda$w0FYP4KMMfw4kYCQvpgbDjmFgLk(Album album0) {
    }

    public static void lambda$wTZUULlKCM4VC9XJDNnHk2-LRK0(PlayBackPresenter playBackPresenter0, Throwable throwable0) {
    }

    public static Media lambda$zVFgTci3Xn6NHlLr0E4qNMdehVA(Media media0, Throwable throwable0) {
    }

    public void onEventNetChange(Integer integer0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.bbD();
        RxBus.aWN().register(this);
        this.byK();
        this.csJ.Wwwwwwwwwwwwwwwwwwwwwwww(this.csP.aed().onErrorReturnItem("N/A").subscribe(new -..Lambda.PlayBackPresenter.SFw2vvFxVq2l0pl86cSDyCNoJro(this)));
        this.eyD = false;
        this.dMP.abt().bL(false);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void uJ(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.PlayBackContract$Presenter
    public void uK(int v) {
    }
}

