package com.adobe.xmp.impl;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.options.SerializeOptions;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

public class XMPSerializerHelper {
    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, SerializeOptions serializeOptions0) throws XMPException {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, SerializeOptions serializeOptions0) throws XMPException {
        if(serializeOptions0 == null) {
            serializeOptions0 = new SerializeOptions();
        }
        serializeOptions0.Uuuuuuuu(true);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(0x800);
        XMPSerializerHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMetaImpl0, byteArrayOutputStream0, serializeOptions0);
        try {
            return byteArrayOutputStream0.toString(serializeOptions0.getEncoding());
        }
        catch(UnsupportedEncodingException unused_ex) {
            return byteArrayOutputStream0.toString();
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaImpl xMPMetaImpl0, OutputStream outputStream0, SerializeOptions serializeOptions0) throws XMPException {
    }
}

