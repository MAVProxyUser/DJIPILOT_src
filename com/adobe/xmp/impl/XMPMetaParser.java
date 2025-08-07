package com.adobe.xmp.impl;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMeta;
import com.adobe.xmp.options.ParseOptions;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

public class XMPMetaParser {
    private static final Object aZR;
    private static DocumentBuilderFactory factory;

    static {
        XMPMetaParser.aZR = new Object();
        XMPMetaParser.factory = XMPMetaParser.sn();
    }

    private static Document Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ParseOptions parseOptions0) throws XMPException {
    }

    private static Document Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ParseOptions parseOptions0) throws XMPException {
        if((object0 instanceof InputStream)) {
            return XMPMetaParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((InputStream)object0), parseOptions0);
        }
        return (object0 instanceof byte[]) ? XMPMetaParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ByteBuffer(((byte[])object0)), parseOptions0) : XMPMetaParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((String)object0), parseOptions0);
    }

    private static Document Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ParseOptions parseOptions0) throws XMPException {
    }

    public static XMPMeta Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ParseOptions parseOptions0) throws XMPException {
    }

    private static Document Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, ParseOptions parseOptions0) throws XMPException {
    }

    private static Document Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputSource inputSource0) throws XMPException {
    }

    private static Object[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, boolean z, Object[] arr_object) {
    }

    private static DocumentBuilderFactory sn() {
    }
}

