package com.amap.api.maps.model;

import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.interfaces.IglModel;

public class GL3DModel extends BasePointOverlay {
    private final IglModel mModel;

    public GL3DModel(IglModel iglModel0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void destroy() {
    }

    public float getAngle() {
        try {
            return this.mModel.getRotateAngle();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return 0.0f;
        }
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public String getId() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public Object getObject() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public LatLng getPosition() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public float getRotateAngle() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public String getSnippet() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public String getTitle() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public boolean isVisible() {
        try {
            return this.mModel.isVisible();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return false;
        }
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void remove() {
        try {
            this.mModel.remove();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    public void setAngle(float f) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setAnimation(Animation animation0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setGeoPoint(IPoint iPoint0) {
    }

    public void setModelFixedLength(int v) {
        try {
            this.mModel.setModelFixedLength(v);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setObject(Object object0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setPosition(LatLng latLng0) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setRotateAngle(float f) {
        try {
            this.mModel.setRotateAngle(f);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setSnippet(String s) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setTitle(String s) {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void setVisible(boolean z) {
    }

    public void setZoomLimit(float f) {
        IglModel iglModel0 = this.mModel;
        if(iglModel0 != null) {
            iglModel0.setZoomLimit(f);
        }
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public void showInfoWindow() {
    }

    @Override  // com.amap.api.maps.model.BasePointOverlay
    public boolean startAnimation() {
    }
}

