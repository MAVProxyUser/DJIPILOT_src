package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.util.StringUtils;
import java.io.InputStream;

public class S3StringResponseHandler extends AbstractS3ResponseHandler {
    private static final int DEFAULT_BYTE_SIZE;

    public AmazonWebServiceResponse handle(HttpResponse httpResponse0) throws Exception {
        AmazonWebServiceResponse amazonWebServiceResponse0 = this.parseResponseMetadata(httpResponse0);
        byte[] arr_b = new byte[0x400];
        StringBuilder stringBuilder0 = new StringBuilder();
        InputStream inputStream0 = httpResponse0.getContent();
        while(true) {
            int v = inputStream0.read(arr_b);
            if(v <= 0) {
                break;
            }
            stringBuilder0.append(new String(arr_b, 0, v, StringUtils.UTF8));
        }
        amazonWebServiceResponse0.setResult(stringBuilder0.toString());
        return amazonWebServiceResponse0;
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }
}

