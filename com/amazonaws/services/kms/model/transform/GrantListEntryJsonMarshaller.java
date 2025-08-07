package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GrantListEntry;
import com.amazonaws.util.json.AwsJsonWriter;

class GrantListEntryJsonMarshaller {
    private static GrantListEntryJsonMarshaller instance;

    public static GrantListEntryJsonMarshaller getInstance() {
    }

    public void marshall(GrantListEntry grantListEntry0, AwsJsonWriter awsJsonWriter0) throws Exception {
        awsJsonWriter0.beginObject();
        if(grantListEntry0.getKeyId() != null) {
            awsJsonWriter0.name("KeyId");
            awsJsonWriter0.value(grantListEntry0.getKeyId());
        }
        if(grantListEntry0.getGrantId() != null) {
            awsJsonWriter0.name("GrantId");
            awsJsonWriter0.value(grantListEntry0.getGrantId());
        }
        if(grantListEntry0.getName() != null) {
            awsJsonWriter0.name("Name");
            awsJsonWriter0.value(grantListEntry0.getName());
        }
        if(grantListEntry0.getCreationDate() != null) {
            awsJsonWriter0.name("CreationDate");
            awsJsonWriter0.value(grantListEntry0.getCreationDate());
        }
        if(grantListEntry0.getGranteePrincipal() != null) {
            awsJsonWriter0.name("GranteePrincipal");
            awsJsonWriter0.value(grantListEntry0.getGranteePrincipal());
        }
        if(grantListEntry0.getRetiringPrincipal() != null) {
            awsJsonWriter0.name("RetiringPrincipal");
            awsJsonWriter0.value(grantListEntry0.getRetiringPrincipal());
        }
        if(grantListEntry0.getIssuingAccount() != null) {
            awsJsonWriter0.name("IssuingAccount");
            awsJsonWriter0.value(grantListEntry0.getIssuingAccount());
        }
        if(grantListEntry0.getOperations() != null) {
            awsJsonWriter0.name("Operations");
            awsJsonWriter0.beginArray();
            for(Object object0: grantListEntry0.getOperations()) {
                String s = (String)object0;
                if(s == null) {
                    continue;
                }
                awsJsonWriter0.value(s);
            }
            awsJsonWriter0.endArray();
        }
        if(grantListEntry0.getConstraints() != null) {
            awsJsonWriter0.name("Constraints");
            GrantConstraintsJsonMarshaller.getInstance().marshall(grantListEntry0.getConstraints(), awsJsonWriter0);
        }
        awsJsonWriter0.endObject();
    }
}

