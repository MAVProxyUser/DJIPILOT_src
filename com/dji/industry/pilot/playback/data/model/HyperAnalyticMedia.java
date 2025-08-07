package com.dji.industry.pilot.playback.data.model;

import com.dji.frame.util.MD5;
import com.dji.industry.pilot.playback.data.fetcher.MediaFetcher;
import dji.sdk.media.MediaFile;

public class HyperAnalyticMedia extends DroneMedia {
    public HyperAnalyticMedia(MediaFile mediaFile0, MediaFetcher mediaFetcher0) {
    }

    @Override  // com.dji.industry.pilot.playback.data.model.DroneMedia
    protected String bzU() {
        return "hyper_" + MD5.ct((this.getMediaFile().getIndex() + this.getMediaFile().getSubIndex() + "_" + this.getMediaFile().getTimeCreatedOrg() + "_" + this.getMediaFile().getFileSize())) + "_" + this.getMediaFile().getTimeCreated();
    }
}

