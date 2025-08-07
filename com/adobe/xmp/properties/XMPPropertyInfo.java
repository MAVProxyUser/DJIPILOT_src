package com.adobe.xmp.properties;

import com.adobe.xmp.options.PropertyOptions;

public interface XMPPropertyInfo extends XMPProperty {
    String getNamespace();

    String getPath();

    @Override  // com.adobe.xmp.properties.XMPProperty
    String getValue();

    @Override  // com.adobe.xmp.properties.XMPProperty
    PropertyOptions sl();
}

