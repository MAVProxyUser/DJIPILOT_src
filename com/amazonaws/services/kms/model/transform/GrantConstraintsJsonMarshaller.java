package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GrantConstraints;
import com.amazonaws.util.json.AwsJsonWriter;
import java.util.Map.Entry;

class GrantConstraintsJsonMarshaller {
    private static GrantConstraintsJsonMarshaller instance;

    public static GrantConstraintsJsonMarshaller getInstance() {
    }

    public void marshall(GrantConstraints grantConstraints0, AwsJsonWriter awsJsonWriter0) throws Exception {
        awsJsonWriter0.beginObject();
        if(grantConstraints0.getEncryptionContextSubset() != null) {
            awsJsonWriter0.name("EncryptionContextSubset");
            awsJsonWriter0.beginObject();
            for(Object object0: grantConstraints0.getEncryptionContextSubset().entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                String s = (String)map$Entry0.getValue();
                if(s == null) {
                    continue;
                }
                awsJsonWriter0.name(((String)map$Entry0.getKey()));
                awsJsonWriter0.value(s);
            }
            awsJsonWriter0.endObject();
        }
        if(grantConstraints0.getEncryptionContextEquals() != null) {
            awsJsonWriter0.name("EncryptionContextEquals");
            awsJsonWriter0.beginObject();
            for(Object object1: grantConstraints0.getEncryptionContextEquals().entrySet()) {
                Map.Entry map$Entry1 = (Map.Entry)object1;
                String s1 = (String)map$Entry1.getValue();
                if(s1 == null) {
                    continue;
                }
                awsJsonWriter0.name(((String)map$Entry1.getKey()));
                awsJsonWriter0.value(s1);
            }
            awsJsonWriter0.endObject();
        }
        awsJsonWriter0.endObject();
    }
}

