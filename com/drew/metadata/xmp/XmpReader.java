package com.drew.metadata.xmp;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMetaFactory;
import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.StringValue;
import java.util.Collections;

public class XmpReader implements JpegSegmentMetadataReader {
    private static final String hTt;
    private static final String hTu;
    private static final String hTv;
    private static final String hTw;
    private static final int hTx;
    private static final int hTy;

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metadata metadata0) {
    }

    private static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metadata metadata0, byte[] arr_b, String s, byte[] arr_b1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringValue stringValue0, Metadata metadata0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Metadata metadata0, JpegSegmentType jpegSegmentType0) {
        byte[] arr_b = null;
        String s = null;
        for(Object object0: iterable0) {
            byte[] arr_b1 = (byte[])object0;
            if(arr_b1.length >= 29 && (("http://ns.adobe.com/xap/1.0/\u0000".equalsIgnoreCase(new String(arr_b1, 0, 29))) || ("XMP".equalsIgnoreCase(new String(arr_b1, 0, 3))))) {
                byte[] arr_b2 = new byte[arr_b1.length - 29];
                System.arraycopy(arr_b1, 29, arr_b2, 0, arr_b2.length);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b2, metadata0);
                s = XmpReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(metadata0);
                continue;
            }
            if(s == null || arr_b1.length < 35 || !"http://ns.adobe.com/xmp/extension/\u0000".equalsIgnoreCase(new String(arr_b1, 0, 35))) {
                continue;
            }
            arr_b = XmpReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(metadata0, arr_b1, s, arr_b);
        }
        if(arr_b != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, metadata0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Metadata metadata0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Metadata metadata0, Directory directory0) {
        XmpDirectory xmpDirectory0 = new XmpDirectory();
        if(directory0 != null) {
            xmpDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(directory0);
        }
        try {
            xmpDirectory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XMPMetaFactory.Illlllllllllllll(s));
        }
        catch(XMPException xMPException0) {
            xmpDirectory0.pr("Error processing XMP data: " + xMPException0.getMessage());
        }
        if(!xmpDirectory0.isEmpty()) {
            metadata0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmpDirectory0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, Metadata metadata0, Directory directory0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Metadata metadata0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, metadata0, null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Metadata metadata0, Directory directory0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, 0, arr_b.length, metadata0, directory0);
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable ccu() {
        return Collections.singletonList(JpegSegmentType.APP1);
    }
}

