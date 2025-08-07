package com.dji.industry.pilot.data.repository.object;

import android.media.MediaFormat;
import com.dji.industry.pandora.audio.converter.AudioConverter;
import com.dji.industry.pandora.audio.converter.PCMAudioConverter;
import com.dji.industry.pilot.data.exception.AudioFormatUnsupportedException;
import com.dji.industry.pilot.data.exception.DjiSdkErrorException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.domain.event.DroneEvent;
import dji.common.accessory.SettingsDefinitions.AudioStorageLocation;
import dji.common.accessory.SettingsDefinitions.PlayMode;
import dji.common.accessory.SpeakerState.Callback;
import dji.common.accessory.SpeakerState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.log.DJILog;
import dji.sdk.accessory.speaker.AudioFileInfo;
import dji.sdk.accessory.speaker.TransmissionListener;
import dji.sdk.media.AudioMediaFile;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.MediaManager.FileListStateListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.Subject;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class Speaker extends ComponentDataRepository implements Callback, FileListStateListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlayMethod extends Enum {
        public static final enum PlayMethod LOCAL_FILE;
        public static final enum PlayMethod REAL_TIME;
        private static final PlayMethod[] cSX;

        static {
        }

        private PlayMethod(String s, int v) {
        }

        public static PlayMethod valueOf(String s) {
        }

        public static PlayMethod[] values() {
        }
    }

    public class UploadModel {
        final Speaker cSW;
        public UploadState cSY;
        public long cSZ;
        public long cTa;
        public AudioFileInfo cTb;
        public long endTime;
        public int index;
        public long startTime;

        public UploadModel(Speaker speaker0) {
        }

        public UploadModel aiO() {
            UploadModel speaker$UploadModel0 = new UploadModel(this.cSW);
            speaker$UploadModel0.cSY = this.cSY;
            speaker$UploadModel0.index = this.index;
            speaker$UploadModel0.cSZ = this.cSZ;
            speaker$UploadModel0.cTa = this.cTa;
            speaker$UploadModel0.startTime = this.startTime;
            speaker$UploadModel0.endTime = this.endTime;
            speaker$UploadModel0.cTb = this.cTb;
            return speaker$UploadModel0;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UploadState extends Enum {
        public static final enum UploadState FINISHED;
        public static final enum UploadState START;
        public static final enum UploadState UPLOADING;
        private static final UploadState[] cTc;

        static {
            UploadState.START = new UploadState("START", 0);
            UploadState.UPLOADING = new UploadState("UPLOADING", 1);
            UploadState.FINISHED = new UploadState("FINISHED", 2);
            UploadState.cTc = new UploadState[]{UploadState.START, UploadState.UPLOADING, UploadState.FINISHED};
        }

        private UploadState(String s, int v) {
        }

        public static UploadState valueOf(String s) {
        }

        public static UploadState[] values() {
        }
    }

    public static final boolean DEBUG;
    public static final String TAG;
    public static final String cSA;
    public static final int cSB;
    private static final String[] cSC;
    private List cSD;
    private PlayMethod cSE;
    private List cSF;
    private List cSG;
    private Scheduler cSH;
    private boolean cSI;
    private List cSJ;
    private Disposable cSK;
    private SpeakerState cSL;
    private UploadModel cSM;
    private FileListState cSN;
    private Subject cSO;
    private Subject cSP;
    private dji.sdk.accessory.speaker.Speaker cSQ;
    private Disposable cSR;
    private boolean cSS;
    private boolean ccg;

    static {
    }

    private void IIl(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void IIll(ObservableEmitter observableEmitter0) throws Exception {
        if(this.aiN() == null) {
            this.OO000000000("Speaker", "getInnerSpeaker() = null");
            observableEmitter0.onError(new UnavailableException(Speaker.class));
            return;
        }
        this.OO000000000("Speaker", "开始拉取播放列表");
        this.aiN().Wwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.Speaker.yKvQIDJ3YzFVGaj1HD7yK9kNqdw(this, observableEmitter0));
    }

    private void Kkkkkkkkkk(Long long0) throws Exception {
    }

    public Observable Kkkkkkkkkkkkkk(File file0) {
    }

    public void Kkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void O000000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void O0000000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void OO000000000(String s, String s1) {
        DJILog.logWriteD(s, s1, Speaker.TAG);
    }

    public Observable Wwwwwwwwwwwww(int v, String s) {
    }

    private void Wwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ObservableEmitter observableEmitter0) throws Exception {
        if(this.aiN() != null) {
            this.aiN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, new CompletionCallbackWithTwoParam(observableEmitter0) {
                final ObservableEmitter cBN;
                final Speaker cSW;

                {
                    Speaker.this = speaker0;
                    this.cBN = observableEmitter0;
                    super();
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
                public void onFailure(DJIError dJIError0) {
                    DjiSdkErrorException djiSdkErrorException0 = new DjiSdkErrorException(dJIError0);
                    this.cBN.onError(djiSdkErrorException0);
                    Speaker.this.OO000000000(Speaker.TAG, "删除临时录音失败:" + dJIError0.getDescription());
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
                public void onSuccess(Object object0, Object object1) {
                }
            });
        }
    }

    static UploadModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0, UploadModel speaker$UploadModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioConverter audioConverter0, File file0, ObservableEmitter observableEmitter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioConverter audioConverter0, File file0, ObservableEmitter observableEmitter0, long v, UploadModel speaker$UploadModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode settingsDefinitions$PlayMode0, ObservableEmitter observableEmitter0) throws Exception {
        if(this.aiN() == null) {
            observableEmitter0.onError(new UnavailableException(Speaker.class));
            return;
        }
        if(this.cSL != null && this.cSL.getPlayingMode() == settingsDefinitions$PlayMode0) {
            this.OO000000000(Speaker.TAG, "播放模式相同");
            observableEmitter0.onNext(Boolean.valueOf(true));
            observableEmitter0.onComplete();
            return;
        }
        this.aiN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PlayMode0, new -..Lambda.Speaker.H9EDbcRrtvJweYrxNIdAh63-j-I(this, observableEmitter0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.object.Speaker.1 implements TransmissionListener {
            final UploadModel cST;
            final WeakEmitterObject cSU;
            final AudioFileInfo cSV;
            final Speaker cSW;

            com.dji.industry.pilot.data.repository.object.Speaker.1(Speaker speaker0, UploadModel speaker$UploadModel0, WeakEmitterObject weakEmitterObject0, AudioFileInfo audioFileInfo0) {
            }

            @Override  // dji.sdk.accessory.speaker.TransmissionListener
            public void lg(int v) {
            }

            @Override  // dji.sdk.accessory.speaker.TransmissionListener
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdk.accessory.speaker.TransmissionListener
            public void onProgress(int v) {
            }

            @Override  // dji.sdk.accessory.speaker.TransmissionListener
            public void onStart() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0, File file0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioMediaFile audioMediaFile0, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.data.repository.object.Speaker.3 implements CompletionCallbackWithTwoParam {
            final ObservableEmitter cBN;
            final Speaker cSW;

            com.dji.industry.pilot.data.repository.object.Speaker.3(Speaker speaker0, ObservableEmitter observableEmitter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onFailure(DJIError dJIError0) {
                DjiSdkErrorException djiSdkErrorException0 = new DjiSdkErrorException(dJIError0);
                this.cBN.onError(djiSdkErrorException0);
                this.cSW.OO000000000(Speaker.TAG, "上传录音失败:" + dJIError0.getDescription());
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWithTwoParam
            public void onSuccess(Object object0, Object object1) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        if(this.aiN() == null) {
            observableEmitter0.onError(new UnavailableException(Speaker.class));
            return;
        }
        DJIError dJIError0 = this.aiN().cVX();
        if(dJIError0 == null) {
            observableEmitter0.onNext(Boolean.valueOf(true));
            observableEmitter0.onComplete();
            return;
        }
        observableEmitter0.onError(new DjiSdkErrorException(dJIError0));
        this.OO000000000(Speaker.TAG, "停止上传失败:" + dJIError0.getDescription());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DJIError dJIError0) {
        if(dJIError0 == null) {
            observableEmitter0.onNext(Boolean.valueOf(true));
            observableEmitter0.onComplete();
            return;
        }
        observableEmitter0.onError(new DjiSdkErrorException(dJIError0));
        this.OO000000000(Speaker.TAG, "播放失败:" + dJIError0.getDescription());
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, ObservableEmitter observableEmitter0) throws Exception {
        if(this.aiN() == null) {
            observableEmitter0.onError(new UnavailableException(Speaker.class));
            return;
        }
        if(file0 != null && (file0.exists())) {
            if(!file0.getName().toLowerCase().endsWith("mp3")) {
                observableEmitter0.onError(new AudioFormatUnsupportedException());
                return;
            }
            String s = file0.getName();
            int v = file0.getName().lastIndexOf(".");
            int v1 = 0;
            if(v > 0) {
                s = file0.getName().substring(0, v);
            }
            String s1 = this.fq(s.replace("\'", ""));
            this.OO000000000(Speaker.TAG, "name=" + s1);
            PCMAudioConverter pCMAudioConverter0 = new PCMAudioConverter();
            MediaFormat mediaFormat0 = pCMAudioConverter0.cE(file0.getAbsolutePath());
            if(mediaFormat0 != null && (pCMAudioConverter0.cF(mediaFormat0.getString("mime")))) {
                if(mediaFormat0.containsKey("bitrate")) {
                    v1 = mediaFormat0.getInteger("bitrate");
                }
                else if(mediaFormat0.containsKey("bit-rate")) {
                    v1 = mediaFormat0.getInteger("bit-rate");
                }
                if(v1 == 0) {
                    observableEmitter0.onError(new AudioFormatUnsupportedException());
                    return;
                }
                long v2 = (long)(((float)mediaFormat0.getLong("durationUs")) * 1.0f / 1000000.0f * 44100.0f * 16.0f / 8.0f);
                Observable observable0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new AudioFileInfo(s1, AudioStorageLocation.PERSISTENT));
                -..Lambda.Speaker.kWjvwFctTBxluCzjobIL0l7kCY0 -$$Lambda$Speaker$kWjvwFctTBxluCzjobIL0l7kCY00 = new -..Lambda.Speaker.kWjvwFctTBxluCzjobIL0l7kCY0(this, pCMAudioConverter0, file0, observableEmitter0, v2);
                observableEmitter0.getClass();
                observable0.subscribe(-$$Lambda$Speaker$kWjvwFctTBxluCzjobIL0l7kCY00, new -..Lambda.VmLVXQu1wNscSYZdRZXpqdZ-dNg(observableEmitter0));
                return;
            }
            observableEmitter0.onError(new AudioFormatUnsupportedException());
            return;
        }
        observableEmitter0.onError(new FileNotFoundException());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, ObservableEmitter observableEmitter0, UploadModel speaker$UploadModel0) throws Exception {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode settingsDefinitions$PlayMode0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0, File file0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioMediaFile audioMediaFile0) {
    }

    @Override  // dji.sdk.media.MediaManager$FileListStateListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListState mediaManager$FileListState0) {
    }

    public Observable Zt() {
    }

    public Observable Zu() {
    }

    public Observable Zv() {
    }

    private static Boolean ag(Object object0) throws Exception {
    }

    private static UploadModel ah(Object object0) throws Exception {
        return (UploadModel)object0;
    }

    private static SpeakerState ai(Object object0) throws Exception {
    }

    private Observable aiA() {
    }

    public FileListState aiB() {
    }

    public Observable aiC() {
        return this.cSP.observeOn(Schedulers.ekL());
    }

    public PlayMethod aiD() {
    }

    private void aiE() {
    }

    private void aiF() {
        List list0 = this.cSJ;
        if(list0 == null) {
            return;
        }
        this.cSO.onNext(list0);
    }

    public Observable aiG() {
    }

    public List aiH() {
    }

    public PlayMode aiI() {
    }

    public boolean aiJ() {
    }

    public boolean aiK() {
    }

    public Observable aiL() {
    }

    public boolean aiM() {
    }

    private dji.sdk.accessory.speaker.Speaker aiN() {
    }

    private void aiy() {
    }

    private Observable aiz() {
        if(this.cSG.size() == 0) {
            return Observable.just(Boolean.valueOf(false));
        }
        this.OO000000000("Speaker", "删除临时录音 " + this.cSG.size());
        ArrayList arrayList0 = new ArrayList(this.cSG);
        this.cSG.clear();
        return Observable.create(new -..Lambda.Speaker.mSoHnUvVAtpMk2dhBw4ne06ofiY(this, arrayList0)).subscribeOn(this.cSH).map(-..Lambda.Speaker.lIQ0r5X2LReB-pvt7Tg_bJShejw.INSTANCE);
    }

    public void bL(boolean z) {
    }

    public void cancel() {
    }

    private String fq(String s) {
    }

    public boolean fr(String s) {
        if(this.cSJ != null && !this.cSJ.isEmpty()) {
            for(Object object0: this.cSJ) {
                AudioMediaFile audioMediaFile0 = (AudioMediaFile)object0;
                if(audioMediaFile0.getFileName() == null || !audioMediaFile0.getFileName().equals(s)) {
                    continue;
                }
                return false;
            }
        }
        return true;
    }

    public boolean fs(String s) {
    }

    public String ft(String s) {
    }

    public int getRemainingSpace() {
    }

    public int getTotalSpace() {
    }

    public boolean isPlaying() {
    }

    public boolean isSpeakerConnected() {
    }

    protected Observable jz(int v) {
    }

    public static void lambda$-6GF_FUqYec1siPdcDmTOQIPZlo(Speaker speaker0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$5gJMAwllPnaUBTH3shxC_P4FWCA(Boolean boolean0) {
    }

    public static void lambda$An2nf37fZNyyc_41emsFJ7Axiyc(Speaker speaker0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$CA7jYILGzT9UCakaFaiqyddqcUw(Speaker speaker0, Long long0) {
        speaker0.Kkkkkkkkkk(long0);
    }

    public static void lambda$CzH6nr0lULkl0RZ-mG40n8L4hjU(Speaker speaker0, AudioFileInfo audioFileInfo0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$F34oEvfOeP25wT2yHyJhu9kMH3E(Boolean boolean0) {
    }

    public static void lambda$GO3sZLEM7nx7ju4HqmUoCdDZznY(Speaker speaker0, PlayMode settingsDefinitions$PlayMode0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$H9EDbcRrtvJweYrxNIdAh63-j-I(Speaker speaker0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$Hpqx0yVBC4CyPPkvMEHripNwckQ(Speaker speaker0, int v, String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$IrKhIpUQfhieQZTYS9iZOGQHQO8(Speaker speaker0, int v, ObservableEmitter observableEmitter0) {
        speaker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, observableEmitter0);
    }

    public static void lambda$L4lzdQUFqGba8cZc57z810SZ4YI(Speaker speaker0, ObservableEmitter observableEmitter0) {
        speaker0.O000000000(observableEmitter0);
    }

    public static void lambda$NQu2Xv6h5y5aKbymMZYvNnQKJVY(Speaker speaker0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$NcKtZOQquVBqJo0WiDLgXk3pJyM(ObservableEmitter observableEmitter0, Throwable throwable0) {
    }

    public static void lambda$NtTbBI8CGK_TNdBgE7s5o1UqE1M(Speaker speaker0, AudioConverter audioConverter0, File file0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$RfOhhfSDz2GsS06qeZrzoMVV_LI(Speaker speaker0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$X6QEPW2UJ5O-oCMZgb0gjqmNuHI(Speaker speaker0, AudioMediaFile audioMediaFile0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$ZKAUDHP8z8UruCZveHLmgEQkPI8(Speaker speaker0, Boolean boolean0) {
        speaker0.Kkkkkkkkkkkkkkkkkkkkkkk(boolean0);
    }

    public static void lambda$ZR2VqgpLNCybfFRh5c7wHjBjEtU(Speaker speaker0, AudioFileInfo audioFileInfo0, File file0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$cs1I9F43a4LnxZmN6gCiXaU2YSY(Speaker speaker0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$czPAvzxBpqNvZFB_BB_5qmUQ6-0(Speaker speaker0, File file0, ObservableEmitter observableEmitter0, UploadModel speaker$UploadModel0) {
        speaker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, observableEmitter0, speaker$UploadModel0);
    }

    public static void lambda$dHu1mh4cw5KlZxeBUZ0j39YAFd8(Speaker speaker0, File file0, ObservableEmitter observableEmitter0) {
        speaker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, observableEmitter0);
    }

    public static void lambda$ft9Sir9QnIDH9BFlMqrnrhd3Sug(Speaker speaker0, Boolean boolean0) {
    }

    public static void lambda$gm8CeY7Bw9zLj9WDHjLXul4FZPY(Speaker speaker0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$kWjvwFctTBxluCzjobIL0l7kCY0(Speaker speaker0, AudioConverter audioConverter0, File file0, ObservableEmitter observableEmitter0, long v, UploadModel speaker$UploadModel0) {
        speaker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(audioConverter0, file0, observableEmitter0, v, speaker$UploadModel0);
    }

    public static Boolean lambda$lIQ0r5X2LReB-pvt7Tg_bJShejw(Object object0) {
        return (Boolean)object0;
    }

    public static void lambda$mSoHnUvVAtpMk2dhBw4ne06ofiY(Speaker speaker0, List list0, ObservableEmitter observableEmitter0) {
    }

    public static SpeakerState lambda$qozoOIUeRocUgIJBJD8xmfiVpu0(Object object0) {
    }

    public static void lambda$uM5a4dwJa4DvDKMkckSy7zaPrQw(Speaker speaker0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    public static UploadModel lambda$uRi57tnP0in8aaHVSxTEN_arFgc(Object object0) {
    }

    public static void lambda$yKvQIDJ3YzFVGaj1HD7yK9kNqdw(Speaker speaker0, ObservableEmitter observableEmitter0, DJIError dJIError0) {
    }

    private AudioMediaFile lc(int v) {
        for(Object object0: this.cSJ) {
            AudioMediaFile audioMediaFile0 = (AudioMediaFile)object0;
            if(audioMediaFile0.getIndex() != v) {
                continue;
            }
            return audioMediaFile0;
        }
        return null;
    }

    public void ld(int v) {
    }

    public Observable le(int v) {
    }

    public Observable lf(int v) {
        this.cSE = PlayMethod.LOCAL_FILE;
        return this.jz(v);
    }

    public void onEventDroneComponentChanged(DroneEvent droneEvent0) {
    }

    @Override  // dji.common.accessory.SpeakerState$Callback
    public void onUpdate(SpeakerState speakerState0) {
    }

    private void unregisterListener() {
    }
}

