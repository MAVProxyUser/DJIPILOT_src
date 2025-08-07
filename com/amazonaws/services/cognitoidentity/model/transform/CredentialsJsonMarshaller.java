package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.Credentials;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Date;

class CredentialsJsonMarshaller {
    private static CredentialsJsonMarshaller instance;

    public static CredentialsJsonMarshaller getInstance() {
    }

    public void marshall(Credentials credentials0, AwsJsonWriter awsJsonWriter0) throws Exception {
        awsJsonWriter0.beginObject();
        if(credentials0.getAccessKeyId() != null) {
            String s = credentials0.getAccessKeyId();
            awsJsonWriter0.name("AccessKeyId");
            awsJsonWriter0.value(s);
        }
        if(credentials0.getSecretKey() != null) {
            String s1 = credentials0.getSecretKey();
            awsJsonWriter0.name("SecretKey");
            awsJsonWriter0.value(s1);
        }
        if(credentials0.getSessionToken() != null) {
            String s2 = credentials0.getSessionToken();
            awsJsonWriter0.name("SessionToken");
            awsJsonWriter0.value(s2);
        }
        if(credentials0.getExpiration() != null) {
            Date date0 = credentials0.getExpiration();
            awsJsonWriter0.name("Expiration");
            awsJsonWriter0.value(date0);
        }
        awsJsonWriter0.endObject();
    }
}

