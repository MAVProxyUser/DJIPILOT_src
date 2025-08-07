package dji.thirdparty.afinal.http.entityhandler;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntity;

public class StringEntityHandler {
    public Object handleEntity(HttpEntity httpEntity0, EntityCallBack entityCallBack0, String s) throws IOException {
        if(httpEntity0 == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        byte[] arr_b = new byte[0x400];
        long v = httpEntity0.getContentLength();
        InputStream inputStream0 = httpEntity0.getContent();
        long v1;
        for(v1 = 0L; true; v1 = v3) {
            int v2 = inputStream0.read(arr_b);
            if(v2 == -1) {
                break;
            }
            byteArrayOutputStream0.write(arr_b, 0, v2);
            long v3 = v1 + ((long)v2);
            if(entityCallBack0 != null) {
                entityCallBack0.callBack(v, v3, false);
            }
        }
        if(entityCallBack0 != null) {
            entityCallBack0.callBack(v, v1, true);
        }
        byte[] arr_b1 = byteArrayOutputStream0.toByteArray();
        byteArrayOutputStream0.close();
        inputStream0.close();
        return new String(arr_b1, s);
    }
}

