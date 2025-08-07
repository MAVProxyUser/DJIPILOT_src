package com.mapbox.mapboxsdk.style.layers;

import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.exceptions.ConversionException;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.utils.ColorUtils;

public class PropertyValue {
    private static final String TAG;
    public final String name;
    public final Object value;

    public PropertyValue(String s, Object object0) {
        this.name = s;
        this.value = object0;
    }

    public boolean czD() {
    }

    public Expression czE() {
    }

    public Integer czF() {
        if(this.isValue()) {
            Object object0 = this.value;
            if((object0 instanceof String)) {
                try {
                    return ColorUtils.sp(((String)object0));
                }
                catch(ConversionException conversionException0) {
                    Logger.e("Mbgl-PropertyValue", String.format("%s could not be converted to a Color int: %s", this.name, conversionException0.getMessage()));
                    MapStrictMode.ac(conversionException0);
                    return null;
                }
            }
        }
        Logger.e("Mbgl-PropertyValue", String.format("%s is not a String value and can not be converted to a color it", this.name));
        return null;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Object getValue() {
    }

    @Override
    public int hashCode() {
        int v = this.name.hashCode() * 0x1F;
        return this.value == null ? v : v + this.value.hashCode();
    }

    public boolean isNull() {
    }

    public boolean isValue() {
    }

    @Override
    public String toString() {
        return String.format("%s: %s", this.name, this.value);
    }
}

