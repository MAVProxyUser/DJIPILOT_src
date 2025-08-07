package com.drew.metadata.iptc;

import com.drew.imaging.jpeg.JpegSegmentMetadataReader;
import com.drew.imaging.jpeg.JpegSegmentType;
import com.drew.lang.SequentialReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.StringValue;
import java.io.IOException;
import java.nio.charset.Charset;

public class IptcReader implements JpegSegmentMetadataReader {
    private static final byte hQw;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Directory directory0, int v, int v1, int v2) throws IOException {
        StringValue[] arr_stringValue1;
        StringValue stringValue0;
        Charset charset0;
        int v3 = v << 8 | v1;
        if(v2 == 0) {
            directory0.setString(v3, "");
            return;
        }
        if(v3 == 0x100) {
        label_13:
            if(v2 >= 2) {
                int v4 = sequentialReader0.CH();
                sequentialReader0.skip(((long)(v2 - 2)));
                directory0.setInt(v3, v4);
                return;
            }
        }
        else {
            switch(v3) {
                case 346: {
                    goto label_7;
                }
                case 0x20A: {
                    directory0.setInt(0x20A, sequentialReader0.CI());
                    sequentialReader0.skip(((long)(v2 - 1)));
                    return;
                }
                case 278: 
                case 378: 
                case 0x200: 
                case 582: {
                    goto label_13;
                }
            }
            goto label_18;
        label_7:
            byte[] arr_b = sequentialReader0.getBytes(v2);
            directory0.setString(346, (Iso2022Converter.Illlllllllllllll(arr_b) == null ? new String(arr_b) : Iso2022Converter.Illlllllllllllll(arr_b)));
            return;
        }
    label_18:
        String s = directory0.getString(346);
        if(s == null) {
            charset0 = null;
        }
        else {
            try {
                charset0 = Charset.forName(s);
            }
            catch(Throwable unused_ex) {
                charset0 = null;
            }
        }
        if(s == null) {
            byte[] arr_b1 = sequentialReader0.getBytes(v2);
            Charset charset1 = Iso2022Converter.Illllllllllllll(arr_b1);
            stringValue0 = charset1 == null ? new StringValue(arr_b1, null) : new StringValue(arr_b1, charset1);
        }
        else {
            stringValue0 = sequentialReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v2, charset0);
        }
        if(directory0.zz(v3)) {
            StringValue[] arr_stringValue = directory0.zB(v3);
            if(arr_stringValue == null) {
                arr_stringValue1 = new StringValue[1];
            }
            else {
                StringValue[] arr_stringValue2 = new StringValue[arr_stringValue.length + 1];
                System.arraycopy(arr_stringValue, 0, arr_stringValue2, 0, arr_stringValue.length);
                arr_stringValue1 = arr_stringValue2;
            }
            arr_stringValue1[arr_stringValue1.length - 1] = stringValue0;
            directory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v3, arr_stringValue1);
            return;
        }
        directory0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v3, stringValue0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Metadata metadata0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SequentialReader sequentialReader0, Metadata metadata0, long v, Directory directory0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, Metadata metadata0, JpegSegmentType jpegSegmentType0) {
    }

    @Override  // com.drew.imaging.jpeg.JpegSegmentMetadataReader
    public Iterable ccu() {
    }
}

