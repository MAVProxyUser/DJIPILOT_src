package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.CustomKeyStoresListEntry;
import com.amazonaws.util.json.AwsJsonWriter;

class CustomKeyStoresListEntryJsonMarshaller {
    private static CustomKeyStoresListEntryJsonMarshaller instance;

    public static CustomKeyStoresListEntryJsonMarshaller getInstance() {
        if(CustomKeyStoresListEntryJsonMarshaller.instance == null) {
            CustomKeyStoresListEntryJsonMarshaller.instance = new CustomKeyStoresListEntryJsonMarshaller();
        }
        return CustomKeyStoresListEntryJsonMarshaller.instance;
    }

    public void marshall(CustomKeyStoresListEntry customKeyStoresListEntry0, AwsJsonWriter awsJsonWriter0) throws Exception {
    }
}

