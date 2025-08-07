package com.dji.industry.pilot.domain.model.media;

import java.io.File;
import java.io.Serializable;

public interface Media extends Serializable {
    boolean canDownload();

    MediaDetailsMap getAllDetails();

    Long getDateModified();

    float getDurationInSeconds();

    File getFile();

    int getIndex();

    String getLocalName();

    MediaDetailsMap getMainDetails();

    Object getMediaEncodeType();

    String getMimeType();

    String getName();

    int getOrientation();

    String getOrigin();

    int getPanoramaMode();

    String getPreview();

    int getShootPhotoModeValue();

    Long getSize();

    String getThumbnail();

    boolean is4KResolution();

    boolean isGif();

    boolean isImage();

    boolean isOriginExists();

    boolean isPanorama();

    boolean isSelected();

    boolean isSpherePanorama();

    boolean isThumbnailExists();

    boolean isVideo();

    void setOrigin(String arg1);

    void setPreview(String arg1);

    void setSelected(boolean arg1);

    void setThumbnail(String arg1);
}

