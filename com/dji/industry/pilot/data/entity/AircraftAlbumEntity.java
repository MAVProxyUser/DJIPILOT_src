package com.dji.industry.pilot.data.entity;

import java.io.Serializable;
import net.tsz.afinal.db.sqlite.OneToManyLazyLoader;

public class AircraftAlbumEntity implements Serializable {
    private OneToManyLazyLoader medias;
    private String name;
    private String serialNumber;

    public OneToManyLazyLoader getMedias() {
    }

    public String getName() {
        return this.name;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public void setMedias(OneToManyLazyLoader oneToManyLazyLoader0) {
    }

    public void setName(String s) {
    }

    public void setSerialNumber(String s) {
    }
}

