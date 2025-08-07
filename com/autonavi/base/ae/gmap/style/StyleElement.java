package com.autonavi.base.ae.gmap.style;

public class StyleElement {
    public int lineWidth;
    public float opacity;
    public int styleElementType;
    public int textureId;
    public int value;
    public int visible;

    public StyleElement() {
        this.value = 0;
        this.textureId = 0;
        this.opacity = 1.0f;
        this.lineWidth = 0;
        this.visible = 1;
    }
}

