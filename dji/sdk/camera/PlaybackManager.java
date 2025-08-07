package dji.sdk.camera;

import dji.common.camera.SettingsDefinitions.FileType;
import dji.common.camera.SettingsDefinitions.PlaybackDeletionState;
import dji.common.camera.SettingsDefinitions.PlaybackMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.internal.camera.PlaybackDownloader;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams;
import dji.midware.data.model.P3.DataSpecialControl.PlayBrowseType;
import dji.midware.data.model.P3.DataSpecialControl;
import dji.midware.interfaces.DJIDataCallBack;
import java.io.File;
import java.util.concurrent.CountDownLatch;

public class PlaybackManager {
    public interface FileDownloadCallback {
        void onEnd();

        void onError(Exception arg1);

        void onProgressUpdate(int arg1);

        void onStart();
    }

    public static class PlaybackState {
        public static final class Builder {
            private boolean areAllFilesInPageSelected;
            private int currentSelectedFileIndex;
            private FileType fileType;
            private boolean isFileDownloaded;
            private boolean isSelectedFileValid;
            private int numberOfMediaFiles;
            private int numberOfThumbnails;
            private int photoCount;
            private int photoHeight;
            private int photoWidth;
            private PlaybackDeletionState playbackDeletionState;
            private PlaybackMode playbackMode;
            private int selectedFileCount;
            private int videoCount;
            private int videoDuration;
            private int videoPlayPosition;
            private int videoPlayProgress;

            static PlaybackMode access$000(Builder playbackManager$PlaybackState$Builder0) {
            }

            static FileType access$100(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$1100(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$1200(Builder playbackManager$PlaybackState$Builder0) {
            }

            static PlaybackDeletionState access$1300(Builder playbackManager$PlaybackState$Builder0) {
            }

            static boolean access$1400(Builder playbackManager$PlaybackState$Builder0) {
            }

            static boolean access$1500(Builder playbackManager$PlaybackState$Builder0) {
            }

            static boolean access$1600(Builder playbackManager$PlaybackState$Builder0) {
                return playbackManager$PlaybackState$Builder0.isFileDownloaded;
            }

            static int access$200(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$300(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$400(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$500(Builder playbackManager$PlaybackState$Builder0) {
                return playbackManager$PlaybackState$Builder0.videoDuration;
            }

            static int access$700(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$800(Builder playbackManager$PlaybackState$Builder0) {
            }

            static int access$900(Builder playbackManager$PlaybackState$Builder0) {
            }

            public Builder areAllFilesInPageSelected(boolean z) {
            }

            public PlaybackState build() {
                return new PlaybackState(this, null);
            }

            public Builder currentSelectedFileIndex(int v) {
                this.currentSelectedFileIndex = v;
                return this;
            }

            public Builder fileType(FileType settingsDefinitions$FileType0) {
                this.fileType = settingsDefinitions$FileType0;
                return this;
            }

            public Builder isFileDownloaded(boolean z) {
                this.isFileDownloaded = z;
                return this;
            }

            public Builder isSelectedFileValid(boolean z) {
                this.isSelectedFileValid = z;
                return this;
            }

            public Builder numberOfMediaFiles(int v) {
            }

            public Builder numberOfPhotos(int v) {
            }

            public Builder numberOfSelected(int v) {
                this.selectedFileCount = v;
                return this;
            }

            public Builder numberOfThumbnails(int v) {
            }

            public Builder numberOfVideos(int v) {
                this.videoCount = v;
                return this;
            }

            public Builder photoHeight(int v) {
            }

            public Builder photoWidth(int v) {
                this.photoWidth = v;
                return this;
            }

            public Builder playbackDeletionState(PlaybackDeletionState settingsDefinitions$PlaybackDeletionState0) {
            }

            public Builder playbackMode(PlaybackMode settingsDefinitions$PlaybackMode0) {
            }

            public Builder videoDuration(int v) {
            }

            public Builder videoPlayPosition(int v) {
            }

            public Builder videoPlayProgress(int v) {
                this.videoPlayProgress = v;
                return this;
            }
        }

        public interface CallBack {
            void onUpdate(PlaybackState arg1);
        }

        private boolean areAllFilesInPageSelected;
        private int currentSelectedFileIndex;
        private FileType fileType;
        private boolean isFileDownloaded;
        private boolean isSelectedFileValid;
        private int numberOfMediaFiles;
        private int numberOfThumbnails;
        private int photoCount;
        private int photoHeight;
        private int photoWidth;
        private PlaybackDeletionState playbackDeletionState;
        private PlaybackMode playbackMode;
        private int selectedFileCount;
        private int videoCount;
        private int videoDuration;
        private int videoPlayPosition;
        private int videoPlayProgress;

        private PlaybackState(Builder playbackManager$PlaybackState$Builder0) {
            this.playbackMode = Builder.access$000(playbackManager$PlaybackState$Builder0);
            this.fileType = Builder.access$100(playbackManager$PlaybackState$Builder0);
            this.numberOfThumbnails = Builder.access$200(playbackManager$PlaybackState$Builder0);
            this.numberOfMediaFiles = Builder.access$300(playbackManager$PlaybackState$Builder0);
            this.currentSelectedFileIndex = Builder.access$400(playbackManager$PlaybackState$Builder0);
            this.videoDuration = Builder.access$500(playbackManager$PlaybackState$Builder0);
            this.videoPlayProgress = playbackManager$PlaybackState$Builder0.videoPlayProgress;
            this.videoPlayPosition = Builder.access$700(playbackManager$PlaybackState$Builder0);
            this.selectedFileCount = Builder.access$800(playbackManager$PlaybackState$Builder0);
            this.photoCount = Builder.access$900(playbackManager$PlaybackState$Builder0);
            this.videoCount = playbackManager$PlaybackState$Builder0.videoCount;
            this.photoWidth = Builder.access$1100(playbackManager$PlaybackState$Builder0);
            this.photoHeight = Builder.access$1200(playbackManager$PlaybackState$Builder0);
            this.playbackDeletionState = Builder.access$1300(playbackManager$PlaybackState$Builder0);
            this.areAllFilesInPageSelected = Builder.access$1400(playbackManager$PlaybackState$Builder0);
            this.isSelectedFileValid = Builder.access$1500(playbackManager$PlaybackState$Builder0);
            this.isFileDownloaded = Builder.access$1600(playbackManager$PlaybackState$Builder0);
        }

        PlaybackState(Builder playbackManager$PlaybackState$Builder0, dji.sdk.camera.PlaybackManager.1 playbackManager$10) {
        }

        public boolean areAllFilesInPageSelected() {
        }

        public int getCurrentSelectedFileIndex() {
            return this.currentSelectedFileIndex;
        }

        public FileType getFileType() {
            return this.fileType;
        }

        public int getNumberOfMediaFiles() {
        }

        public int getNumberOfThumbnails() {
        }

        public int getPhotoCount() {
        }

        public int getPhotoHeight() {
        }

        public int getPhotoWidth() {
        }

        public PlaybackDeletionState getPlaybackDeletionState() {
        }

        public PlaybackMode getPlaybackMode() {
            return this.playbackMode;
        }

        public int getSelectedFileCount() {
        }

        public int getVideoCount() {
        }

        public int getVideoDuration() {
        }

        public int getVideoPlayPosition() {
            return this.videoPlayPosition;
        }

        public int getVideoPlayProgress() {
        }

        public boolean isFileDownloaded() {
        }

        public boolean isSelectedFileValid() {
            return this.isSelectedFileValid;
        }

        @Override
        public String toString() {
        }
    }

    private static final long INTERVAL_DATA_CMD;
    private static final String TAG;
    private static CallBack cameraPlayBackStateCallBack;
    private CountDownLatch cdl;
    private PlaybackDownloader inspireDownloader;
    private static Builder playbackStateBuilder;

    static {
    }

    static CountDownLatch access$1800(PlaybackManager playbackManager0) {
        return playbackManager0.cdl;
    }

    public DJICameraError deleteAllSelectedFiles() {
    }

    public DJICameraError deleteCurrentPreviewFile() {
    }

    public void destroy() {
    }

    public void downloadSelectedFiles(File file0, FileDownloadCallback playbackManager$FileDownloadCallback0) {

        class dji.sdk.camera.PlaybackManager.1 implements DJIDataCallBack {
            dji.sdk.camera.PlaybackManager.1() {
                PlaybackManager.this = playbackManager0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public DJICameraError enterMultipleEditMode() {
        if(!ServiceManager.getInstance().isConnected()) {
            return DJICameraError.NOT_CONNECTED;
        }
        DataSpecialControl.getInstance().setPlayBackBrowserType(PlayBrowseType.DELETE, 0, 0).start(20L);
        return null;
    }

    public DJICameraError enterMultiplePreviewMode() {
    }

    public DJIError enterSinglePreviewModeWithIndex(int v) {
    }

    public DJICameraError exitMultipleEditMode() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushPlayBackParams dataCameraGetPushPlayBackParams0) {
    }

    public DJICameraError pauseVideo() {
        if(!ServiceManager.getInstance().isConnected()) {
            return DJICameraError.NOT_CONNECTED;
        }
        DataSpecialControl.getInstance().setPlayBackBrowserType(PlayBrowseType.ENTER, 0, 0).start(20L);
        return null;
    }

    public DJICameraError playVideo() {
    }

    public DJIError playVideoFromPositionInPercent(int v) {
    }

    public DJICameraError proceedToNextMultiplePreviewPage() {
    }

    public DJICameraError proceedToNextSinglePreviewPage() {
    }

    public DJICameraError proceedToPreviousMultiplePreviewPage() {
    }

    public DJICameraError proceedToPreviousSinglePreviewPage() {
    }

    public DJICameraError selectAllFiles() {
    }

    public DJICameraError selectAllFilesInPage() {
    }

    public void setPlaybackStateCallback(CallBack playbackManager$PlaybackState$CallBack0) {
    }

    public DJICameraError stopVideo() {
        if(!ServiceManager.getInstance().isConnected()) {
            return DJICameraError.NOT_CONNECTED;
        }
        DataSpecialControl.getInstance().setPlayBackBrowserType(PlayBrowseType.UP, 0, 0).start(20L);
        return null;
    }

    public DJIError toggleFileSelectionAtIndex(int v) {
    }

    public DJICameraError unselectAllFiles() {
    }

    public DJICameraError unselectAllFilesInPage() {
    }
}

