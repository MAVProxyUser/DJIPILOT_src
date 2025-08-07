package com.adobe.xmp;

import com.adobe.xmp.impl.XMPMetaParser;
import com.adobe.xmp.options.ParseOptions;
import com.adobe.xmp.options.SerializeOptions;
import java.io.InputStream;
import java.io.OutputStream;

public final class XMPMetaFactory {
    private static XMPSchemaRegistry aYu;
    private static XMPVersionInfo aYv;

    static {
    }

    public static XMPMeta Illlllllllllllll(String s) throws XMPException {
    }

    public static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b) throws XMPException {
    }

    public static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) throws XMPException {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, SerializeOptions serializeOptions0) throws XMPException {
    }

    public static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ParseOptions parseOptions0) throws XMPException {
    }

    public static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ParseOptions parseOptions0) throws XMPException {
    }

    public static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, ParseOptions parseOptions0) throws XMPException {
        return XMPMetaParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, parseOptions0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, OutputStream outputStream0) throws XMPException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, OutputStream outputStream0, SerializeOptions serializeOptions0) throws XMPException {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMeta xMPMeta0, SerializeOptions serializeOptions0) throws XMPException {
    }

    public static XMPSchemaRegistry rR() {
    }

    public static XMPMeta rS() {
    }

    public static XMPVersionInfo rT() {

        final class com.adobe.xmp.XMPMetaFactory.1 implements XMPVersionInfo {
            @Override  // com.adobe.xmp.XMPVersionInfo
            public int getMajor() {
            }

            @Override  // com.adobe.xmp.XMPVersionInfo
            public String getMessage() {
            }

            @Override  // com.adobe.xmp.XMPVersionInfo
            public int getMicro() {
            }

            @Override  // com.adobe.xmp.XMPVersionInfo
            public int getMinor() {
            }

            @Override  // com.adobe.xmp.XMPVersionInfo
            public boolean isDebug() {
            }

            @Override  // com.adobe.xmp.XMPVersionInfo
            public int rU() {
            }

            @Override
            public String toString() {
                return "Adobe XMP Core 5.1.0-jc003";
            }
        }

    }

    public static void reset() {
    }
}

