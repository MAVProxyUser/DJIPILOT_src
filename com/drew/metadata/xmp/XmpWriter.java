package com.drew.metadata.xmp;

import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPMeta;
import com.adobe.xmp.XMPMetaFactory;
import com.adobe.xmp.options.SerializeOptions;
import com.drew.metadata.Metadata;
import java.io.OutputStream;

public class XmpWriter {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, Metadata metadata0) {
        XmpDirectory xmpDirectory0 = (XmpDirectory)metadata0.Kkkkkkkkkkkkkkkkkkkk(XmpDirectory.class);
        if(xmpDirectory0 == null) {
            return false;
        }
        XMPMeta xMPMeta0 = xmpDirectory0.cnq();
        try {
            XMPMetaFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xMPMeta0, outputStream0, new SerializeOptions().Lllll(true));
            return true;
        }
        catch(XMPException xMPException0) {
            xMPException0.printStackTrace();
            return false;
        }
    }
}

