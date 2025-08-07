package com.google.firebase.crashlytics.ndk;

import java.io.File;

final class SessionFiles {
    static final class Builder {
        private File app;
        private File binaryImages;
        private File device;
        private File metadata;
        private File minidump;
        private File os;
        private File session;

        static File access$100(Builder sessionFiles$Builder0) {
        }

        static File access$200(Builder sessionFiles$Builder0) {
        }

        static File access$300(Builder sessionFiles$Builder0) {
        }

        static File access$400(Builder sessionFiles$Builder0) {
        }

        static File access$500(Builder sessionFiles$Builder0) {
        }

        static File access$600(Builder sessionFiles$Builder0) {
        }

        static File access$700(Builder sessionFiles$Builder0) {
        }

        Builder appFile(File file0) {
        }

        Builder binaryImagesFile(File file0) {
        }

        SessionFiles build() {
        }

        Builder deviceFile(File file0) {
        }

        Builder metadataFile(File file0) {
        }

        Builder minidumpFile(File file0) {
            this.minidump = file0;
            return this;
        }

        Builder osFile(File file0) {
        }

        Builder sessionFile(File file0) {
        }
    }

    public final File app;
    public final File binaryImages;
    public final File device;
    public final File metadata;
    public final File minidump;
    public final File os;
    public final File session;

    private SessionFiles(Builder sessionFiles$Builder0) {
    }

    SessionFiles(Builder sessionFiles$Builder0, com.google.firebase.crashlytics.ndk.SessionFiles.1 sessionFiles$10) {
    }

    class com.google.firebase.crashlytics.ndk.SessionFiles.1 {
    }

}

