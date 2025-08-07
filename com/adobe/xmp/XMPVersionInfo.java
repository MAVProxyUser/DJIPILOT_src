package com.adobe.xmp;

public interface XMPVersionInfo {
    int getMajor();

    String getMessage();

    int getMicro();

    int getMinor();

    boolean isDebug();

    int rU();
}

