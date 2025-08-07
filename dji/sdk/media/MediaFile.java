package dji.sdk.media;

import android.graphics.Bitmap;
import android.text.TextUtils;
import dji.common.camera.SettingsDefinitions.Orientation;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.camera.MediaManageService;
import dji.internal.util.FileUtils;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.DJIAlbumManager;
import dji.logic.album.manager.accessory.DJICustomizeDCFFileInfo.FileSource;
import dji.logic.album.manager.accessory.DJICustomizeDCFFileInfo.StreamSourceCamera;
import dji.logic.album.manager.litchis.DJIFileType;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo.GroupType;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraGetSpecialFileParams;
import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;
import dji.midware.interfaces.DJIDataCallBack;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MediaFile implements Serializable {
    public static final class Builder {
        private DJIAlbumFileInfo albumFileInfo;
        private int cameraIndex;
        private String customInformation;
        private CustomizeDCFCameraType dcfCameraType;
        private String dcfCustomKey;
        private int dcfDirectoryIndex;
        private int dcfFileIndex;
        private int dcfFileSetId;
        private boolean dcfSupported;
        private long departureTime;
        private long downloadedSize;
        private float durationInSeconds;
        private String fileName;
        private long fileSize;
        private VideoFrameRate frameRate;
        private int groupNum;
        private int index;
        private boolean isLastFile;
        private Bitmap lIc;
        private MediaEncodeType mediaEncodeType;
        private MediaType mediaType;
        private String nameKey;
        private PhotoPanoramaMode panoramaMode;
        private int photoGroupId;
        private String previewImageCachePath;
        private QuickShotVideoType quickShotVideoType;
        private int realFrameRate;
        private VideoResolution resolution;
        private ShootPhotoMode shootPhotoMode;
        private StorageLocation storageLocation;
        private int subIndex;
        private Bitmap thumbnail;
        private String thumbnailCachePath;
        private long timeCreated;
        protected long timeCreatedOrg;
        private boolean valid;
        private VideoFileType videoFileType;
        private Orientation videoOrientation;

        public Builder() {
            this.cameraIndex = 0;
            this.fileSize = 0L;
            this.durationInSeconds = 0.0f;
            this.frameRate = VideoFrameRate.UNKNOWN;
            this.realFrameRate = 0;
            this.resolution = VideoResolution.UNKNOWN;
            this.valid = true;
            this.dcfCameraType = CustomizeDCFCameraType.Unknown;
        }

        public Builder Aq(String s) {
        }

        public Builder Ar(String s) {
            this.thumbnailCachePath = s;
            return this;
        }

        public Builder As(String s) {
            this.customInformation = s;
            return this;
        }

        public Builder At(String s) {
        }

        public Builder Au(String s) {
        }

        public Builder Av(String s) {
        }

        public Builder Illlllllllllllllllll(Bitmap bitmap0) {
        }

        public Builder Illllllllllllllllllll(Bitmap bitmap0) {
        }

        static boolean Kkkkkkkkkkkkkkkkkkkkkk(Builder mediaFile$Builder0) {
        }

        static String Kkkkkkkkkkkkkkkkkkkkkkk(Builder mediaFile$Builder0) {
        }

        static boolean Kkkkkkkkkkkkkkkkkkkkkkkk(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.dcfSupported;
        }

        static int Kkkkkkkkkkkkkkkkkkkkkkkkk(Builder mediaFile$Builder0) {
        }

        static int Kkkkkkkkkkkkkkkkkkkkkkkkkk(Builder mediaFile$Builder0) {
        }

        public Builder SJ(int v) {
        }

        public Builder SK(int v) {
        }

        public Builder SL(int v) {
        }

        public Builder SM(int v) {
        }

        public Builder SN(int v) {
            this.groupNum = v;
            return this;
        }

        public Builder SO(int v) {
        }

        public Builder SP(int v) {
            this.dcfDirectoryIndex = v;
            return this;
        }

        public Builder SQ(int v) {
        }

        public Builder SR(int v) {
        }

        static int Www(Builder mediaFile$Builder0) {
        }

        static CustomizeDCFCameraType Wwww(Builder mediaFile$Builder0) {
        }

        static String Wwwww(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.dcfCustomKey;
        }

        static long Wwwwww(Builder mediaFile$Builder0) {
        }

        static int Wwwwwww(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.photoGroupId;
        }

        static PhotoPanoramaMode Wwwwwwwww(Builder mediaFile$Builder0) {
        }

        static ShootPhotoMode Wwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static QuickShotVideoType Wwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static VideoFileType Wwwwwwwwwwww(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.videoFileType;
        }

        static StorageLocation Wwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static String Wwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static String Wwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static String Wwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static long Wwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static Bitmap Wwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static Bitmap Wwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.valid;
        }

        static Orientation Wwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.videoOrientation;
        }

        static long Wwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static MediaEncodeType Wwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static MediaType Wwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static DJIAlbumFileInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static VideoResolution Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) {
            this.storageLocation = settingsDefinitions$StorageLocation0;
            return this;
        }

        static VideoFrameRate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
            return mediaFile$Builder0.durationInSeconds;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0) {
        }

        static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder mediaFile$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation settingsDefinitions$Orientation0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFrameRate settingsDefinitions$VideoFrameRate0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizeDCFCameraType mediaFile$CustomizeDCFCameraType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaEncodeType mediaFile$MediaEncodeType0) {
            this.mediaEncodeType = mediaFile$MediaEncodeType0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaType mediaFile$MediaType0) {
            this.mediaType = mediaFile$MediaType0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QuickShotVideoType mediaFile$QuickShotVideoType0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileType mediaFile$VideoFileType0) {
        }

        public Builder aA(long v) {
        }

        public Builder aB(long v) {
        }

        public Builder ax(long v) {
        }

        public Builder ay(long v) {
        }

        public Builder az(long v) {
        }

        public MediaFile dOK() {
        }

        public Builder dr(float f) {
        }

        public Builder vE(boolean z) {
        }

        public Builder vF(boolean z) {
        }

        public Builder vG(boolean z) {
        }
    }

    public interface Callback {
        void onNewFile(MediaFile arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CustomizeDCFCameraType extends Enum {
        public static final enum CustomizeDCFCameraType SCRN;
        public static final enum CustomizeDCFCameraType SUPR;
        public static final enum CustomizeDCFCameraType THRM;
        public static final enum CustomizeDCFCameraType Unknown;
        public static final enum CustomizeDCFCameraType WIDE;
        public static final enum CustomizeDCFCameraType ZOOM;
        private int data;
        private static final CustomizeDCFCameraType[] lId;

        static {
        }

        private CustomizeDCFCameraType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CustomizeDCFCameraType find(int v) {
        }

        public static CustomizeDCFCameraType getDCFCameraType(int v, int v1) {
        }

        public static CustomizeDCFCameraType getDCFCameraType(FileSource dJICustomizeDCFFileInfo$FileSource0, StreamSourceCamera dJICustomizeDCFFileInfo$StreamSourceCamera0) {
            if(dJICustomizeDCFFileInfo$FileSource0 == FileSource.CURRENT_SCREEN) {
                return CustomizeDCFCameraType.SCRN;
            }
            if(dJICustomizeDCFFileInfo$FileSource0 == FileSource.SPECIAL_RSR) {
                return CustomizeDCFCameraType.SUPR;
            }
            if(dJICustomizeDCFFileInfo$StreamSourceCamera0 == StreamSourceCamera.ZOOM_CAM) {
                return CustomizeDCFCameraType.ZOOM;
            }
            if(dJICustomizeDCFFileInfo$StreamSourceCamera0 == StreamSourceCamera.WIDE_CAM) {
                return CustomizeDCFCameraType.WIDE;
            }
            return dJICustomizeDCFFileInfo$StreamSourceCamera0 == StreamSourceCamera.THERMAL_CAM ? CustomizeDCFCameraType.THRM : CustomizeDCFCameraType.Unknown;
        }

        public int value() {
        }

        public static CustomizeDCFCameraType valueOf(String s) {
        }

        public static CustomizeDCFCameraType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MediaEncodeType extends Enum {
        public static final enum MediaEncodeType H264;
        public static final enum MediaEncodeType H265;
        public static final enum MediaEncodeType MJPEG;
        public static final enum MediaEncodeType NUM;
        public static final enum MediaEncodeType Unknown;
        private int data;
        private static volatile MediaEncodeType[] lIe;
        private static final MediaEncodeType[] lIf;
        public String names;

        static {
        }

        private MediaEncodeType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static MediaEncodeType find(int v) {
            if(MediaEncodeType.lIe == null) {
                MediaEncodeType.lIe = MediaEncodeType.values();
            }
            MediaEncodeType mediaFile$MediaEncodeType0 = MediaEncodeType.Unknown;
            for(int v1 = 0; v1 < MediaEncodeType.lIe.length; ++v1) {
                if(MediaEncodeType.lIe[v1]._equals(v)) {
                    return MediaEncodeType.lIe[v1];
                }
            }
            return mediaFile$MediaEncodeType0;
        }

        public int value() {
        }

        public static MediaEncodeType valueOf(String s) {
        }

        public static MediaEncodeType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MediaType extends Enum {
        public static final enum MediaType JPEG;
        public static final enum MediaType JSON;
        public static final enum MediaType MOV;
        public static final enum MediaType MP4;
        public static final enum MediaType PANORAMA;
        public static final enum MediaType PHOTO_FOLDER;
        public static final enum MediaType RAW_DNG;
        public static final enum MediaType SEQ;
        public static final enum MediaType SHALLOW_FOCUS;
        public static final enum MediaType TIFF;
        public static final enum MediaType TIFF_SEQ;
        public static final enum MediaType UNKNOWN;
        public static final enum MediaType VIDEO_FOLDER;
        private int data;
        private String displayName;
        private static final MediaType[] lIg;

        static {
        }

        private MediaType(String s, int v, int v1, String s1) {
            super(s, v);
            this.data = v1;
            this.displayName = s1;
        }

        private boolean _equals(int v) {
            return this.data == v;
        }

        public static MediaType find(int v) {
        }

        public String getDisplayName() {
        }

        public int value() {
        }

        public static MediaType valueOf(String s) {
        }

        public static MediaType[] values() {
            return (MediaType[])MediaType.lIg.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class QuickShotVideoType extends Enum {
        public static final enum QuickShotVideoType ASTEROID;
        public static final enum QuickShotVideoType BOOMERANG;
        public static final enum QuickShotVideoType CIRCLE;
        public static final enum QuickShotVideoType DOLLY_ZOOM;
        public static final enum QuickShotVideoType DRONIE;
        public static final enum QuickShotVideoType HELIX;
        public static final enum QuickShotVideoType NONE;
        public static final enum QuickShotVideoType ROCKET;
        public static final enum QuickShotVideoType UNKNOWN;
        private int data;
        private static final QuickShotVideoType[] lIh;

        static {
        }

        private QuickShotVideoType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static QuickShotVideoType find(int v) {
        }

        public int value() {
        }

        public static QuickShotVideoType valueOf(String s) {
        }

        public static QuickShotVideoType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoFileType extends Enum {
        public static final enum VideoFileType HYPERLAPSE;
        public static final enum VideoFileType NORMAL;
        public static final enum VideoFileType QUICK_SHOT;
        public static final enum VideoFileType SLOW_MOTION;
        public static final enum VideoFileType TIME_LAPSE;
        public static final enum VideoFileType UNKNOWN;
        private int data;
        private static final VideoFileType[] lIi;

        static {
            VideoFileType.NORMAL = new VideoFileType("NORMAL", 0, 0);
            VideoFileType.TIME_LAPSE = new VideoFileType("TIME_LAPSE", 1, 1);
            VideoFileType.SLOW_MOTION = new VideoFileType("SLOW_MOTION", 2, 2);
            VideoFileType.QUICK_SHOT = new VideoFileType("QUICK_SHOT", 3, 3);
            VideoFileType.HYPERLAPSE = new VideoFileType("HYPERLAPSE", 4, 5);
            VideoFileType.UNKNOWN = new VideoFileType("UNKNOWN", 5, 0xFF);
            VideoFileType.lIi = new VideoFileType[]{VideoFileType.NORMAL, VideoFileType.TIME_LAPSE, VideoFileType.SLOW_MOTION, VideoFileType.QUICK_SHOT, VideoFileType.HYPERLAPSE, VideoFileType.UNKNOWN};
        }

        private VideoFileType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.data == v;
        }

        public static VideoFileType find(int v) {
            VideoFileType mediaFile$VideoFileType0 = VideoFileType.UNKNOWN;
            for(int v1 = 0; v1 < VideoFileType.values().length; ++v1) {
                if(VideoFileType.values()[v1]._equals(v)) {
                    return VideoFileType.values()[v1];
                }
            }
            return mediaFile$VideoFileType0;
        }

        public int value() {
        }

        public static VideoFileType valueOf(String s) {
            return (VideoFileType)Enum.valueOf(VideoFileType.class, s);
        }

        public static VideoFileType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoPlaybackStatus extends Enum {
        public static final enum VideoPlaybackStatus PAUSED;
        public static final enum VideoPlaybackStatus PLAYING;
        public static final enum VideoPlaybackStatus STOPPED;
        public static final enum VideoPlaybackStatus UNKNOWN;
        private static final VideoPlaybackStatus[] lIj;

        static {
        }

        private VideoPlaybackStatus(String s, int v) {
        }

        public static VideoPlaybackStatus valueOf(String s) {
        }

        public static VideoPlaybackStatus[] values() {
        }
    }

    private final String TAG;
    protected DJIAlbumFileInfo albumFileInfo;
    private int cameraIndex;
    private String customInformation;
    private CustomizeDCFCameraType dcfCameraType;
    private String dcfCustomKey;
    private int dcfDirectoryIndex;
    private int dcfFileIndex;
    private int dcfFileSetId;
    private boolean dcfSupported;
    private long departureTime;
    private long downloadedSize;
    protected float durationInSeconds;
    protected String fileName;
    protected long fileSize;
    private VideoFrameRate frameRate;
    private int groupNum;
    protected int index;
    private boolean isLastFile;
    private transient DJIAlbumManager jBA;
    private static final int lHK;
    private static final int lHL;
    private static final String lHM;
    private static final String lHN;
    private static final String lHO;
    private static final String lHP;
    private MediaEncodeType mediaEncodeType;
    private MediaType mediaType;
    private String nameKey;
    private PhotoPanoramaMode panoramaMode;
    private int photoGroupId;
    private Bitmap preview;
    private String previewImageCachePath;
    private QuickShotVideoType quickShotVideoType;
    private int realFrameRate;
    private VideoResolution resolution;
    private static final long serialVersionUID;
    private ShootPhotoMode shootPhotoMode;
    private StorageLocation storageLocation;
    private int subIndex;
    private List subMediaFileList;
    private SuperResInfoBean superResInfoBean;
    private Bitmap thumbnail;
    private String thumbnailCachePath;
    protected long timeCreated;
    protected long timeCreatedOrg;
    protected boolean valid;
    private VideoFileType videoFileType;
    private Orientation videoOrientation;

    public MediaFile() {
        this.TAG = this.getClass().getSimpleName();
        this.realFrameRate = 0;
        this.fileSize = 0L;
        this.durationInSeconds = 0.0f;
        this.subMediaFileList = new CopyOnWriteArrayList();
        this.cameraIndex = 0;
        this.storageLocation = StorageLocation.SDCARD;
        this.dcfCameraType = CustomizeDCFCameraType.Unknown;
        this.isLastFile = false;
    }

    public MediaFile(DJIAlbumFileInfo dJIAlbumFileInfo0, int v, StorageLocation settingsDefinitions$StorageLocation0) {
    }

    private MediaFile(Builder mediaFile$Builder0) {
        this.TAG = this.getClass().getSimpleName();
        this.realFrameRate = 0;
        this.fileSize = 0L;
        this.durationInSeconds = 0.0f;
        this.subMediaFileList = new CopyOnWriteArrayList();
        this.cameraIndex = 0;
        this.storageLocation = StorageLocation.SDCARD;
        this.dcfCameraType = CustomizeDCFCameraType.Unknown;
        this.isLastFile = false;
        this.cameraIndex = mediaFile$Builder0.cameraIndex;
        this.fileSize = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.durationInSeconds = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.frameRate = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.resolution = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.realFrameRate = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.albumFileInfo = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.index = mediaFile$Builder0.index;
        this.subIndex = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.groupNum = Builder.Wwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.mediaType = Builder.Wwwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.mediaEncodeType = Builder.Wwwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.timeCreated = Builder.Wwwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.timeCreatedOrg = mediaFile$Builder0.timeCreatedOrg;
        this.videoOrientation = Builder.Wwwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.valid = Builder.Wwwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.thumbnail = Builder.Wwwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.preview = Builder.Wwwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.downloadedSize = Builder.Wwwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.customInformation = Builder.Wwwwwwwwwwwwwwww(mediaFile$Builder0);
        this.thumbnailCachePath = Builder.Wwwwwwwwwwwwwww(mediaFile$Builder0);
        this.previewImageCachePath = Builder.Wwwwwwwwwwwwww(mediaFile$Builder0);
        this.storageLocation = Builder.Wwwwwwwwwwwww(mediaFile$Builder0);
        this.videoFileType = Builder.Wwwwwwwwwwww(mediaFile$Builder0);
        this.quickShotVideoType = Builder.Wwwwwwwwwww(mediaFile$Builder0);
        this.shootPhotoMode = Builder.Wwwwwwwwww(mediaFile$Builder0);
        this.panoramaMode = Builder.Wwwwwwwww(mediaFile$Builder0);
        this.nameKey = mediaFile$Builder0.nameKey;
        this.photoGroupId = Builder.Wwwwwww(mediaFile$Builder0);
        this.departureTime = Builder.Wwwwww(mediaFile$Builder0);
        this.dcfCustomKey = Builder.Wwwww(mediaFile$Builder0);
        this.dcfCameraType = Builder.Wwww(mediaFile$Builder0);
        this.dcfDirectoryIndex = Builder.Www(mediaFile$Builder0);
        this.dcfFileIndex = Builder.Kkkkkkkkkkkkkkkkkkkkkkkkkk(mediaFile$Builder0);
        this.dcfFileSetId = Builder.Kkkkkkkkkkkkkkkkkkkkkkkkk(mediaFile$Builder0);
        this.dcfSupported = Builder.Kkkkkkkkkkkkkkkkkkkkkkkk(mediaFile$Builder0);
        if(!TextUtils.isEmpty(Builder.Kkkkkkkkkkkkkkkkkkkkkkk(mediaFile$Builder0))) {
            this.fileName = Builder.Kkkkkkkkkkkkkkkkkkkkkkk(mediaFile$Builder0);
        }
        else if(this.dcfCustomKey != null && this.dcfCameraType != CustomizeDCFCameraType.Unknown) {
            this.dOD();
        }
        else {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        }
        this.isLastFile = Builder.Kkkkkkkkkkkkkkkkkkkkkk(mediaFile$Builder0);
    }

    MediaFile(Builder mediaFile$Builder0, dji.sdk.media.MediaFile.1 mediaFile$10) {
    }

    private String Ap(String s) {
    }

    private String Llll(long v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
        MediaManageService.getInstance().vS(this.fileName);
        this.jBA = MediaManageService.getInstance().Gp(this.cameraIndex);
        DJIAlbumManager dJIAlbumManager0 = this.jBA;
        if(dJIAlbumManager0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.NOT_CONNECTED);
            MediaManageService.getInstance().vT(this.fileName);
            return;
        }
        dJIAlbumManager0.HD(this.dbF()).Wwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, new DJIAlbumPullListener(z, commonCallbacks$CompletionCallback0) {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
                MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHR, dJIAlbumFile0, this.lHQ, this.val$callback);
                MediaManageService.getInstance().vT(this.lHR.fileName);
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
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
        MediaManageService.getInstance().vS(this.fileName);
        this.jBA = MediaManageService.getInstance().Gp(this.cameraIndex);
        DJIAlbumManager dJIAlbumManager0 = this.jBA;
        if(dJIAlbumManager0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.NOT_CONNECTED);
            MediaManageService.getInstance().vT(this.fileName);
            return;
        }
        dJIAlbumFileInfo0.subIndex = 1;
        dJIAlbumManager0.HD(this.dbF()).Wwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, new DJIAlbumPullListener(z, commonCallbacks$CompletionCallback0) {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            {
                MediaFile.this = mediaFile0;
                this.lHQ = z;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
        return dJIAlbumFileInfo0.fileType == DJIFileType.MP4 || dJIAlbumFileInfo0.fileType == DJIFileType.MOV;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {

        class dji.sdk.media.MediaFile.3 implements DJIAlbumPullListener {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.3(MediaFile mediaFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
        MediaManageService.getInstance().vS(this.fileName);
        this.jBA = MediaManageService.getInstance().Gp(this.cameraIndex);
        DJIAlbumManager dJIAlbumManager0 = this.jBA;
        if(dJIAlbumManager0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.NOT_CONNECTED);
            MediaManageService.getInstance().vT(this.fileName);
            return;
        }
        dJIAlbumFileInfo0.subIndex = 1;
        dJIAlbumManager0.HD(this.dbF()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, new DJIAlbumPullListener(z, commonCallbacks$CompletionCallback0) {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAlbumFile)object0));
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
        MediaManageService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, new -..Lambda.MediaFile.R7MCtB1AUgV0h8_iSn-nQWSBf5M(this, commonCallbacks$CompletionCallback0, dJIAlbumFileInfo0, z));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static StorageLocation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {

        class dji.sdk.media.MediaFile.5 implements DJIAlbumPullListener {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.5(MediaFile mediaFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAlbumFile)object0));
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2, DownloadListener downloadListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {

        class dji.sdk.media.MediaFile.16 implements DJIAlbumPullListener {
            final DownloadListener jpx;
            final MediaFile lHR;
            final String lHW;
            final String lHX;
            final String lHY;

            dji.sdk.media.MediaFile.16(MediaFile mediaFile0, DownloadListener downloadListener0, String s, String s1, String s2) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
                this.lHR.downloadedSize = v1;
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, v, v1, v2);
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.media.MediaFile.15 implements CompletionCallback {
            final MediaFile lHR;
            final DJIAlbumFileInfo lHS;
            final int lHV;
            final CompletionCallbackWith val$callback;

            dji.sdk.media.MediaFile.15(int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIAlbumFileInfo dJIAlbumFileInfo0) {
                MediaFile.this = mediaFile0;
                this.lHV = v;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                this.lHS = dJIAlbumFileInfo0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 == null) {
                    ArrayList arrayList0 = new ArrayList();
                    for(int v = 1; v <= this.lHV; ++v) {
                        arrayList0.add(new Builder().SL(MediaFile.this.index).SM(v).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaType.PANORAMA).az(MediaFile.this.timeCreatedOrg).SJ(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile.this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile.this)).dOK());
                    }
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, arrayList0);
                    return;
                }
                if(this.lHV > 1) {
                    MediaFile.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHS.subIndex - 1, this.val$callback);
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJICameraError.MEDIA_NO_SUBMEDIA_FILES);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {

        class dji.sdk.media.MediaFile.6 implements DJIAlbumPullListener {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.6(MediaFile mediaFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
                this.lHR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFile0, this.lHQ, this.val$callback);
                MediaManageService.getInstance().vT(this.lHR.fileName);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAlbumFile)object0));
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
        MediaManageService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, new -..Lambda.MediaFile.pytSullHkzixPGOrgX8TqiitbPQ(this, commonCallbacks$CompletionCallback0, dJIAlbumFileInfo0, z));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2, DownloadListener downloadListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {

        class dji.sdk.media.MediaFile.17 implements DJIAlbumPullListener {
            final DownloadListener jpx;
            final MediaFile lHR;
            final String lHW;
            final String lHX;
            final String lHY;

            dji.sdk.media.MediaFile.17(DownloadListener downloadListener0, String s, String s1, String s2) {
                MediaFile.this = mediaFile0;
                this.jpx = downloadListener0;
                this.lHW = s;
                this.lHX = s1;
                this.lHY = s2;
                super();
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
                MediaFile.this.downloadedSize = v1;
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, v, v1);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.media.MediaFile.14 implements CompletionCallback {
            final MediaFile lHR;
            final DJIAlbumFileInfo lHS;
            final int lHV;
            final CompletionCallbackWith val$callback;

            dji.sdk.media.MediaFile.14(MediaFile mediaFile0, int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIAlbumFileInfo dJIAlbumFileInfo0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {

        class dji.sdk.media.MediaFile.7 implements DJIAlbumPullListener {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.7(MediaFile mediaFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
        MediaManageService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, new -..Lambda.MediaFile.-ajjjFUJTjGDoMIHDVaUEz_93W0(this, commonCallbacks$CompletionCallback0, dJIAlbumFileInfo0, z));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2, DownloadListener downloadListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {
        MediaManageService.getInstance().vS(this.fileName);
        this.jBA = MediaManageService.getInstance().Gp(this.cameraIndex);
        DJIAlbumManager dJIAlbumManager0 = this.jBA;
        if(dJIAlbumManager0 == null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, DJICameraError.NOT_CONNECTED);
            MediaManageService.getInstance().vT(this.fileName);
            return;
        }
        dJIAlbumManager0.HD(this.dbF()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, new DJIAlbumPullListener(downloadListener0, s, s1, s2) {
            final DownloadListener jpx;
            final MediaFile lHR;
            final String lHW;
            final String lHX;
            final String lHY;

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
                this.lHR.downloadedSize = v1;
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, v, v1);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
                File file0 = new File(this.lHW);
                if(!file0.exists()) {
                    file0.mkdir();
                }
                File file1 = new File(this.lHX);
                File file2 = new File(file0, this.lHY);
                if(!file1.renameTo(file2)) {
                    FileUtils.moveFile(file1, file2);
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, this.lHW);
                MediaManageService.getInstance().vT(this.lHR.fileName);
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
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.media.MediaFile.13 implements CompletionCallback {
            final MediaFile lHR;
            final DJIAlbumFileInfo lHS;
            final int lHV;
            final CompletionCallbackWith val$callback;

            dji.sdk.media.MediaFile.13(MediaFile mediaFile0, int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIAlbumFileInfo dJIAlbumFileInfo0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 == null) {
                    ArrayList arrayList0 = new ArrayList();
                    for(int v = 0; v <= this.lHV; ++v) {
                        arrayList0.add(new Builder().SL(this.lHR.index).SM(v).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaType.JPEG).az(this.lHR.timeCreated).SJ(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHR)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHR)).aB(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwww(this.lHR)).Av(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwww(this.lHR)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((v == 0 ? CustomizeDCFCameraType.WIDE : this.lHR.dcfCameraType)).SQ(MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.lHR)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode.SUPER_RESOLUTION).dOK());
                    }
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, arrayList0);
                    return;
                }
                if(this.lHV > 0) {
                    MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHR, this.lHS.subIndex - 1, this.val$callback);
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJICameraError.MEDIA_NO_SUBMEDIA_FILES);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0) {

        class dji.sdk.media.MediaFile.10 implements DJIAlbumPullListener {
            final MediaFile lHR;
            final DJIAlbumFileInfo lHS;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.10(MediaFile mediaFile0, DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {

        class dji.sdk.media.MediaFile.8 implements DJIAlbumPullListener {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.8(MediaFile mediaFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2, DownloadListener downloadListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {

        class dji.sdk.media.MediaFile.19 implements DJIAlbumPullListener {
            final DownloadListener jpx;
            final MediaFile lHR;
            final String lHW;
            final String lHX;
            final String lHY;

            dji.sdk.media.MediaFile.19(MediaFile mediaFile0, DownloadListener downloadListener0, String s, String s1, String s2) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
                File file0 = new File(this.lHW);
                if(!file0.exists()) {
                    file0.mkdir();
                }
                File file1 = new File(this.lHX);
                File file2 = new File(file0, this.lHY);
                if(!file1.renameTo(file2)) {
                    FileUtils.moveFile(file1, file2);
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx, this.lHW);
                MediaManageService.getInstance().vT(this.lHR.fileName);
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

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, DJIAlbumFile dJIAlbumFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private PhotoPanoramaMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GroupType dJIAlbumFileInfo$GroupType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.media.MediaFile.12 implements CompletionCallback {
            final MediaFile lHR;
            final DJIAlbumFileInfo lHS;
            final int lHV;
            final CompletionCallbackWith val$callback;

            dji.sdk.media.MediaFile.12(MediaFile mediaFile0, int v, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIAlbumFileInfo dJIAlbumFileInfo0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0) {

        class dji.sdk.media.MediaFile.21 implements DJIAlbumPullListener {
            final MediaFile lHR;
            final DJIAlbumFileInfo lHS;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.21(MediaFile mediaFile0, DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
                MediaFile.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lHR, MediaManageService.cYl() + this.lHS.getSuperResJsonNameKey(), this.val$callback);
                MediaManageService.getInstance().vT(this.lHR.fileName);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAlbumFile)object0));
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {

        class dji.sdk.media.MediaFile.9 implements DJIAlbumPullListener {
            final boolean lHQ;
            final MediaFile lHR;
            final CompletionCallback val$callback;

            dji.sdk.media.MediaFile.9(MediaFile mediaFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, int v, int v1) {

        class dji.sdk.media.MediaFile.11 implements DJIDataCallBack {
            final MediaFile lHR;
            final int lHT;
            final DataCameraGetSpecialFileParams lHU;
            final CompletionCallbackWith val$callback;
            final int val$index;

            dji.sdk.media.MediaFile.11(MediaFile mediaFile0, int v, int v1, DataCameraGetSpecialFileParams dataCameraGetSpecialFileParams0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, CompletionCallback commonCallbacks$CompletionCallback0, boolean z) {
        MediaManageService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, new -..Lambda.MediaFile.rS5Ulhb1X_yTk8tMxnhw_x4F2XQ(this, commonCallbacks$CompletionCallback0, dJIAlbumFileInfo0, z));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2, DownloadListener downloadListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {

        class dji.sdk.media.MediaFile.20 implements DJIAlbumPullListener {
            final DownloadListener jpx;
            final MediaFile lHR;
            final String lHW;
            final String lHX;
            final String lHY;

            dji.sdk.media.MediaFile.20(DownloadListener downloadListener0, String s, String s1, String s2) {
                MediaFile.this = mediaFile0;
                this.jpx = downloadListener0;
                this.lHW = s;
                this.lHX = s1;
                this.lHY = s2;
                super();
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpx);
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAlbumFile)object0));
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, int v, int v1) {
        mediaFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, v, v1);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        mediaFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, commonCallbacks$CompletionCallback0);
    }

    private String aw(long v) {
    }

    private String cYy() {
        return "." + this.mediaType.getDisplayName();
    }

    public MediaFile clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    private void dOD() {
    }

    private boolean dOE() {
    }

    private DJIAlbumFileInfo dOF() {
        DJIAlbumFileInfo dJIAlbumFileInfo0 = new DJIAlbumFileInfo();
        dJIAlbumFileInfo0.createTime = this.getTimeCreated();
        dJIAlbumFileInfo0.createTimeOrg = this.timeCreatedOrg;
        dJIAlbumFileInfo0.fileType = DJIFileType.find(this.getMediaType().value());
        if(this.getShootPhotoMode() != null) {
            dJIAlbumFileInfo0.captureType = TYPE.find(this.getShootPhotoMode().getInternalTypeValue());
        }
        dJIAlbumFileInfo0.index = this.getIndex();
        dJIAlbumFileInfo0.length = this.getFileSize();
        dJIAlbumFileInfo0.subIndex = this.getSubIndex();
        dJIAlbumFileInfo0.groupNum = this.groupNum;
        dJIAlbumFileInfo0.dcfCustomKey = this.dcfCustomKey;
        dJIAlbumFileInfo0.departureTime = this.departureTime;
        dJIAlbumFileInfo0.dcfDirectoryIndex = this.dcfDirectoryIndex;
        dJIAlbumFileInfo0.dcfFileIndex = this.dcfFileIndex;
        dJIAlbumFileInfo0.dcfFileSetId = this.dcfFileSetId;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0);
        return dJIAlbumFileInfo0;
    }

    private boolean dOG() {
    }

    private boolean dOH() {
    }

    private boolean dOI() {
    }

    private boolean dOJ() {
    }

    private int dbF() {
    }

    public void fetchCustomInformation(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void fetchFileData(File file0, String s, DownloadListener downloadListener0) {
        if(downloadListener0 != null) {
            if(!this.dOE()) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, DJICameraError.COMMON_UNSUPPORTED);
                return;
            }
            if(!ServiceManager.getInstance().isConnected()) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, DJICameraError.NOT_CONNECTED);
                return;
            }
            if(!file0.exists() && !file0.mkdirs()) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, DJIError.COMMON_EXECUTION_FAILED);
                return;
            }
            DJIAlbumFileInfo dJIAlbumFileInfo0 = this.dOF();
            String s1 = MediaManageService.cYl();
            String s2 = TextUtils.isEmpty(s) ? this.getFileName() : s + this.cYy();
            if(this.getMediaType() == MediaType.PANORAMA && !this.dOG()) {
                if(this.dOH()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, s1 + dJIAlbumFileInfo0.getFullPanoNameKey(), file0.getPath() + "/pano_" + String.format("%04d", ((int)dJIAlbumFileInfo0.index)), s2, downloadListener0);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, s1 + dJIAlbumFileInfo0.getPanoramaNameKey(), file0.getPath() + "/" + dJIAlbumFileInfo0.getPanoramaGroupNameKey(), s2, downloadListener0);
                return;
            }
            if(this.getMediaType() == MediaType.SHALLOW_FOCUS) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, s1 + dJIAlbumFileInfo0.getBokehNameKey(), file0.getPath() + "/" + dJIAlbumFileInfo0.getBokehGroupNameKey(), s2, downloadListener0);
                return;
            }
            if(this.getShootPhotoMode() == ShootPhotoMode.SUPER_RESOLUTION) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, s1 + dJIAlbumFileInfo0.getSuperResNameKey(), file0.getPath() + "/" + dJIAlbumFileInfo0.getSuperResGroupNameKey(), s2, downloadListener0);
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, s1 + dJIAlbumFileInfo0.getNameKey(), file0.getPath(), s2, downloadListener0);
        }
    }

    public void fetchPreview(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void fetchPreviewImageWithPath(CompletionCallback commonCallbacks$CompletionCallback0) {
        int v = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, ComponentType.CAMERA);
        CameraComponentType dJIComponentManager$CameraComponentType0 = DJIComponentManager.getInstance().Ir(v);
        if(CameraComponentType.TAU336 != dJIComponentManager$CameraComponentType0 && CameraComponentType.TAU640 != dJIComponentManager$CameraComponentType0 && CameraComponentType.XT2 != dJIComponentManager$CameraComponentType0 && CameraComponentType.GD600 != dJIComponentManager$CameraComponentType0 && CameraComponentType.XTI != dJIComponentManager$CameraComponentType0 || MediaType.MOV != this.mediaType && MediaType.MP4 != this.mediaType && MediaType.TIFF_SEQ != this.mediaType && MediaType.SEQ != this.mediaType) {
            if(commonCallbacks$CompletionCallback0 != null) {
                if(!ServiceManager.getInstance().isConnected()) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.NOT_CONNECTED);
                    return;
                }
                DJIAlbumFileInfo dJIAlbumFileInfo0 = this.dOF();
                if(this.getMediaType() == MediaType.PANORAMA) {
                    if(this.dOH()) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, commonCallbacks$CompletionCallback0, true);
                        return;
                    }
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, commonCallbacks$CompletionCallback0, true);
                    return;
                }
                if(this.getMediaType() == MediaType.SHALLOW_FOCUS) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, commonCallbacks$CompletionCallback0, true);
                    return;
                }
                if(this.getShootPhotoMode() == ShootPhotoMode.SUPER_RESOLUTION) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, commonCallbacks$CompletionCallback0, true);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAlbumFileInfo0, commonCallbacks$CompletionCallback0, true);
            }
            return;
        }
        this.fetchThumbnailWithPath(commonCallbacks$CompletionCallback0);
    }

    public void fetchSubFileDataList(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void fetchSuperResJSON(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void fetchThumbnail(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(commonCallbacks$CompletionCallback0 != null) {
            if(!ServiceManager.getInstance().isConnected()) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.NOT_CONNECTED);
                return;
            }
            if(this.albumFileInfo == null) {
                this.albumFileInfo = this.dOF();
            }
            if(this.getMediaType() == MediaType.PANORAMA) {
                if(this.dOH()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, false);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, false);
                return;
            }
            if(this.getMediaType() == MediaType.SHALLOW_FOCUS) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, false);
                return;
            }
            if(this.getShootPhotoMode() == ShootPhotoMode.SUPER_RESOLUTION) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, false);
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, false);
        }
    }

    public void fetchThumbnailWithPath(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(commonCallbacks$CompletionCallback0 != null) {
            if(!ServiceManager.getInstance().isConnected()) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.NOT_CONNECTED);
                return;
            }
            if(this.albumFileInfo == null) {
                this.albumFileInfo = this.dOF();
            }
            if(this.getMediaType() == MediaType.PANORAMA) {
                if(this.dOH()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, true);
                    return;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, true);
                return;
            }
            if(this.getMediaType() == MediaType.SHALLOW_FOCUS) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, true);
                return;
            }
            if(this.getShootPhotoMode() == ShootPhotoMode.SUPER_RESOLUTION) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, true);
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.albumFileInfo, commonCallbacks$CompletionCallback0, true);
        }
    }

    public String getCustomInformation() {
        return this.customInformation;
    }

    public CustomizeDCFCameraType getCustomizeDCFCameraType() {
    }

    public int getCustomizeDCFFileSetId() {
    }

    public String getDateCreated() {
    }

    public long getDownloadedSize() {
        return this.downloadedSize;
    }

    public float getDurationInSeconds() {
    }

    public String getFileName() {
        return this.fileName;
    }

    public long getFileSize() {
    }

    public VideoFrameRate getFrameRate() {
    }

    public int getGroupNum() {
    }

    public int getIndex() {
    }

    public DJIAlbumFileInfo getInnerFileInfo() {
    }

    public MediaEncodeType getMediaEncodeType() {
    }

    public MediaType getMediaType() {
    }

    public String getNameKey() {
    }

    public PhotoPanoramaMode getPanoramaMode() {
        return this.panoramaMode;
    }

    public int getPhotoGroupId() {
        return this.photoGroupId;
    }

    public Bitmap getPreview() {
    }

    public String getPreviewImageCachePath() {
    }

    public QuickShotVideoType getQuickShotVideoType() {
    }

    public int getRealFrameRate() {
    }

    public VideoResolution getResolution() {
        return this.resolution;
    }

    public ShootPhotoMode getShootPhotoMode() {
    }

    public StorageLocation getStorageLocation() {
    }

    public int getSubIndex() {
    }

    public SuperResInfoBean getSuperResInfoBean() {
    }

    public Bitmap getThumbnail() {
    }

    public String getThumbnailCachePath() {
    }

    public long getTimeCreated() {
    }

    public long getTimeCreatedOrg() {
    }

    public VideoFileType getVideoFileType() {
    }

    public Orientation getVideoOrientation() {
    }

    public boolean is4KResolution() {
    }

    public boolean isCustomizeDCFSupported() {
        return this.dcfSupported;
    }

    public boolean isLastFile() {
    }

    public boolean isValid() {
    }

    public static void lambda$-ajjjFUJTjGDoMIHDVaUEz_93W0(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$7OUY75eTWvUrEfvxp7zShTDQs4o(MediaFile mediaFile0, DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {
        mediaFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, dJIAlbumFileInfo0, s, s1, s2);
    }

    public static void lambda$8B5rXF5ZSP04XZDo4UpjohnWVTU(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$C-0r5OjsPC_wtpqJUfqAyNyaZ3w(MediaFile mediaFile0, DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {
    }

    public static void lambda$NCRAyOKC36KL7IveVH7H2lyBPNg(MediaFile mediaFile0, DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {
        mediaFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, dJIAlbumFileInfo0, s, s1, s2);
    }

    public static void lambda$PXEPQmjAfli-EL9kE6B-Rf7bLhs(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$R7MCtB1AUgV0h8_iSn-nQWSBf5M(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$VStsjsIrPRJ4yNSU5LL7bvo64Ds(MediaFile mediaFile0, DownloadListener downloadListener0, DJIAlbumFileInfo dJIAlbumFileInfo0, String s, String s1, String s2) {
        mediaFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(downloadListener0, dJIAlbumFileInfo0, s, s1, s2);
    }

    public static void lambda$cLr526DQb_y5mFwojFBSur-B35k(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$grb65e-D7ysavGJEAXcHfIAyhBI(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$hS80gIc76H8bn24pOs98_x-h4Wo(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$k8Q_fqLwxP_AWJl_S19IVBWH1bQ(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0) {
        mediaFile0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, dJIAlbumFileInfo0);
    }

    public static void lambda$pytSullHkzixPGOrgX8TqiitbPQ(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$rS5Ulhb1X_yTk8tMxnhw_x4F2XQ(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0, boolean z) {
    }

    public static void lambda$zo7QFGOfN0uTV3PQ8Wk4fDJOnUs(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0, DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    public void resetPreview(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void resetThumbnail(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setCustomInformation(String s) {
    }

    public void setFileName(String s) {
    }

    public void setIsLastFile(boolean z) {
    }

    public void setValid(boolean z) {
    }

    public void stopFetchingFileData(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    class dji.sdk.media.MediaFile.22 {
        static final int[] lHZ;
        static final int[] lIa;
        static final int[] lIb;

        static {
        }
    }

}

