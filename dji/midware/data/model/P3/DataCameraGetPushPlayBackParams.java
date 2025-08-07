package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataCameraGetPushPlayBackParams extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DelFileStatus extends Enum {
        private static final DelFileStatus[] $VALUES;
        public static final enum DelFileStatus COMPLETED;
        public static final enum DelFileStatus DELETING;
        public static final enum DelFileStatus NORMAL;
        private int data;

        static {
            DelFileStatus.NORMAL = new DelFileStatus("NORMAL", 0, 0);
            DelFileStatus.DELETING = new DelFileStatus("DELETING", 1, 2);
            DelFileStatus.COMPLETED = new DelFileStatus("COMPLETED", 2, 3);
            DelFileStatus.$VALUES = new DelFileStatus[]{DelFileStatus.NORMAL, DelFileStatus.DELETING, DelFileStatus.COMPLETED};
        }

        private DelFileStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DelFileStatus find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DelFileStatus valueOf(String s) {
        }

        public static DelFileStatus[] values() {
            return (DelFileStatus[])DelFileStatus.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileType extends Enum {
        private static final FileType[] $VALUES;
        public static final enum FileType DNG;
        public static final enum FileType JPEG;
        public static final enum FileType OTHER;
        public static final enum FileType VIDEO;
        private int data;

        static {
            FileType.JPEG = new FileType("JPEG", 0, 0);
            FileType.DNG = new FileType("DNG", 1, 1);
            FileType.VIDEO = new FileType("VIDEO", 2, 2);
            FileType.OTHER = new FileType("OTHER", 3, 100);
            FileType.$VALUES = new FileType[]{FileType.JPEG, FileType.DNG, FileType.VIDEO, FileType.OTHER};
        }

        private FileType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static FileType find(int v) {
            FileType dataCameraGetPushPlayBackParams$FileType0 = FileType.OTHER;
            for(int v1 = 0; v1 < FileType.values().length; ++v1) {
                if(FileType.values()[v1]._equals(v)) {
                    return FileType.values()[v1];
                }
            }
            return dataCameraGetPushPlayBackParams$FileType0;
        }

        public int value() {
            return this.data;
        }

        public static FileType valueOf(String s) {
        }

        public static FileType[] values() {
            return (FileType[])FileType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        private static final MODE[] $VALUES;
        public static final enum MODE Download;
        public static final enum MODE Multiple;
        public static final enum MODE MultipleDel;
        public static final enum MODE OTHER;
        public static final enum MODE Single;
        public static final enum MODE SingleLarge;
        public static final enum MODE SingleOver;
        public static final enum MODE SinglePause;
        public static final enum MODE SinglePlay;
        private int data;

        static {
            MODE.Single = new MODE("Single", 0, 0);
            MODE.SingleLarge = new MODE("SingleLarge", 1, 1);
            MODE.SinglePlay = new MODE("SinglePlay", 2, 2);
            MODE.SinglePause = new MODE("SinglePause", 3, 3);
            MODE.MultipleDel = new MODE("MultipleDel", 4, 4);
            MODE.Multiple = new MODE("Multiple", 5, 5);
            MODE.Download = new MODE("Download", 6, 6);
            MODE.SingleOver = new MODE("SingleOver", 7, 7);
            MODE.OTHER = new MODE("OTHER", 8, 100);
            MODE.$VALUES = new MODE[]{MODE.Single, MODE.SingleLarge, MODE.SinglePlay, MODE.SinglePause, MODE.MultipleDel, MODE.Multiple, MODE.Download, MODE.SingleOver, MODE.OTHER};
        }

        private MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static MODE find(int v) {
        }

        public int value() {
        }

        public static MODE valueOf(String s) {
        }

        public static MODE[] values() {
        }
    }

    private static DataCameraGetPushPlayBackParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCenterX() {
        return (int)(((Integer)this.get(29, 4, Integer.class)));
    }

    public int getCenterY() {
    }

    public int getCurrent() {
    }

    public int getCurrentForKumquat() {
    }

    public DelFileStatus getDelFileStatus() {
        return DelFileStatus.find(((Integer)this.get(38, 1, Integer.class)).intValue());
    }

    public int getDeleteChioceNum() {
    }

    public String getFileName() {
    }

    public int getFileNum() {
    }

    public FileType getFileType() {
    }

    public FileType[] getFileTypes(int v) {
    }

    public int getIndex() {
    }

    public int getIndexForKumquat() {
    }

    public static DataCameraGetPushPlayBackParams getInstance() {
    }

    public MODE getMode() {
    }

    public MODE getMode(int v) {
    }

    public int getPhotoHeight() {
        return (int)(((Integer)this.get(25, 4, Integer.class)));
    }

    public int getPhotoWidth() {
    }

    public int getProgress() {
        return (int)(((Integer)this.get(8, 1, Integer.class)));
    }

    public int getTotalNum() {
    }

    public int getTotalPhotoNum() {
    }

    public int getTotalTime() {
    }

    public int getTotalTimeForKumquat() {
    }

    public int getTotalVideoNum() {
        return (int)(((Integer)this.get(19, 2, Integer.class)));
    }

    public float getZoomSize() {
        return ((float)(((int)(((Integer)this.get(15, 2, Integer.class)))))) * 1.0f / 100.0f;
    }

    public boolean isCurPageSelected() {
        return ((int)(((Integer)this.get(37, 1, Integer.class)))) == 1;
    }

    public boolean isPlaybackPageSupported(int v) {
    }

    public boolean isSelectFileValid() {
        return ((int)(((Integer)this.get(39, 1, Integer.class)))) == 0;
    }

    public boolean isSingleDownloaded() {
    }
}

