package com.dji.industry.pilot.data.repository;

import android.database.sqlite.SQLiteDatabase;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.entity.AircraftMediaEntity;
import com.dji.industry.pilot.data.repository.object.AircraftMedia;
import com.dji.industry.pilot.data.repository.object.WeakEmitterObject;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import com.dji.industry.pilot.domain.model.RemoteVideoPlayState;
import com.dji.industry.pilot.domain.model.media.Album;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.keysdk.CameraKey;
import dji.keysdk.KeyManager;
import dji.sdk.camera.Camera;
import dji.sdk.media.DownloadListener;
import dji.sdk.media.FetchMediaTask.Callback;
import dji.sdk.media.FetchMediaTaskContent;
import dji.sdk.media.MediaFile.MediaType;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.MediaManager.VideoPlaybackState;
import dji.sdk.media.MediaManager.VideoPlaybackStateListener;
import dji.sdk.media.MediaManager;
import io.reactivex.Emitter;
import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import net.tsz.afinal.FinalDb;

public class MediaDataRepository extends ComponentDataRepository implements MediaRepository {
    private static final boolean DEBUG;
    private static final String TAG;
    private FinalDb cPg;

    static {
    }

    @Inject
    public MediaDataRepository() {
        try {
            this.cPg = FinalDb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pandora.getContext(), "DJIPilot", true, 2, -..Lambda.MediaDataRepository.Mhmq6fWu2O768H-vtrRDGjm_pWc.INSTANCE);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, int v) {
        return Observable.create(new ObservableOnSubscribe(cameraIndex0, v) {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final int val$position;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, boolean z) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Media media0) {
        return Observable.create(new ObservableOnSubscribe(cameraIndex0, media0) {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final Media cPk;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }).subscribeOn(Schedulers.ekL());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        if(dJIError0 == null) {
            observableEmitter0.onNext(Boolean.valueOf(true));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dJIError0);
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Media media0) {
        return Observable.create(new ObservableOnSubscribe(media0, cameraIndex0) {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final Media cPk;

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.6.1 implements Callback {
                    final WeakEmitterObject cPp;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.6 cPt;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.6.1(com.dji.industry.pilot.data.repository.MediaDataRepository.6 mediaDataRepository$60, WeakEmitterObject weakEmitterObject0) {
                    }

                    @Override  // dji.sdk.media.FetchMediaTask$Callback
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, DJIError dJIError0) {
                    }
                }

            }
        }).subscribeOn(Schedulers.ekL());
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaDataRepository mediaDataRepository0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, ObservableEmitter observableEmitter0) throws Exception {
        MediaManager mediaManager0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, cameraIndex0);
        if(mediaManager0 == null) {
            return;
        }
        FileListState mediaManager$FileListState0 = this.Zzz(cameraIndex0) == StorageLocation.INTERNAL_STORAGE ? mediaManager0.dOP() : mediaManager0.dOO();
        LogUtil.d(("fileListState=" + mediaManager$FileListState0), new Object[0]);
        if(mediaManager$FileListState0 == FileListState.UP_TO_DATE) {
            observableEmitter0.onNext(Boolean.valueOf(true));
            return;
        }
        mediaManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MediaDataRepository.pLpHOfG5pxg1xocCKoA2dlNQHLo(this, observableEmitter0));
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Media media0) {
    }

    static MediaManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaDataRepository mediaDataRepository0, Emitter emitter0, CameraIndex cameraIndex0) {
    }

    private MediaManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Emitter emitter0, CameraIndex cameraIndex0) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, StorageLocation settingsDefinitions$StorageLocation0, boolean z) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.1 implements Function {
            final CameraIndex cNx;
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.1(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0) {
            }

            public ObservableSource Illl(List list0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.1.1 implements Function {
                    final List cPi;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.1 cPj;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.1.1(com.dji.industry.pilot.data.repository.MediaDataRepository.1 mediaDataRepository$10, List list0) {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                    }

                    public Album eX(String s) throws Exception {
                    }
                }

            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.MediaDataRepository.2 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final boolean cPn;
            final StorageLocation cPo;

            com.dji.industry.pilot.data.repository.MediaDataRepository.2(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0, boolean z, StorageLocation settingsDefinitions$StorageLocation0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.2.1 implements CompletionCallback {
                    final MediaManager cPl;
                    final WeakEmitterObject cPp;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.2 cPq;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.2.1(com.dji.industry.pilot.data.repository.MediaDataRepository.2 mediaDataRepository$20, WeakEmitterObject weakEmitterObject0, MediaManager mediaManager0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                }


                class com.dji.industry.pilot.data.repository.MediaDataRepository.2.2 implements CompletionCallback {
                    final MediaManager cPl;
                    final WeakEmitterObject cPp;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.2 cPq;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.2.2(com.dji.industry.pilot.data.repository.MediaDataRepository.2 mediaDataRepository$20, WeakEmitterObject weakEmitterObject0, MediaManager mediaManager0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                    public void onResult(DJIError dJIError0) {
                    }
                }

            }
        }

    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, List list0, Object object0) throws Exception {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.9 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final List cPz;

            com.dji.industry.pilot.data.repository.MediaDataRepository.9(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0, List list0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.9.1 implements CompletionCallbackWithTwoParam {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.9 cPA;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.9.1(ObservableEmitter observableEmitter0) {
                        com.dji.industry.pilot.data.repository.MediaDataRepository.9.this = mediaDataRepository$90;
                        this.cBN = observableEmitter0;
                        super();
                    }

                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJICameraError dJICameraError0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
                    public void onSuccess(Object object0, Object object1) {
                    }
                }

            }
        }

    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.4 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final List cPi;

            com.dji.industry.pilot.data.repository.MediaDataRepository.4(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0, List list0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                Camera camera0 = CameraDataRepository.kz(this.cNx.ordinal());
                String s = camera0 == null ? null : camera0.getDisplayName();
                List list0 = s == null ? MediaDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cPh).findAll(AircraftMediaEntity.class) : MediaDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cPh).findAllByWhere(AircraftMediaEntity.class, "cameraName=\"" + s + "\"");
                ArrayList arrayList0 = new ArrayList(this.cPi.size());
                for(Object object0: this.cPi) {
                    MediaFile mediaFile0 = (MediaFile)object0;
                    if(mediaFile0 == null || mediaFile0.getMediaType() == MediaType.PANORAMA) {
                        continue;
                    }
                    LogUtil.v(mediaFile0.toString(), new Object[0]);
                    AircraftMedia aircraftMedia0 = new AircraftMedia(mediaFile0);
                    if(list0 != null && !list0.isEmpty()) {
                        for(Object object1: list0) {
                            AircraftMediaEntity aircraftMediaEntity0 = (AircraftMediaEntity)object1;
                            if(aircraftMediaEntity0 == null) {
                                continue;
                            }
                            LogUtil.v(aircraftMediaEntity0.toString(), new Object[0]);
                            if(mediaFile0.getTimeCreated() != aircraftMediaEntity0.getCreateTime()) {
                                continue;
                            }
                            aircraftMedia0.setOrigin(aircraftMediaEntity0.getOriginPath());
                            break;
                        }
                    }
                    arrayList0.add(aircraftMedia0);
                }
                observableEmitter0.onNext(new Album(arrayList0));
                observableEmitter0.onComplete();
            }
        }

    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, Boolean boolean4, Boolean boolean5, Boolean boolean6) throws Exception {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaDataRepository mediaDataRepository0, String s) {
        return mediaDataRepository0.eV(s);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Media media0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.5 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final Media cPk;

            com.dji.industry.pilot.data.repository.MediaDataRepository.5(Media media0, CameraIndex cameraIndex0) {
                MediaDataRepository.this = mediaDataRepository0;
                this.cPk = media0;
                this.cNx = cameraIndex0;
                super();
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.5.1 implements Callback {
                    final WeakEmitterObject cPp;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.5 cPs;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.5.1(com.dji.industry.pilot.data.repository.MediaDataRepository.5 mediaDataRepository$50, WeakEmitterObject weakEmitterObject0) {
                    }

                    @Override  // dji.sdk.media.FetchMediaTask$Callback
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, FetchMediaTaskContent fetchMediaTaskContent0, DJIError dJIError0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Media media0, File file0, String s) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.7 implements Consumer {
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final Media cPk;

            com.dji.industry.pilot.data.repository.MediaDataRepository.7(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0, Media media0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.7.1 implements Consumer {
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.7 cPu;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.7.1(com.dji.industry.pilot.data.repository.MediaDataRepository.7 mediaDataRepository$70) {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }

                    public void eY(String s) throws Exception {
                        AircraftMediaEntity aircraftMediaEntity0 = new AircraftMediaEntity();
                        aircraftMediaEntity0.setCreateTime(this.cPu.cPk.getDateModified().longValue());
                        aircraftMediaEntity0.setOriginPath(this.cPu.cPk.getOrigin());
                        aircraftMediaEntity0.setMediaIndex(this.cPu.cPk.getIndex());
                        aircraftMediaEntity0.setCameraName(s);
                        this.cPu.cPh.cPg.save(aircraftMediaEntity0);
                    }
                }

            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.MediaDataRepository.8 implements ObservableOnSubscribe {
            final String bcR;
            final CameraIndex cNx;
            final MediaDataRepository cPh;
            final Media cPk;
            final File cPv;

            com.dji.industry.pilot.data.repository.MediaDataRepository.8(MediaDataRepository mediaDataRepository0, Media media0, CameraIndex cameraIndex0, File file0, String s) {
            }

            private void Zz(CameraIndex cameraIndex0) throws Exception {
            }

            public static void lambda$WRzKjNMM81mo8HI8dy9UZx5Y4AY(com.dji.industry.pilot.data.repository.MediaDataRepository.8 mediaDataRepository$80, CameraIndex cameraIndex0) {
                mediaDataRepository$80.Zz(cameraIndex0);
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.8.1 implements DownloadListener {
                    final ObservableEmitter cBN;
                    final MediaFile cPw;
                    final DownloadingModel cPx;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.8 cPy;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.8.1(MediaFile mediaFile0, ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0) {
                        com.dji.industry.pilot.data.repository.MediaDataRepository.8.this = mediaDataRepository$80;
                        this.cPw = mediaFile0;
                        this.cBN = observableEmitter0;
                        this.cPx = downloadingModel0;
                        super();
                    }

                    @Override  // dji.sdk.media.DownloadListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
                        if(!this.cBN.isDisposed()) {
                            this.cPx.QQOOOOOOOO(v);
                            this.cPx.QQOOOOOOO(v1);
                        }
                    }

                    @Override  // dji.sdk.media.DownloadListener
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
                    }

                    @Override  // dji.sdk.media.DownloadListener
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.sdk.media.DownloadListener
                    public void onStart() {
                    }

                    @Override  // dji.sdk.media.DownloadListener
                    public void onSuccess(Object object0) {
                        this.onSuccess(((String)object0));
                    }

                    public void onSuccess(String s) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, List list0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Xx(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.12 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.12(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                MediaManager mediaManager0 = MediaDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cPh, observableEmitter0, this.cNx);
                if(mediaManager0 == null) {
                    return;
                }
                mediaManager0.pause(new com.dji.industry.pilot.data.repository.ComponentDataRepository.CompletionCallback(this.cPh, observableEmitter0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Xxx(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.11 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.11(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public boolean Xxxx(CameraIndex cameraIndex0) {
    }

    private Observable Xxxxx(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.3 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.3(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.3.1 implements CompletionCallbackWith {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.3 cPr;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.3.1(ObservableEmitter observableEmitter0) {
                        com.dji.industry.pilot.data.repository.MediaDataRepository.3.this = mediaDataRepository$30;
                        this.cBN = observableEmitter0;
                        super();
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                    public void onSuccess(Object object0) {
                    }

                    public void onSuccess(String s) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Xxxxxx(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Xxxxxxx(CameraIndex cameraIndex0) {
    }

    private StorageLocation Zzz(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public boolean Zzzz(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Zzzzz(CameraIndex cameraIndex0) {
    }

    public Observable Zzzzzz(CameraIndex cameraIndex0) {
        CameraKey cameraKey0 = CameraKey.create("Mode", cameraIndex0.value());
        KeyManager keyManager0 = KeyManager.getInstance();
        boolean z = false;
        if(keyManager0 != null) {
            CameraMode settingsDefinitions$CameraMode0 = (CameraMode)keyManager0.getValue(cameraKey0);
            if(settingsDefinitions$CameraMode0 == CameraMode.PLAYBACK || settingsDefinitions$CameraMode0 == CameraMode.MEDIA_DOWNLOAD) {
                z = true;
            }
            return Observable.just(Boolean.valueOf(z));
        }
        return Observable.just(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public boolean Zzzzzzz(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Zzzzzzzz(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public void Zzzzzzzzz(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Zzzzzzzzzz(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.15 implements Function {
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.15() {
                MediaDataRepository.this = mediaDataRepository0;
                super();
            }

            public RemoteVideoPlayState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackState mediaManager$VideoPlaybackState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((VideoPlaybackState)object0));
            }
        }


        class com.dji.industry.pilot.data.repository.MediaDataRepository.16 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.16(CameraIndex cameraIndex0) {
                MediaDataRepository.this = mediaDataRepository0;
                this.cNx = cameraIndex0;
                super();
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManager mediaManager0, VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) throws Exception {
                mediaManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$VideoPlaybackStateListener0);
            }

            public static void lambda$y82mOXrdIMdv3w0ZYAK5hAO3h7E(MediaManager mediaManager0, VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.MediaDataRepository.16.1 implements VideoPlaybackStateListener {
                    final ObservableEmitter cBN;
                    final MediaManager cPl;
                    final com.dji.industry.pilot.data.repository.MediaDataRepository.16 cPm;

                    com.dji.industry.pilot.data.repository.MediaDataRepository.16.1(com.dji.industry.pilot.data.repository.MediaDataRepository.16 mediaDataRepository$160, ObservableEmitter observableEmitter0, MediaManager mediaManager0) {
                    }

                    @Override  // dji.sdk.media.MediaManager$VideoPlaybackStateListener
                    public void onUpdate(VideoPlaybackState mediaManager$VideoPlaybackState0) {
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.domain.repository.MediaRepository
    public Observable Zzzzzzzzzzz(CameraIndex cameraIndex0) {

        class com.dji.industry.pilot.data.repository.MediaDataRepository.13 implements ObservableOnSubscribe {
            final CameraIndex cNx;
            final MediaDataRepository cPh;

            com.dji.industry.pilot.data.repository.MediaDataRepository.13(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                MediaManager mediaManager0 = MediaDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cPh, observableEmitter0, this.cNx);
                if(mediaManager0 == null) {
                    return;
                }
                mediaManager0.stop(new com.dji.industry.pilot.data.repository.ComponentDataRepository.CompletionCallback(this.cPh, observableEmitter0));
            }
        }

    }

    private List eV(String s) {
    }

    private void eW(String s) {
    }

    public static ObservableSource lambda$KedruzZ0HrhkX1La04_kEiOcBHs(MediaDataRepository mediaDataRepository0, CameraIndex cameraIndex0, List list0, Object object0) {
    }

    public static void lambda$Mhmq6fWu2O768H-vtrRDGjm_pWc(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
    }

    public static Boolean lambda$S8_1-rqbITKsz5fesYCVS8uJsns(Boolean boolean0, Boolean boolean1) {
    }

    public static Boolean lambda$Y5jV2dVx0NsNL2Sf_QbDjzJryRU(boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, Boolean boolean4, Boolean boolean5, Boolean boolean6) {
    }

    public static void lambda$pLpHOfG5pxg1xocCKoA2dlNQHLo(MediaDataRepository mediaDataRepository0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
        mediaDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dJIError0);
    }
}

