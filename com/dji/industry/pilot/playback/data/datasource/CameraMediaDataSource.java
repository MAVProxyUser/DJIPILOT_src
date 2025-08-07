package com.dji.industry.pilot.playback.data.datasource;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.playback.data.error.DJIErrorException;
import com.dji.industry.pilot.playback.data.fetcher.FetchCompleteCallback;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher.FetchRunnable;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher;
import com.dji.industry.pilot.playback.data.model.DroneMedia;
import com.dji.industry.pilot.playback.data.model.GroupMedia;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.PhotoGroupType;
import com.dji.industry.pilot.playback.data.model.WeakCompletableEmitter;
import com.dji.industry.pilot.playback.data.model.WeakSingleEmitter;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.sdk.camera.Camera;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.MediaManager;
import dji.sdk.media.order.MediaRequest;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.tsz.afinal.FinalDb;

public class CameraMediaDataSource implements MediaDataSource {
    private FinalDb cPg;
    private MediaManager gev;
    private Camera gew;
    private String gex;
    private List gey;
    private Context mContext;
    private boolean mHighQualityPreviewDownload;
    private MediaFetcher mMediaFetcher;

    public CameraMediaDataSource(Context context0, MediaManager mediaManager0, MediaFetcher mediaFetcher0) {
    }

    private void Kkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
        singleEmitter0.onSuccess(this.gev.dOM());
    }

    private void Kkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {

        class com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.2 implements CompletionCallbackWith {
            final SingleEmitter ewS;
            final CameraMediaDataSource geB;

            com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.2(CameraMediaDataSource cameraMediaDataSource0, SingleEmitter singleEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                this.ewS.onSuccess("Default");
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
                CameraMediaDataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.geB, s);
                this.ewS.onSuccess(s);
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    private String Kkkkkkkkkkkkkkkkkkkkkkk(Class class0) {
    }

    private void Llllllll(long v) throws Exception {
    }

    private void Lllllllll(long v) throws Exception {
        this.mMediaFetcher.remove(v);
    }

    private void Llllllllll(long v) throws Exception {
    }

    private void Wwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private GroupMedia Wwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    private GroupMedia Wwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0) throws Exception {

        class com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.3 implements CompletionCallbackWithTwoParam {
            final CameraMediaDataSource geB;
            final List geD;
            final WeakSingleEmitter geE;

            com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.3(CameraMediaDataSource cameraMediaDataSource0, List list0, WeakSingleEmitter weakSingleEmitter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJICameraError dJICameraError0) {
                ArrayList arrayList0 = new ArrayList();
                if(list0 != null) {
                    Iterator iterator0 = list0.iterator();
                label_3:
                    while(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        MediaFile mediaFile0 = (MediaFile)object0;
                        Iterator iterator1 = this.geD.iterator();
                        while(true) {
                        label_7:
                            if(!iterator1.hasNext()) {
                                continue label_3;
                            }
                            Object object1 = iterator1.next();
                            DroneMedia droneMedia0 = (DroneMedia)(((Media)object1));
                            if(!droneMedia0.getMediaFile().equals(mediaFile0)) {
                                goto label_7;
                            }
                            arrayList0.add(droneMedia0);
                        }
                    }
                }
                this.geE.onSuccess(arrayList0);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onFailure(DJIError dJIError0) {
                DJIErrorException dJIErrorException0 = new DJIErrorException(dJIError0);
                this.geE.onError(dJIErrorException0);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onSuccess(Object object0, Object object1) {
            }
        }


        class com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.4 implements CompletionCallbackWithTwoParam {
            final CameraMediaDataSource geB;
            final List geD;
            final WeakSingleEmitter geE;

            com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.4(CameraMediaDataSource cameraMediaDataSource0, List list0, WeakSingleEmitter weakSingleEmitter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJICameraError dJICameraError0) {
                ArrayList arrayList0 = new ArrayList();
                if(list0 != null) {
                    Iterator iterator0 = list0.iterator();
                label_3:
                    while(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        MediaFile mediaFile0 = (MediaFile)object0;
                        Iterator iterator1 = this.geD.iterator();
                        while(true) {
                        label_7:
                            if(!iterator1.hasNext()) {
                                continue label_3;
                            }
                            Object object1 = iterator1.next();
                            DroneMedia droneMedia0 = (DroneMedia)(((Media)object1));
                            if(!droneMedia0.getMediaFile().equals(mediaFile0)) {
                                goto label_7;
                            }
                            arrayList0.add(droneMedia0);
                        }
                    }
                }
                this.geE.onSuccess(arrayList0);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onSuccess(Object object0, Object object1) {
            }
        }

    }

    private PhotoGroupType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
        if(mediaFile0.getShootPhotoMode() == null) {
            return PhotoGroupType.NONE;
        }
        switch(com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5.fTq[mediaFile0.getShootPhotoMode().ordinal()]) {
            case 1: 
            case 2: {
                return PhotoGroupType.BURST;
            }
            case 3: {
                return PhotoGroupType.INTERVAL;
            }
            case 4: {
                return PhotoGroupType.SINGLE;
            }
            default: {
                return PhotoGroupType.NONE;
            }
        }
    }

    static MediaManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMediaDataSource cameraMediaDataSource0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
        LogUtil.d(("oldVersion " + v + " newVersion " + v1), new Object[0]);
        sQLiteDatabase0.execSQL("DROP TABLE IF EXISTS aircraft_media");
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchCompleteCallback fetchCompleteCallback0, WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakCompletableEmitter weakCompletableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupType photoGroupType0) {
        this.gey.remove(photoGroupType0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera camera0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Media media1) {
        return ((DroneMedia)media1).getMediaFile().getCustomizeDCFCameraType().compareTo(((DroneMedia)media0).getMediaFile().getCustomizeDCFCameraType());
    }

    static MediaFetcher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMediaDataSource cameraMediaDataSource0) {
        return cameraMediaDataSource0.mMediaFetcher;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMediaDataSource cameraMediaDataSource0, String s) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s, Media media0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FetchCompleteCallback fetchCompleteCallback0, WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakCompletableEmitter weakCompletableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, SingleEmitter singleEmitter0) throws Exception {

        class com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.1 implements FetchRunnable {
            final WeakSingleEmitter geA;
            final CameraMediaDataSource geB;
            final MediaRequest gez;

            com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.1(CameraMediaDataSource cameraMediaDataSource0, MediaRequest mediaRequest0, WeakSingleEmitter weakSingleEmitter0) {
            }

            @Override  // com.dji.industry.pilot.playback.data.fetcher.MediaFetcher$FetchRunnable
            public void run(FetchCompleteCallback fetchCompleteCallback0) {

                class com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.1.1 implements CompletionCallbackWith {
                    final com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.1 geC;

                    com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.1.1(com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.1 cameraMediaDataSource$10) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                    }

                    public void onSuccess(List list0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.CameraMediaDataSource.D-4ozaIEkunTSOahS-eM-15MprQ(this, mediaRequest0)).Kkkkkkk(new -..Lambda.CameraMediaDataSource.gAKcSltRqL4AMnaFoRKUJXgyqf0(this)).Kkkkkkk(new -..Lambda.CameraMediaDataSource.R-b79m_gnV34gJ4D-0V5fnTUcpg(this)).Kkkkkkk(new -..Lambda.CameraMediaDataSource.oSpBmewU8b-UG8KNDlZWVcElVbc(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupType photoGroupType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManager mediaManager0) {
    }

    private List bC(List list0) {
    }

    private List bD(List list0) {
    }

    private List bE(List list0) {
    }

    private List bF(List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Single bG(List list0) {
    }

    private ArrayList bH(List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public boolean byF() {
        return this.gev.byF();
    }

    private void bzI() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Single bzJ() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Single bzK() {
    }

    private Single bzL() {
    }

    private boolean bzM() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Single bzN() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Single bzO() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Completable bzP() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Completable bzQ() {
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public Completable bzR() {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.CameraMediaDataSource.FMIRyYNEDxp3_MtyZ6jawY7qFDA(this));
    }

    @Override  // com.dji.industry.pilot.playback.data.datasource.MediaDataSource
    public boolean bzS() {
    }

    private void bzT() throws Exception {
        this.mMediaFetcher.clear();
        this.gev.dOR();
    }

    private static FileListState ci(Object object0) throws Exception {
    }

    private static FileListState cj(Object object0) throws Exception {
    }

    private static String getPropertyStrSql(String s, Object object0) {
    }

    private static String getSelectSqlByTableName(String s) {
    }

    private static String kG(String s) {
    }

    private SingleSource kH(String s) throws Exception {
    }

    private SingleSource kI(String s) throws Exception {
    }

    public static void lambda$3_k2IMig1Ag85vhM0hE4QpOWTU8(CameraMediaDataSource cameraMediaDataSource0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$4-5QZtO7eodkEsG61PomFxl61LU(CameraMediaDataSource cameraMediaDataSource0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$7Ua5v8CT3O7dNj_MKnRhiFdzwu0(CameraMediaDataSource cameraMediaDataSource0, CompletableEmitter completableEmitter0) {
        cameraMediaDataSource0.Kkkkkkkkkkkkkk(completableEmitter0);
    }

    public static SingleSource lambda$9jnPmhVV-du9YX-rCEzEpBF3LJQ(CameraMediaDataSource cameraMediaDataSource0, String s) {
    }

    public static void lambda$AVCIL_VDqL2UdKgrZ8bl9jzrDkM(CameraMediaDataSource cameraMediaDataSource0, long v) {
    }

    public static void lambda$D-4ozaIEkunTSOahS-eM-15MprQ(CameraMediaDataSource cameraMediaDataSource0, MediaRequest mediaRequest0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$FMIRyYNEDxp3_MtyZ6jawY7qFDA(CameraMediaDataSource cameraMediaDataSource0) {
    }

    public static void lambda$GKKtBQqNfrzCltv6NVjYqgWcgVA(CameraMediaDataSource cameraMediaDataSource0, SingleEmitter singleEmitter0) {
    }

    public static SingleSource lambda$KcL8_Z6dHTO-7Rki4vU907oxuzE(CameraMediaDataSource cameraMediaDataSource0, String s) {
        return cameraMediaDataSource0.kH(s);
    }

    public static List lambda$R-b79m_gnV34gJ4D-0V5fnTUcpg(CameraMediaDataSource cameraMediaDataSource0, List list0) {
    }

    public static void lambda$ZSvk-Tz_UFNElCHK20INMb3mcTo(FetchCompleteCallback fetchCompleteCallback0, WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
        CameraMediaDataSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fetchCompleteCallback0, weakCompletableEmitter0, dJIError0);
    }

    public static void lambda$_4DwYSKlcV38d_hKzUxzDIBJN3g(CameraMediaDataSource cameraMediaDataSource0, SingleEmitter singleEmitter0) {
        cameraMediaDataSource0.Wwww(singleEmitter0);
    }

    public static void lambda$a06_NvhslzfaFy2HnqsxKpYUP38(CameraMediaDataSource cameraMediaDataSource0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$b9ftSZy8zdGHyorXSAAmfyw9KCA(CameraMediaDataSource cameraMediaDataSource0, List list0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$cYvqy3hb5K4N2roT81qQuZKtlWg(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    public static void lambda$dNa6QtwXYkdH4kJB0UrXn75giKY(FetchCompleteCallback fetchCompleteCallback0, WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$eH_q3MMMGUDk4Bi6rghGC5ueItQ(CameraMediaDataSource cameraMediaDataSource0, long v) {
        cameraMediaDataSource0.Lllllllll(v);
    }

    public static List lambda$gAKcSltRqL4AMnaFoRKUJXgyqf0(CameraMediaDataSource cameraMediaDataSource0, List list0) {
        return cameraMediaDataSource0.bC(list0);
    }

    public static void lambda$iPzDbyRjacSDGmCT-S3241JQ0NA(CameraMediaDataSource cameraMediaDataSource0, long v) {
    }

    public static List lambda$oSpBmewU8b-UG8KNDlZWVcElVbc(CameraMediaDataSource cameraMediaDataSource0, List list0) {
    }

    public static int lambda$pGKbYQcJ7fjw65WsbPKeq2QlazI(Media media0, Media media1) {
    }

    public static FileListState lambda$tjTxdyRys--tx79AHBq-F2OwpA0(Object object0) {
        return (FileListState)object0;
    }

    public static void lambda$x_C9B9XuehtWax_dbrdn6-0iplo(CameraMediaDataSource cameraMediaDataSource0, WeakCompletableEmitter weakCompletableEmitter0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static FileListState lambda$y3E3bkUC8LQOLa9-L72cCLdlfUM(Object object0) {
    }

    public void setHighQualityPreviewDownload(boolean z) {
    }

    class com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5 {
        static final int[] fTq;

        static {
            com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5.fTq = new int[ShootPhotoMode.values().length];
            try {
                com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5.fTq[ShootPhotoMode.BURST.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5.fTq[ShootPhotoMode.AEB.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5.fTq[ShootPhotoMode.INTERVAL.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.data.datasource.CameraMediaDataSource.5.fTq[ShootPhotoMode.SINGLE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

