package com.dji.industry.pilot.playback.data.model;

import io.reactivex.Observable;
import java.io.File;

public interface Media {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MediaEncodeType extends Enum {
        public static final enum MediaEncodeType H264;
        public static final enum MediaEncodeType H265;
        public static final enum MediaEncodeType M_JPEG;
        public static final enum MediaEncodeType NUM;
        public static final enum MediaEncodeType UNKNOWN;
        private static final MediaEncodeType[] geX;
        private int value;

        static {
            MediaEncodeType.H264 = new MediaEncodeType("H264", 0, 0);
            MediaEncodeType.H265 = new MediaEncodeType("H265", 1, 1);
            MediaEncodeType.M_JPEG = new MediaEncodeType("M_JPEG", 2, 2);
            MediaEncodeType.NUM = new MediaEncodeType("NUM", 3, 3);
            MediaEncodeType.UNKNOWN = new MediaEncodeType("UNKNOWN", 4, 0xFF);
            MediaEncodeType.geX = new MediaEncodeType[]{MediaEncodeType.H264, MediaEncodeType.H265, MediaEncodeType.M_JPEG, MediaEncodeType.NUM, MediaEncodeType.UNKNOWN};
        }

        private MediaEncodeType(String s, int v, int v1) {
        }

        public static MediaEncodeType find(int v) {
        }

        public static MediaEncodeType valueOf(String s) {
        }

        public static MediaEncodeType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Orientation extends Enum {
        public static final enum Orientation LANDSCAPE;
        public static final enum Orientation PORTRAIT;
        public static final enum Orientation UNKNOWN;
        private static final Orientation[] geY;
        private int value;

        static {
        }

        private Orientation(String s, int v, int v1) {
        }

        public static Orientation find(int v) {
        }

        public static Orientation valueOf(String s) {
        }

        public static Orientation[] values() {
        }
    }

    boolean canDownload();

    boolean canEdit();

    Observable download(File arg1);

    CustomCameraType getCustomCameraType();

    float getDurationInSeconds();

    float getFrameRate();

    int getHeight();

    int getIndex();

    MediaEncodeType getMediaEncodeType();

    String getMediaTypeName();

    String getMimeType();

    String getName();

    Orientation getOrientation();

    Observable getOrigin();

    String getOriginName();

    String getOriginPath();

    PhotoPanoramaMode getPhotoPanoramaMode();

    Observable getPreview();

    String getPreviewPath();

    ShootPhotoMode getShootPhotoMode();

    long getSize();

    Observable getThumbnail();

    String getThumbnailPath();

    long getTimeCreated();

    int getWidth();

    boolean is4KResolution();

    boolean isDownloadSupported();

    boolean isGroupMedia();

    boolean isImage();

    boolean isLastFile();

    boolean isOriginExist();

    boolean isPreviewExist();

    boolean isThumbnailExist();

    boolean isVideo();

    void setIsLastFile(boolean arg1);

    void setOriginPath(String arg1);
}

