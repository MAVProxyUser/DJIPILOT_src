package com.autonavi.base.ae.gmap.gloverlay;

import android.content.Context;
import android.graphics.Bitmap;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import java.io.Serializable;
import java.util.List;
import java.util.Vector;

public abstract class BaseMapOverlay implements Serializable {
    protected Context mContext;
    protected int mEngineID;
    protected GLOverlay mGLOverlay;
    protected Vector mItemList;
    protected int mLastFocusedIndex;
    protected IAMapDelegate mMapView;
    private static final long serialVersionUID;

    public BaseMapOverlay(int v, Context context0, IAMap iAMap0) {
    }

    public abstract void addItem(Object arg1);

    public boolean clear() {
    }

    public void clearFocus() {
        this.mLastFocusedIndex = -1;
    }

    public GLOverlay getGLOverlay() {
    }

    public final Object getItem(int v) {
    }

    public List getItems() {
    }

    public int getSize() {
    }

    protected abstract void iniGLOverlay();

    public boolean isClickable() {
        return this.mGLOverlay == null ? false : this.mGLOverlay.isClickable();
    }

    public boolean isVisible() {
    }

    public void releaseInstance() {
        this.mMapView.queueEvent(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    public boolean removeAll() {
    }

    public void removeItem(int v) {
    }

    public void removeItem(Object object0) {
        Vector vector0;
        if(object0 == null) {
            return;
        }
        try {
            vector0 = this.mItemList;
            __monitor_enter(vector0);
        }
        catch(IndexOutOfBoundsException unused_ex) {
            return;
        }
        try {
            this.removeItem(this.mItemList.indexOf(object0));
            __monitor_exit(vector0);
            return;
        label_8:
            __monitor_exit(vector0);
        }
        catch(Throwable throwable0) {
            goto label_8;
        }
        try {
            throw throwable0;
        }
        catch(IndexOutOfBoundsException unused_ex) {
        }
    }

    public abstract void resumeMarker(Bitmap arg1);

    public void setClickable(boolean z) {
    }

    public void setVisible(boolean z) {
    }
}

