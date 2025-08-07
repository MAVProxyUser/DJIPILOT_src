package com.dji.industry.pilot.playback.data.model;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import java.io.File;
import java.util.List;

public class GroupMedia implements Media {
    private List geP;
    private PhotoGroupType geQ;
    private List mSubMediaList;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneMedia droneMedia0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneMedia droneMedia0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoGroupType photoGroupType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GroupMedia groupMedia0) {
    }

    public List bzW() {
    }

    public int bzX() {
    }

    public int bzY() {
    }

    public PhotoGroupType bzZ() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean canDownload() {
        for(Object object0: this.mSubMediaList) {
            if(!((Media)object0).canDownload()) {
                continue;
            }
            return true;
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean canEdit() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable download(File file0) {

        class com.dji.industry.pilot.playback.data.model.GroupMedia.1 implements ObservableOnSubscribe {
            final File cPv;
            long cTa;
            long geR;
            List geS;
            final GroupMedia geT;
            int index;

            com.dji.industry.pilot.playback.data.model.GroupMedia.1(GroupMedia groupMedia0, File file0) {
            }

            private void QQOOOOOO(ObservableEmitter observableEmitter0) throws Exception {
            }

            private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressModel progressModel0) throws Exception {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressModel progressModel0) throws Exception {
            }

            private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, Media media0) throws Exception {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, ProgressModel progressModel0) throws Exception {
                ProgressModel progressModel1 = new ProgressModel();
                progressModel1.QQOOOOOOOO(progressModel0.getTotal());
                progressModel1.QQOOOOOOO(progressModel0.apq());
                progressModel1.Uuuuuuuuuuuu(progressModel0.bAc());
                progressModel1.uW(this.geS.size());
                progressModel1.setIndex(this.index - 1);
                if(progressModel0.bAb() == State.SUCCESS && this.index >= this.geS.size()) {
                    progressModel1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.SUCCESS);
                }
                else {
                    progressModel1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State.EXECUTING);
                }
                observableEmitter0.onNext(progressModel1);
                if(progressModel1.bAb() == State.SUCCESS) {
                    observableEmitter0.onComplete();
                }
            }

            private boolean bAa() throws Exception {
            }

            public static void lambda$2-U_hzfokBdJw7L3q25IjGbMvOY(com.dji.industry.pilot.playback.data.model.GroupMedia.1 groupMedia$10, ProgressModel progressModel0) {
            }

            public static boolean lambda$HYHjHRxWHCuHxIRa_Rn9-i_J0dI(ProgressModel progressModel0) {
            }

            public static ObservableSource lambda$RCHaJGql6qu8hULaWFl94Wo0MpA(File file0, Media media0) {
                return com.dji.industry.pilot.playback.data.model.GroupMedia.1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(file0, media0);
            }

            public static boolean lambda$fz9ORudEJ6i3ET54Jk_DB3zuxm0(com.dji.industry.pilot.playback.data.model.GroupMedia.1 groupMedia$10) {
            }

            public static void lambda$htlGYRdKxNpYuGdBS8SuxEk4qcA(com.dji.industry.pilot.playback.data.model.GroupMedia.1 groupMedia$10, ObservableEmitter observableEmitter0) {
                groupMedia$10.QQOOOOOO(observableEmitter0);
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public CustomCameraType getCustomCameraType() {
        return Media.-CC.$default$getCustomCameraType(this);
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public float getDurationInSeconds() {
        return ((Media)this.mSubMediaList.get(0)).getDurationInSeconds();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public float getFrameRate() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getHeight() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getIndex() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public MediaEncodeType getMediaEncodeType() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getMediaTypeName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getMimeType() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getName() {
        return ((Media)this.mSubMediaList.get(0)).getName();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Orientation getOrientation() {
        return ((Media)this.mSubMediaList.get(0)).getOrientation();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getOrigin() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getOriginName() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getOriginPath() {
        return ((Media)this.mSubMediaList.get(0)).getOriginPath();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public PhotoPanoramaMode getPhotoPanoramaMode() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getPreview() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getPreviewPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public ShootPhotoMode getShootPhotoMode() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public long getSize() {
    }

    public List getSubMediaList() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public Observable getThumbnail() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public String getThumbnailPath() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public long getTimeCreated() {
        return ((Media)this.mSubMediaList.get(0)).getTimeCreated();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public int getWidth() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean is4KResolution() {
        return ((Media)this.mSubMediaList.get(0)).is4KResolution();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isDownloadSupported() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isGroupMedia() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isImage() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isLastFile() {
        if(this.geP.size() < 1) {
            return true;
        }
        DroneMedia droneMedia0 = (DroneMedia)this.geP.get(this.geP.size() - 1);
        return droneMedia0 == null ? false : droneMedia0.isLastFile();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isOriginExist() {
        for(Object object0: this.mSubMediaList) {
            if(((Media)object0).isOriginExist()) {
                continue;
            }
            return false;
        }
        return true;
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isPreviewExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isThumbnailExist() {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public boolean isVideo() {
        return ((Media)this.mSubMediaList.get(0)).isVideo();
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public void setIsLastFile(boolean z) {
        if(this.geP.size() < 1) {
            return;
        }
        DroneMedia droneMedia0 = (DroneMedia)this.geP.get(this.geP.size() - 1);
        if(droneMedia0 != null) {
            droneMedia0.setIsLastFile(z);
        }
    }

    @Override  // com.dji.industry.pilot.playback.data.model.Media
    public void setOriginPath(String s) {
    }

    public boolean uV(int v) {
    }
}

