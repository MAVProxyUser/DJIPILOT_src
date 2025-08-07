package com.amap.api.maps.model;

import android.graphics.Typeface;
import com.autonavi.amap.mapcore.interfaces.IText;

public final class Text {
    public static final int ALIGN_BOTTOM;
    public static final int ALIGN_CENTER_HORIZONTAL;
    public static final int ALIGN_CENTER_VERTICAL;
    public static final int ALIGN_LEFT;
    public static final int ALIGN_RIGHT;
    public static final int ALIGN_TOP;
    private IText textDelegate;

    public Text(IText iText0) {
    }

    public void destroy() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getAlignX() {
        try {
            return this.textDelegate.getAlignX();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0;
        }
    }

    public int getAlignY() {
    }

    public int getBackgroundColor() {
    }

    public int getFontColor() {
        try {
            return this.textDelegate.getFontColor();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0;
        }
    }

    public int getFontSize() {
    }

    public String getId() {
    }

    public Object getObject() {
        return this.textDelegate.getObject();
    }

    public LatLng getPosition() {
        try {
            return this.textDelegate.getPosition();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    public float getRotate() {
        return this.textDelegate.getRotateAngle();
    }

    public String getText() {
    }

    public Typeface getTypeface() {
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isVisible() {
    }

    public void remove() {
    }

    public void setAlign(int v, int v1) {
    }

    public void setBackgroundColor(int v) {
    }

    public void setFontColor(int v) {
    }

    public void setFontSize(int v) {
    }

    public void setObject(Object object0) {
    }

    public void setPosition(LatLng latLng0) {
    }

    public void setRotate(float f) {
        try {
            this.textDelegate.setRotateAngle(f);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setText(String s) {
    }

    public void setTypeface(Typeface typeface0) {
    }

    public void setVisible(boolean z) {
        try {
            this.textDelegate.setVisible(z);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void setZIndex(float f) {
    }
}

