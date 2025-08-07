package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectId;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.util.StringUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;

class S3ObjectWrapper implements Closeable {
    private final S3ObjectId id;
    private final S3Object s3obj;

    S3ObjectWrapper(S3Object s3Object0, S3ObjectId s3ObjectId0) {
    }

    @Override
    public void close() throws IOException {
    }

    ContentCryptoScheme encryptionSchemeOf(Map map0) {
    }

    private static String from(InputStream inputStream0) throws IOException {
        if(inputStream0 == null) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        try {
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, StringUtils.UTF8));
            while(true) {
                String s = bufferedReader0.readLine();
                if(s == null) {
                    break;
                }
                stringBuilder0.append(s);
            }
        }
        catch(Throwable throwable0) {
            inputStream0.close();
            throw throwable0;
        }
        inputStream0.close();
        return stringBuilder0.toString();
    }

    String getBucketName() {
    }

    String getKey() {
    }

    S3ObjectInputStream getObjectContent() {
    }

    ObjectMetadata getObjectMetadata() {
    }

    String getRedirectLocation() {
    }

    S3Object getS3Object() {
        return this.s3obj;
    }

    public S3ObjectId getS3ObjectId() {
    }

    final boolean hasEncryptionInfo() {
    }

    final boolean isInstructionFile() {
        Map map0 = this.s3obj.getObjectMetadata().getUserMetadata();
        return map0 != null && (map0.containsKey("x-amz-crypto-instr-file"));
    }

    void setBucketName(String s) {
    }

    void setKey(String s) {
    }

    void setObjectContent(S3ObjectInputStream s3ObjectInputStream0) {
    }

    void setObjectContent(InputStream inputStream0) {
    }

    void setObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    void setRedirectLocation(String s) {
    }

    String toJsonString() {
    }

    @Override
    public String toString() {
    }
}

