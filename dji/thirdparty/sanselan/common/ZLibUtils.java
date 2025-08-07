package dji.thirdparty.sanselan.common;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

public class ZLibUtils extends BinaryFileFunctions {
    public final byte[] deflate(byte[] arr_b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        DeflaterOutputStream deflaterOutputStream0 = new DeflaterOutputStream(byteArrayOutputStream0);
        deflaterOutputStream0.write(arr_b);
        deflaterOutputStream0.close();
        return byteArrayOutputStream0.toByteArray();
    }

    public final byte[] inflate(byte[] arr_b) throws IOException {
        return this.getStreamBytes(new InflaterInputStream(new ByteArrayInputStream(arr_b)));
    }
}

