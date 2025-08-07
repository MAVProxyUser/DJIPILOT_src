package com.dji.mapkit.core.places;

import com.dji.mapkit.core.models.DJILatLng;

public class DJIPoiItem {
    String address;
    DJILatLng gpC;
    String name;

    private DJIPoiItem() {
    }

    public DJIPoiItem(String s, String s1, DJILatLng dJILatLng0) {
    }

    public void Illllllllllllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    public DJILatLng bSX() {
        return this.gpC;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(!this.name.equals(((DJIPoiItem)object0).name)) {
                return false;
            }
            return this.address.equals(((DJIPoiItem)object0).address) ? this.gpC.equals(((DJIPoiItem)object0).gpC) : false;
        }
        return false;
    }

    public String getAddress() {
    }

    public String getName() {
    }

    @Override
    public int hashCode() {
    }

    public void setAddress(String s) {
    }

    public void setName(String s) {
        this.name = s;
    }

    @Override
    public String toString() {
    }
}

