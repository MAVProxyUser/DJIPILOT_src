package com.codekidlabs.storagechooser.filters;

import com.codekidlabs.storagechooser.StorageChooser.FileType;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;

public class UniversalFileFilter implements FileFilter {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ArchiveFormat extends Enum {
        public static final enum ArchiveFormat RAR;
        public static final enum ArchiveFormat ZIP;
        private static final ArchiveFormat[] bDJ;
        private String filesuffix;

        static {
        }

        private ArchiveFormat(String s, int v, String s1) {
        }

        public static ArchiveFormat valueOf(String s) {
        }

        public static ArchiveFormat[] values() {
            return (ArchiveFormat[])ArchiveFormat.bDJ.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AudioFormat extends Enum {
        public static final enum AudioFormat MP3;
        public static final enum AudioFormat OGG;
        private static final AudioFormat[] bDK;
        private String filesuffix;

        static {
        }

        private AudioFormat(String s, int v, String s1) {
            super(s, v);
            this.filesuffix = s1;
        }

        public static AudioFormat valueOf(String s) {
        }

        public static AudioFormat[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DocsFormat extends Enum {
        public static final enum DocsFormat DOC;
        public static final enum DocsFormat DOCX;
        public static final enum DocsFormat EXCEL;
        public static final enum DocsFormat PDF;
        public static final enum DocsFormat PPT;
        private static final DocsFormat[] bDL;
        private String filesuffix;

        static {
            DocsFormat.PDF = new DocsFormat("PDF", 0, "pdf");
            DocsFormat.PPT = new DocsFormat("PPT", 1, "ppt");
            DocsFormat.DOC = new DocsFormat("DOC", 2, "doc");
            DocsFormat.DOCX = new DocsFormat("DOCX", 3, "docx");
            DocsFormat.EXCEL = new DocsFormat("EXCEL", 4, "xls");
            DocsFormat.bDL = new DocsFormat[]{DocsFormat.PDF, DocsFormat.PPT, DocsFormat.DOC, DocsFormat.DOCX, DocsFormat.EXCEL};
        }

        private DocsFormat(String s, int v, String s1) {
        }

        public static DocsFormat valueOf(String s) {
        }

        public static DocsFormat[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ImageFormat extends Enum {
        public static final enum ImageFormat GIF;
        public static final enum ImageFormat JPEG;
        public static final enum ImageFormat JPG;
        public static final enum ImageFormat PNG;
        public static final enum ImageFormat TIFF;
        private static final ImageFormat[] bDM;
        private String filesuffix;

        static {
        }

        private ImageFormat(String s, int v, String s1) {
        }

        public static ImageFormat valueOf(String s) {
        }

        public static ImageFormat[] values() {
            return (ImageFormat[])ImageFormat.bDM.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoFormat extends Enum {
        public static final enum VideoFormat AVI;
        public static final enum VideoFormat FLV;
        public static final enum VideoFormat MKV;
        public static final enum VideoFormat MP4;
        public static final enum VideoFormat TS;
        private static final VideoFormat[] bDN;
        private String filesuffix;

        static {
        }

        private VideoFormat(String s, int v, String s1) {
        }

        public static VideoFormat valueOf(String s) {
        }

        public static VideoFormat[] values() {
        }
    }

    protected static final String TAG;
    private final boolean bDC;
    private FileType bDD;
    private boolean bDE;
    private List bDF;

    public UniversalFileFilter(FileType storageChooser$FileType0) {
    }

    public UniversalFileFilter(boolean z, List list0) {
        this.bDC = true;
        this.bDE = false;
        this.bDE = z;
        this.bDF = list0;
    }

    private String G(String s) {
        int v = s.lastIndexOf(46);
        return v <= 0 ? null : s.substring(v + 1);
    }

    private Object H(String s) {
    }

    private boolean Wwwwwwwwwwwww(File file0) {

        class com.codekidlabs.storagechooser.filters.UniversalFileFilter.1 implements FileFilter {
            final ArrayList bDG;
            final UniversalFileFilter bDH;

            com.codekidlabs.storagechooser.filters.UniversalFileFilter.1(ArrayList arrayList0) {
                UniversalFileFilter.this = universalFileFilter0;
                this.bDG = arrayList0;
                super();
            }

            @Override
            public boolean accept(File file0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwww(File file0) {
    }

    private String Wwwwwwwwwwwwwww(File file0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UniversalFileFilter universalFileFilter0, File file0) {
    }

    @Override
    public boolean accept(File file0) {
    }

    class com.codekidlabs.storagechooser.filters.UniversalFileFilter.2 {
        static final int[] bDI;

        static {
            com.codekidlabs.storagechooser.filters.UniversalFileFilter.2.bDI = new int[FileType.values().length];
            try {
                com.codekidlabs.storagechooser.filters.UniversalFileFilter.2.bDI[FileType.VIDEO.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.codekidlabs.storagechooser.filters.UniversalFileFilter.2.bDI[FileType.AUDIO.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.codekidlabs.storagechooser.filters.UniversalFileFilter.2.bDI[FileType.IMAGES.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.codekidlabs.storagechooser.filters.UniversalFileFilter.2.bDI[FileType.DOCS.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.codekidlabs.storagechooser.filters.UniversalFileFilter.2.bDI[FileType.ARCHIVE.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

