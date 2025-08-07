package dji.sdk.accessory.speaker;

import dji.common.accessory.SettingsDefinitions.PlayMode;
import dji.common.accessory.SettingsDefinitions.SpeakerDataTransmissionState;
import dji.common.accessory.SpeakerState.Callback;
import dji.common.accessory.SpeakerState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.accessory.DataTransferManager.InternalTransferListener;
import dji.internal.accessory.DataTransferManager.InternalTransmissionState;
import dji.internal.accessory.DataTransferManager;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.media.PlaylistHandler;
import dji.internal.util.Util;
import dji.midware.data.manager.P3.ServiceManager;
import dji.sdk.base.BaseComponent;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.MediaManager.FileListStateListener;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;

public class Speaker extends BaseComponent {
    private static final int MAX_INPUT_SIZE;
    private static final int MAX_VOLUME;
    private static final int MIN_VOLUME;
    private static final String TAG;
    private SpeakerState cLc;
    public static final int cSB;
    private boolean hasListenerStarted;
    private DJISDKCacheKey lBX;
    private DJISDKCacheKey lBY;
    private DJISDKCacheKey lBZ;
    private Callback lCa;
    private PlaylistHandler lCb;
    private DataTransferManager lCc;
    private TransmissionListener lCd;
    private DJIParamAccessListener lCe;
    private InternalTransferListener lCf;

    static {
        Speaker.TAG = Speaker.class.getSimpleName();
    }

    public boolean IIll(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static TransmissionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
        return speaker0.lCd;
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
        return speaker0.lBZ;
    }

    static PlaylistHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.accessory.speaker.Speaker.1 implements DJIActionCallback {
            final Speaker lCg;
            final CompletionCallback val$callback;

            dji.sdk.accessory.speaker.Speaker.1(Speaker speaker0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListStateListener mediaManager$FileListStateListener0) {
    }

    private SpeakerDataTransmissionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalTransmissionState dataTransferManager$InternalTransmissionState0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker speaker0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode settingsDefinitions$PlayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback speakerState$Callback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0, TransmissionListener transmissionListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListStateListener mediaManager$FileListStateListener0) {
        PlaylistHandler playlistHandler0 = this.lCb;
        if(playlistHandler0 != null) {
            playlistHandler0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$FileListStateListener0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
        if(list0 != null && list0.size() != 0 && this.lCb != null) {
            FileListState mediaManager$FileListState0 = this.dbB();
            if((ServiceManager.getInstance().isConnected()) && mediaManager$FileListState0 != FileListState.UNKNOWN) {
                this.lCb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, commonCallbacks$CompletionCallbackWithTwoParam0);
                return;
            }
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, DJIError.COMMON_DISCONNECTED);
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, DJIError.COMMON_PARAM_INVALID);
    }

    private void addListener() {
    }

    public DJIError cVX() {
    }

    public void dMO() {
        this.lCc.pI(true);
    }

    public SpeakerDataTransmissionState dMP() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lCc.cVW());
    }

    private void dMQ() {
        SpeakerState speakerState0 = (SpeakerState)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lBX);
        if(speakerState0 != null && !speakerState0.equals(this.cLc)) {
            this.cLc = speakerState0;
            if(this.lCa != null) {
                CallbackThreadMgr.post(new -..Lambda.Speaker.1fvAohgIfsMl68O_WDReas_dV_U(this));
            }
        }
    }

    private boolean dMR() {
    }

    private void dMS() {
    }

    private void dMT() {
    }

    public List dbA() {
    }

    public FileListState dbB() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getSpeakerKey("FirmwareVersion"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    public int getRemainingSpace() {
        return (int)(((Integer)CacheHelper.AL("RemainingSpace")));
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public int getTotalSpace() {
    }

    public static void lambda$iYGcal0CPzf674htWQvspOVanZw(Speaker speaker0) {
    }

    private void removeListener() {
    }

    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.performAction(KeyHelper.getSpeakerKey("Stop"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final Speaker lCg;
            final CompletionCallback val$callback;

            {
                Speaker.this = speaker0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    class dji.sdk.accessory.speaker.Speaker.3 implements DJIParamAccessListener {
        final Speaker lCg;

        dji.sdk.accessory.speaker.Speaker.3() {
            Speaker.this = speaker0;
            super();
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            if((Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).equals(dJISDKCacheKey0)) && dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
                Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this);
            }
            if(Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).equals(dJISDKCacheKey0)) {
                if(dJISDKCacheParamValue1 == null || dJISDKCacheParamValue1.getData() == null || (Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this))) {
                    if(Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this) != null) {
                        Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).dbD();
                    }
                    Speaker.this.dMO();
                }
                else if(Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this) != null) {
                    Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).Kkkkkkkkkkkkkkkkkkkkkkkkk(true, true);
                }
            }
            if(Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).equals(dJISDKCacheKey0)) {
                if(dJISDKCacheParamValue1 == null || dJISDKCacheParamValue1.getData() == null || !((Boolean)dJISDKCacheParamValue1.getData()).booleanValue()) {
                    if(Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this) != null) {
                        Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).dbD();
                    }
                    Speaker.this.dMO();
                }
                else if(Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this) != null) {
                    Speaker.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Speaker.this).Kkkkkkkkkkkkkkkkkkkkkkkkk(true, true);
                    return;
                }
            }
        }
    }


    class dji.sdk.accessory.speaker.Speaker.5 {
        static final int[] lCh;

        static {
        }
    }


    class dji.sdk.accessory.speaker.Speaker.4 implements InternalTransferListener {
        final Speaker lCg;

        dji.sdk.accessory.speaker.Speaker.4(Speaker speaker0) {
        }

        @Override  // dji.internal.accessory.DataTransferManager$InternalTransferListener
        public void lg(int v) {
        }

        @Override  // dji.internal.accessory.DataTransferManager$InternalTransferListener
        public void onFailure(DJIError dJIError0) {
        }

        @Override  // dji.internal.accessory.DataTransferManager$InternalTransferListener
        public void onProgress(int v) {
        }

        @Override  // dji.internal.accessory.DataTransferManager$InternalTransferListener
        public void onStart() {
        }
    }

}

