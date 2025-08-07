package com.dji.industry.pilot.data.repository.object;

import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.model.media.MediaDetailsMap;
import dji.sdk.media.MediaFile;
import java.io.File;

public class AircraftMedia implements Media {
    private MediaFile mediaFile;
    private MetadataItem metadata;
    private String mimeType;
    private String origin;
    private String preview;
    private boolean selected;
    private String thumbnail;

    public AircraftMedia(MediaFile mediaFile0) {
    }

    private String aim() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean canDownload() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public MediaDetailsMap getAllDetails() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public Long getDateModified() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public float getDurationInSeconds() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public File getFile() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public int getIndex() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public String getLocalName() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public MediaDetailsMap getMainDetails() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public Object getMediaEncodeType() {
    }

    public MediaFile getMediaFile() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public String getMimeType() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public String getName() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public int getOrientation() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public String getOrigin() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public int getPanoramaMode() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public String getPreview() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public int getShootPhotoModeValue() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public Long getSize() {
        return this.mediaFile.getFileSize();
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public String getThumbnail() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean is4KResolution() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isGif() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isImage() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isOriginExists() {
        return StringUtil.isEmpty(this.origin) ? false : new File(this.origin).exists();
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isPanorama() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isSelected() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isSpherePanorama() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isThumbnailExists() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public boolean isVideo() {
        return this.mimeType.startsWith("video");
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public void setOrigin(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public void setPreview(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public void setSelected(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Media
    public void setThumbnail(String s) {
    }

    class com.dji.industry.pilot.data.repository.object.AircraftMedia.1 {
        static final int[] cSj;

        static {
        }
    }

}

