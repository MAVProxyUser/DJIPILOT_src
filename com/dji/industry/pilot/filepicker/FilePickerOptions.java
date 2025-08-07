package com.dji.industry.pilot.filepicker;

import java.io.Serializable;

public class FilePickerOptions implements Serializable {
    public static class Builder implements Serializable {
        private boolean mAutoSearchMedia;
        private String mFileSuffix;
        private FileType mFileType;
        private boolean mMultipleChoice;
        private String mPath;
        private PickType mPickType;

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder filePickerOptions$Builder0) {
            return filePickerOptions$Builder0.mPath;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder filePickerOptions$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder filePickerOptions$Builder0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder filePickerOptions$Builder0) {
        }

        static PickType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder filePickerOptions$Builder0) {
        }

        static FileType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder filePickerOptions$Builder0) {
        }

        public Builder autoSearchMedia(boolean z) {
        }

        public FilePickerOptions build() {
        }

        public Builder fileSuffix(String s) {
        }

        public Builder fileType(FileType filePickerOptions$FileType0) {
            this.mFileType = filePickerOptions$FileType0;
            return this;
        }

        public Builder multipleChoice(boolean z) {
            this.mMultipleChoice = z;
            return this;
        }

        public Builder path(String s) {
        }

        public Builder pickType(PickType filePickerOptions$PickType0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FileType extends Enum {
        public static final enum FileType AUDIO;
        public static final enum FileType DOC;
        public static final enum FileType IMAGE;
        public static final enum FileType VIDEO;
        private static final FileType[] dqt;

        static {
        }

        private FileType(String s, int v) {
            super(s, v);
        }

        public static FileType valueOf(String s) {
        }

        public static FileType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PickType extends Enum {
        public static final enum PickType DIR;
        public static final enum PickType FILE;
        private static final PickType[] dqu;

        static {
        }

        private PickType(String s, int v) {
        }

        public static PickType valueOf(String s) {
            return (PickType)Enum.valueOf(PickType.class, s);
        }

        public static PickType[] values() {
            return (PickType[])PickType.dqu.clone();
        }
    }

    private Builder mBuilder;

    private FilePickerOptions(Builder filePickerOptions$Builder0) {
    }

    FilePickerOptions(Builder filePickerOptions$Builder0, com.dji.industry.pilot.filepicker.FilePickerOptions.1 filePickerOptions$10) {
    }

    public String getFileSuffix() {
        return Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBuilder);
    }

    public FileType getFileType() {
    }

    public String getPath() {
    }

    public PickType getPickType() {
    }

    public boolean isAutoSearchMedia() {
        return Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBuilder);
    }

    public boolean isMultipleChoice() {
        return Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBuilder);
    }

    class com.dji.industry.pilot.filepicker.FilePickerOptions.1 {
    }

}

