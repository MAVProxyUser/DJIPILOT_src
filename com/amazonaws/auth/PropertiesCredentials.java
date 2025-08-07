package com.amazonaws.auth;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesCredentials implements AWSCredentials {
    private final String accessKey;
    private final String secretAccessKey;

    public PropertiesCredentials(File file0) throws IOException {
    }

    public PropertiesCredentials(InputStream inputStream0) throws IOException {
        Properties properties0 = new Properties();
        try {
            properties0.load(inputStream0);
        }
        catch(Throwable throwable0) {
            try {
                inputStream0.close();
            }
            catch(Exception unused_ex) {
            }
            throw throwable0;
        }
        try {
            inputStream0.close();
        }
        catch(Exception unused_ex) {
        }
        if(properties0.getProperty("accessKey") != null && properties0.getProperty("secretKey") != null) {
            this.accessKey = properties0.getProperty("accessKey");
            this.secretAccessKey = properties0.getProperty("secretKey");
            return;
        }
        throw new IllegalArgumentException("The specified properties data doesn\'t contain the expected properties \'accessKey\' and \'secretKey\'.");
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSAccessKeyId() {
    }

    @Override  // com.amazonaws.auth.AWSCredentials
    public String getAWSSecretKey() {
    }
}

