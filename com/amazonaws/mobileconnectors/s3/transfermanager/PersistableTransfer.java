package com.amazonaws.mobileconnectors.s3.transfermanager;

import com.amazonaws.services.s3.model.ResponseHeaderOverrides;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.JsonUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

public abstract class PersistableTransfer {
    public static PersistableTransfer deserializeFrom(InputStream inputStream0) {
        boolean z;
        ResponseHeaderOverrides responseHeaderOverrides0;
        long[] arr_v;
        String s5;
        String s4;
        String s3;
        String s2;
        String s1;
        long v1;
        long v;
        String s;
        AwsJsonReader awsJsonReader0 = JsonUtils.getJsonReader(new BufferedReader(new InputStreamReader(inputStream0, StringUtils.UTF8)));
        try {
            awsJsonReader0.beginObject();
            s = null;
            v = -1L;
            v1 = -1L;
            s1 = null;
            s2 = null;
            s3 = null;
            s4 = null;
            s5 = null;
            arr_v = null;
            responseHeaderOverrides0 = null;
            z = false;
            while(awsJsonReader0.hasNext()) {
                String s6 = awsJsonReader0.nextName();
                if(s6.equals("pauseType")) {
                    s = awsJsonReader0.nextString();
                    continue;
                }
                if(s6.equals("bucketName")) {
                    s3 = awsJsonReader0.nextString();
                    continue;
                }
                if(s6.equals("key")) {
                    s4 = awsJsonReader0.nextString();
                    continue;
                }
                if(s6.equals("file")) {
                    s1 = awsJsonReader0.nextString();
                    continue;
                }
                if(s6.equals("multipartUploadId")) {
                    s2 = awsJsonReader0.nextString();
                    continue;
                }
                if(s6.equals("partSize")) {
                    v = Long.parseLong(awsJsonReader0.nextString());
                    continue;
                }
                if(s6.equals("mutlipartUploadThreshold")) {
                    v1 = Long.parseLong(awsJsonReader0.nextString());
                    continue;
                }
                if(s6.equals("versionId")) {
                    s5 = awsJsonReader0.nextString();
                    continue;
                }
                if(s6.equals("range")) {
                    awsJsonReader0.beginArray();
                    long[] arr_v1 = {Long.parseLong(awsJsonReader0.nextString()), Long.parseLong(awsJsonReader0.nextString())};
                    awsJsonReader0.endArray();
                    arr_v = arr_v1;
                    continue;
                }
                if(s6.equals("responseHeaders")) {
                    ResponseHeaderOverrides responseHeaderOverrides1 = new ResponseHeaderOverrides();
                    awsJsonReader0.beginObject();
                    while(awsJsonReader0.hasNext()) {
                        String s7 = awsJsonReader0.nextName();
                        if(s7.equals("contentType")) {
                            responseHeaderOverrides1.setContentType(awsJsonReader0.nextString());
                            continue;
                        }
                        if(s7.equals("contentLanguage")) {
                            responseHeaderOverrides1.setContentLanguage(awsJsonReader0.nextString());
                            continue;
                        }
                        if(s7.equals("expires")) {
                            responseHeaderOverrides1.setExpires(awsJsonReader0.nextString());
                            continue;
                        }
                        if(s7.equals("cacheControl")) {
                            responseHeaderOverrides1.setCacheControl(awsJsonReader0.nextString());
                            continue;
                        }
                        if(s7.equals("contentDisposition")) {
                            responseHeaderOverrides1.setContentDisposition(awsJsonReader0.nextString());
                            continue;
                        }
                        if(s7.equals("contentEncoding")) {
                            responseHeaderOverrides1.setContentEncoding(awsJsonReader0.nextString());
                            continue;
                        }
                        awsJsonReader0.skipValue();
                    }
                    awsJsonReader0.endObject();
                    responseHeaderOverrides0 = responseHeaderOverrides1;
                    continue;
                }
                if(s6.equals("isRequesterPays")) {
                    z = Boolean.parseBoolean(awsJsonReader0.nextString());
                    continue;
                }
                awsJsonReader0.skipValue();
            }
            awsJsonReader0.endObject();
        }
        catch(IOException iOException0) {
            throw new IllegalStateException(iOException0);
        }
        if("download".equals(s)) {
            return new PersistableDownload(s3, s4, s5, arr_v, responseHeaderOverrides0, z, s1);
        }
        if("upload".equals(s)) {
            return new PersistableUpload(s3, s4, s1, s2, v, v1);
        }
        throw new UnsupportedOperationException("Unsupported paused transfer type: " + s);
    }

    public static PersistableTransfer deserializeFrom(String s) {
    }

    public abstract String serialize();

    public final void serialize(OutputStream outputStream0) throws IOException {
        outputStream0.write(this.serialize().getBytes(StringUtils.UTF8));
        outputStream0.flush();
    }
}

