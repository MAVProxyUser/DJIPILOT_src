package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.RulesConfigurationType;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.ListUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class RulesConfigurationTypeJsonUnmarshaller implements Unmarshaller {
    private static RulesConfigurationTypeJsonUnmarshaller instance;

    public static RulesConfigurationTypeJsonUnmarshaller getInstance() {
    }

    public RulesConfigurationType unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        if(!awsJsonReader0.isContainer()) {
            awsJsonReader0.skipValue();
            return null;
        }
        RulesConfigurationType rulesConfigurationType0 = new RulesConfigurationType();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            if(awsJsonReader0.nextName().equals("Rules")) {
                rulesConfigurationType0.setRules(new ListUnmarshaller(MappingRuleJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return rulesConfigurationType0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

