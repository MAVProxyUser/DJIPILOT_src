package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.Tag;
import com.amazonaws.util.json.AwsJsonWriter;

class TagJsonMarshaller {
    private static TagJsonMarshaller instance;

    public static TagJsonMarshaller getInstance() {
        if(TagJsonMarshaller.instance == null) {
            TagJsonMarshaller.instance = new TagJsonMarshaller();
        }
        return TagJsonMarshaller.instance;
    }

    public void marshall(Tag tag0, AwsJsonWriter awsJsonWriter0) throws Exception {
    }
}

