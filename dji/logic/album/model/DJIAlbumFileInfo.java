package dji.logic.album.model;

import android.text.format.DateFormat;
import com.dji.frame.util.MD5;
import dji.logic.album.manager.accessory.DJIAudioFileInfo.AudioType;
import dji.logic.album.manager.accessory.DJIAudioFileInfo.SamplingBit;
import dji.logic.album.manager.accessory.DJIAudioFileInfo.SamplingFrequency;
import dji.logic.album.manager.accessory.DJICustomizeDCFFileInfo.FileSource;
import dji.logic.album.manager.accessory.DJICustomizeDCFFileInfo.StreamSourceCamera;
import dji.logic.album.manager.litchis.DJIFileResolution;
import dji.logic.album.manager.litchis.DJIFileType;
import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;
import java.io.File;
import java.io.Serializable;
import java.text.DecimalFormat;

public class DJIAlbumFileInfo implements Serializable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EXT_TYPE extends Enum {
        public static final enum EXT_TYPE AudioInfo;
        public static final enum EXT_TYPE CustomizeDCFInfo;
        public static final enum EXT_TYPE FileName;
        public static final enum EXT_TYPE FileTag;
        public static final enum EXT_TYPE GroupParam;
        public static final enum EXT_TYPE LastFileFlag;
        public static final enum EXT_TYPE MD5;
        public static final enum EXT_TYPE OTHER;
        public static final enum EXT_TYPE PhotoInfo;
        public static final enum EXT_TYPE SyncTag;
        public static final enum EXT_TYPE VideoGUID;
        public static final enum EXT_TYPE VideoInfo;
        public static final enum EXT_TYPE VideoMiscInfo;
        private int data;
        public static final enum EXT_TYPE exifInfo;
        private static final EXT_TYPE[] jRI;
        public static final enum EXT_TYPE origInfo;

        static {
        }

        private EXT_TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static EXT_TYPE find(int v) {
        }

        public int value() {
        }

        public static EXT_TYPE valueOf(String s) {
            return (EXT_TYPE)Enum.valueOf(EXT_TYPE.class, s);
        }

        public static EXT_TYPE[] values() {
            return (EXT_TYPE[])EXT_TYPE.jRI.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EncodeType extends Enum {
        public static final enum EncodeType H264;
        public static final enum EncodeType H265;
        public static final enum EncodeType MJPEG;
        public static final enum EncodeType NUM;
        public static final enum EncodeType Unknown;
        private int data;
        private static volatile EncodeType[] jRJ;
        private static final EncodeType[] jRK;
        public String names;

        static {
        }

        private EncodeType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static EncodeType find(int v) {
        }

        public int value() {
        }

        public static EncodeType valueOf(String s) {
            return (EncodeType)Enum.valueOf(EncodeType.class, s);
        }

        public static EncodeType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GroupType extends Enum {
        public static final enum GroupType OTHER;
        public static final enum GroupType Pano_180;
        public static final enum GroupType Pano_180_vertical;
        public static final enum GroupType Pano_1x3;
        public static final enum GroupType Pano_360;
        public static final enum GroupType Pano_3x3;
        public static final enum GroupType Pano_Sphere;
        public static final enum GroupType Pano_Super_Resolution;
        public static final enum GroupType Pano_wide_180;
        public static final enum GroupType Reservied;
        private int data;
        private static final GroupType[] jRL;

        static {
        }

        private GroupType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static GroupType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static GroupType valueOf(String s) {
        }

        public static GroupType[] values() {
        }
    }

    public static final int PANO_RESULT_ABORT;
    public static final int PANO_RESULT_FAIL;
    public static final int PANO_RESULT_RESERVE;
    public static final int PANO_RESULT_SUCCESS;
    public AudioType audioType;
    public TYPE captureType;
    public long createTime;
    public long createTimeOrg;
    public String customFileName;
    public int dataSource;
    public String dcfCustomKey;
    public int dcfDirectoryIndex;
    public int dcfFileIndex;
    public int dcfFileSetId;
    public boolean dcfSupported;
    public long departureTime;
    public int duration;
    public int encodeType;
    public ExtExif extExif;
    public long fileGuid;
    public String fileName;
    public FileSource fileSource;
    public DJIFileType fileType;
    public int frameRate;
    public int frameRateScale;
    public int groupNum;
    public int groupResult;
    public GroupType groupType;
    public boolean hasEXT;
    public boolean hasOrigPhoto;
    public int index;
    public boolean isLastFile;
    public boolean isSync;
    public long length;
    public EncodeType mEncodeType;
    public byte[] md5;
    public int pathLength;
    public String pathStr;
    public int photoGroupId;
    public DJIFileResolution resolution;
    public int rotation;
    public SamplingBit samplingBit;
    public SamplingFrequency samplingFrequency;
    private static final long serialVersionUID;
    public StreamSourceCamera sourceCamera;
    public boolean starTag;
    public int subIndex;
    public int subVideoType;
    public int videoTpye;

    private String Llll(long v) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private String cYy() {
    }

    public boolean canDownload() {
    }

    public boolean canSync() {
    }

    public static DJIAlbumFileInfo copy(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    private boolean diC() {
    }

    private boolean diD() {
    }

    private boolean diE() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getBokehGroupNameKey() {
    }

    public String getBokehNameKey() {
        DecimalFormat decimalFormat0 = new DecimalFormat("00");
        return "bokeh_" + MD5.ct((this.index + "_" + this.createTimeOrg)) + "_" + decimalFormat0.format(((long)this.subIndex)) + ".jpg";
    }

    public String getExifNameKey() {
    }

    public String getFullPanoNameKey() {
        return "pano_" + MD5.ct((this.subIndex + "_" + this.createTimeOrg + "_" + this.length)) + "_" + this.createTime + "";
    }

    public String getMP4StreamKey() {
        return "screen_" + MD5.ct((this.index + "_" + this.createTimeOrg + "_" + this.duration)) + "_" + this.duration + ".mp4";
    }

    public String getMd5() {
    }

    public String getNameKey() {
    }

    public String getPanoNameKey() {
    }

    public String getPanoThumbNameKey() {
        return "panothumb_" + MD5.ct((this.subIndex + "_" + this.createTimeOrg + "_" + this.length)) + "_" + this.createTime + ".jpg";
    }

    public String getPanoramaGroupNameKey() {
    }

    public String getPanoramaNameKey() {
    }

    public static long getParsedTime(long v) {
    }

    public String getQuickMovieNameKey() {
    }

    public int getRealFrameRate() {
    }

    public String getScreenNameKey() {
    }

    public String getScreenNameKey(int v) {
    }

    public String getStreamKey() {
    }

    public String getSuperResGroupNameKey() {
        DecimalFormat decimalFormat0 = new DecimalFormat("0000");
        return this.dcfCustomKey + "_" + this.Llll(this.createTime) + "_" + decimalFormat0.format(((long)this.dcfFileIndex)) + "_SUPER";
    }

    public String getSuperResJsonNameKey() {
    }

    public String getSuperResNameKey() {
        return "super_" + MD5.ct((this.index + this.subIndex + "_" + this.createTimeOrg + "_" + this.length)) + "_" + this.createTime + ".jpg";
    }

    public String getSuperResScreenNameKey() {
    }

    public String getSuperResThumbNameKey() {
    }

    public String getThumbNameKey() {
    }

    private String getTime() {
        return DateFormat.format("yyyy-MM-dd kk:mm:ss", this.createTime).toString();
    }

    @Override
    public int hashCode() {
    }

    public boolean is4KResolution() {
    }

    public boolean isHLGVideo() {
    }

    public boolean isHyperLapse() {
    }

    public boolean isQuickMoive() {
    }

    public boolean isValidFile() {
    }

    public void parseTime(long v) {
    }

    public void readFromProperty(File file0) {
    }

    @Override
    public String toString() {
    }

    public void writeToProperty(File file0) {
    }
}

