package dji.sdk.media;

import java.util.List;

public class SuperResInfoBean {
    public static class CaptureAreaInfo {
        private float bottom;
        public int column;
        private float left;
        private float right;
        public int row;
        private float top;

        public float dOY() {
        }

        public float dOZ() {
        }

        public float dPa() {
        }

        public float dPb() {
        }

        public int getColumn() {
        }

        public int getRow() {
            return this.row;
        }

        @Override
        public String toString() {
            return "CaptureAreaInfo{left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", row=" + this.row + ", column=" + this.column + '}';
        }
    }

    public static class ImageFileInfo {
        private int fileIndex;
        private String fileName;
        private int lIv;

        public int dPc() {
        }

        public int dPd() {
        }

        public String getFileName() {
        }

        @Override
        public String toString() {
            return "ImageFileInfo{fileName=\'" + this.fileName + '\'' + ", fileIndex=" + this.fileIndex + ", fileSubIndex=" + this.lIv + '}';
        }
    }

    public static class SuperResImageInfo {
        private CaptureAreaInfo lIw;
        private ImageFileInfo lIx;
        private List lIy;

        public CaptureAreaInfo dPe() {
        }

        public ImageFileInfo dPf() {
        }

        public List dPg() {
        }

        @Override
        public String toString() {
        }
    }

    private SuperResImageInfo lIu;

    public SuperResImageInfo dOX() {
        return this.lIu;
    }

    @Override
    public String toString() {
    }
}

