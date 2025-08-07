package dji.sdk.media;

import android.text.TextUtils;
import com.dji.frame.util.V_DiskUtil;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.airlink.CameraVideoStream.VideoStreamIndex;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.camera.MediaManageService;
import dji.internal.camera.Player;
import dji.internal.logics.CommonUtil;
import dji.internal.media.MediaFileListHandler;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.DJIAlbumManager;
import dji.logic.album.manager.DJIAlbumManagerFactory;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataOsdGetPushConfig;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkType;
import dji.midware.util.ContextUtil;
import dji.sdk.media.order.MediaRequest;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.io.File;
import java.util.List;

public class MediaManager implements DJIParamAccessListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileListState extends Enum {
        public static final enum FileListState DELETING;
        public static final enum FileListState INCOMPLETE;
        public static final enum FileListState RENAMING;
        public static final enum FileListState RESET;
        public static final enum FileListState SYNCING;
        public static final enum FileListState UNKNOWN;
        public static final enum FileListState UP_TO_DATE;
        private static final FileListState[] lIq;

        static {
        }

        private FileListState(String s, int v) {
            super(s, v);
        }

        public static FileListState valueOf(String s) {
        }

        public static FileListState[] values() {
        }
    }

    public interface FileListStateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListState arg1);
    }

    public static class VideoPlaybackState {
        public static final class Builder {
            private int dod;
            private int doe;
            private VideoPlaybackStatus lIt;
            private MediaFile mediaFile;
            private float position;

            public Builder ST(int v) {
            }

            public Builder SU(int v) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
                this.mediaFile = mediaFile0;
                return this;
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaManager$VideoPlaybackState$Builder0) {
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaManager$VideoPlaybackState$Builder0) {
                return mediaManager$VideoPlaybackState$Builder0.dod;
            }

            static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaManager$VideoPlaybackState$Builder0) {
            }

            static VideoPlaybackStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaManager$VideoPlaybackState$Builder0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStatus mediaFile$VideoPlaybackStatus0) {
            }

            static MediaFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaManager$VideoPlaybackState$Builder0) {
            }

            public int aqL() {
            }

            public int aqM() {
                return this.doe;
            }

            public VideoPlaybackState dOV() {
                return new VideoPlaybackState(this, null);
            }

            public VideoPlaybackStatus dOW() {
            }

            public Builder ds(float f) {
            }

            public MediaFile getMediaFile() {
            }

            public float ky() {
            }
        }

        private float dob;
        private int dod;
        private int doe;
        private MediaFile lIr;
        private VideoPlaybackStatus lIs;

        public VideoPlaybackState(MediaFile mediaFile0, VideoPlaybackStatus mediaFile$VideoPlaybackStatus0, float f) {
        }

        private VideoPlaybackState(MediaFile mediaFile0, VideoPlaybackStatus mediaFile$VideoPlaybackStatus0, float f, int v, int v1) {
            this.lIr = mediaFile0;
            this.lIs = mediaFile$VideoPlaybackStatus0;
            this.dob = f;
            this.dod = v;
            this.doe = v1;
        }

        private VideoPlaybackState(Builder mediaManager$VideoPlaybackState$Builder0) {
        }

        VideoPlaybackState(Builder mediaManager$VideoPlaybackState$Builder0, dji.sdk.media.MediaManager.1 mediaManager$10) {
        }

        public VideoPlaybackState SS(int v) {
        }

        public float aqK() {
        }

        public int aqL() {
        }

        public int aqM() {
        }

        public MediaFile dOT() {
        }

        public VideoPlaybackStatus dOU() {
            return this.lIs;
        }

        public VideoPlaybackState dh(int v, int v1) {
            return new VideoPlaybackState(this.lIr, this.lIs, ((float)v), this.dod, v1);
        }
    }

    public interface VideoPlaybackStateListener {
        void onUpdate(VideoPlaybackState arg1);
    }

    private final String TAG;
    private int cameraIndex;
    private DJIAlbumManager jBA;
    private static final String jQU;
    private boolean jsh;
    private int jsi;
    private boolean jsj;
    private boolean jsk;
    private Player lIk;
    private FetchMediaTaskScheduler lIl;
    private boolean lIm;
    private MediaFileListHandler lIn;
    private MediaFileListHandler lIo;

    public MediaManager(int v, boolean z) {
        this.TAG = this.getClass().getSimpleName();
        this.cameraIndex = 0;
        this.jsh = false;
        this.jsi = 0;
        this.jsj = false;
        this.jsk = false;
        this.lIm = false;
        this.cameraIndex = v;
        if(this.byF()) {
            this.lIk = this.Kkkkkkkkkkkkkkkkkkk(DataCameraGetPushStateInfo.getInstance().getCameraType(this.dbF()));
        }
        if(this.jBA == null) {
            ProductType productType0 = CommonUtil.isGD610Camera(v) ? ProductType.GD610_DUAL : ProductType.None;
            this.jBA = DJIAlbumManagerFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKManager.getInstance().getContext(), productType0, V_DiskUtil.IIl(ContextUtil.getContext()).toString() + "DJI/" + "com.dji.industry.pilot" + "/");
        }
        if(this.lIl == null) {
            this.lIl = new FetchMediaTaskScheduler();
            this.lIl.init();
        }
        MediaManageService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.jBA);
        this.lIn = new MediaFileListHandler(v, this.jBA, StorageLocation.SDCARD);
        if(CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "isInternalStorageSupported"))) {
            this.lIo = new MediaFileListHandler(v, this.jBA, StorageLocation.INTERNAL_STORAGE);
        }
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v, new String[]{"SDCardIsFormatting", "SDCardIsInserted", "IsShootingPhoto", "IsStoringPhoto", "IsRecording", "CameraStorageLocation", "InnerStorageState"});
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "ModelName");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwww(this, new String[]{"FormattingState"});
        this.lIm = z;
        if(z) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0, new String[]{"SDCardIsFormatting", "SDCardIsInserted", "IsShootingPhoto", "IsStoringPhoto", "IsRecording"});
        }
    }

    private void Gq(int v) {

        class dji.sdk.media.MediaManager.3 implements DJIDataCallBack {
            final MediaManager lIp;

            dji.sdk.media.MediaManager.3(MediaManager mediaManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private Player Kkkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private DJIAlbumFileInfo Wwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListStateListener mediaManager$FileListStateListener0) {
    }

    private FileListState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListStateListener mediaManager$FileListStateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
        if(!this.bzS()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, DJIError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
            return;
        }
        if(list0.size() == 0) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, DJIError.COMMON_PARAM_INVALID);
            return;
        }
        StorageLocation settingsDefinitions$StorageLocation0 = ((MediaFile)list0.get(0)).getStorageLocation();
        DJIError dJIError0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$StorageLocation0);
        if(dJIError0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, dJIError0);
            return;
        }
        if(settingsDefinitions$StorageLocation0 == StorageLocation.SDCARD) {
            this.lIn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, commonCallbacks$CompletionCallbackWithTwoParam0);
            return;
        }
        if(settingsDefinitions$StorageLocation0 == StorageLocation.INTERNAL_STORAGE) {
            MediaFileListHandler mediaFileListHandler0 = this.lIo;
            if(mediaFileListHandler0 != null) {
                mediaFileListHandler0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, commonCallbacks$CompletionCallbackWithTwoParam0);
                return;
            }
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, DJIError.COMMON_PARAM_INVALID);
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManager mediaManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0, FileListStateListener mediaManager$FileListStateListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DownloadListener downloadListener0) {

        class dji.sdk.media.MediaManager.1 implements DJIAlbumPullListener {
            final DownloadListener jpx;
            final MediaManager lIp;

            dji.sdk.media.MediaManager.1(MediaManager mediaManager0, DownloadListener downloadListener0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, v, v1);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, dJIAlbumFile0.bitmap);
                if(!TextUtils.isEmpty(dJIAlbumFile0.jRH)) {
                    File file0 = new File(dJIAlbumFile0.jRH);
                    if(file0.exists()) {
                        file0.delete();
                    }
                }
                MediaManageService.getInstance().cYk();
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManager mediaManager0, boolean z) {
        mediaManager0.jsk = z;
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0) {
        Player player0 = this.lIk;
        if(player0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
            return;
        }
        if(mediaFile0 != null && (player0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile0))) {
            this.lIk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile0, commonCallbacks$CompletionCallback0);
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_PARAM_ILLEGAL);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest mediaRequest0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    private CameraVideoStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, VideoStreamIndex cameraVideoStream$VideoStreamIndex0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0, FileListStateListener mediaManager$FileListStateListener0) {
        if(mediaFileListHandler0 != null) {
            mediaFileListHandler0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$FileListStateListener0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFileListHandler mediaFileListHandler0, boolean z) {
        if(mediaFileListHandler0 != null) {
            mediaFileListHandler0.Kkkkkkkkkkkkkkkkkkkkkkkkk(true, z);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, DownloadListener downloadListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManager mediaManager0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManager mediaManager0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0, FileListStateListener mediaManager$FileListStateListener0) {
        if(settingsDefinitions$StorageLocation0 == StorageLocation.SDCARD) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIn, mediaManager$FileListStateListener0);
            return;
        }
        if(settingsDefinitions$StorageLocation0 == StorageLocation.INTERNAL_STORAGE) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIo, mediaManager$FileListStateListener0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, DownloadListener downloadListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
    }

    public boolean byF() {
    }

    public boolean bzS() {
        return CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.cameraIndex, "isPlaybackPageSupported"));
    }

    public List dOL() {
    }

    public List dOM() {
    }

    public FetchMediaTaskScheduler dON() {
        return this.lIl;
    }

    public FileListState dOO() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIn);
    }

    public FileListState dOP() {
    }

    protected boolean dOQ() {
        return CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.cameraIndex, "isCustomizeDCFFileSupported"));
    }

    public void dOR() {
        DJIAlbumManager dJIAlbumManager0 = this.jBA;
        if(dJIAlbumManager0 == null) {
            return;
        }
        dJIAlbumManager0.cancelTask();
        MediaManageService.getInstance().cYk();
        this.pL(true);
    }

    private boolean dOS() {
    }

    private int dbF() {
    }

    public void destroy() {
    }

    public static void lambda$hCgi7yZhysY0LWM2At2vT7OF8y0(MediaManager mediaManager0, DJIAlbumFileInfo dJIAlbumFileInfo0, DownloadListener downloadListener0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void pL(boolean z) {
        if(z) {
            if(this.jsj) {
                this.pM(this.jsh);
                return;
            }
            if(this.jsk) {
                this.Gq(this.jsi);
                return;
            }
        }
        else {
            this.jsh = DataOsdGetPushConfig.getInstance().getIsAuto();
            if(this.jsh) {
                this.pM(false);
                return;
            }
            this.jsi = DataOsdGetPushConfig.getInstance().getMcs();
            if(DJILinkDaemonService.getInstance().dyH() == DJILinkType.ADB) {
                if(this.jsi != 2) {
                    this.Gq(2);
                    return;
                }
            }
            else if(this.jsi != 4) {
                this.Gq(4);
            }
        }
    }

    private void pM(boolean z) {

        class dji.sdk.media.MediaManager.2 implements DJIDataCallBack {
            final boolean jsr;
            final MediaManager lIp;

            dji.sdk.media.MediaManager.2(MediaManager mediaManager0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                MediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIp, true);
                if(!this.jsr) {
                    if(DJILinkDaemonService.getInstance().dyH() == DJILinkType.ADB) {
                        if(MediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIp) != 2) {
                            MediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIp, 2);
                            return;
                        }
                    }
                    else if(MediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIp) != 4) {
                        MediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lIp, 4);
                    }
                }
            }
        }

    }

    public void pause(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void resume(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.sdk.media.MediaManager.4 {
        static final int[] kcs;

        static {
        }
    }

}

