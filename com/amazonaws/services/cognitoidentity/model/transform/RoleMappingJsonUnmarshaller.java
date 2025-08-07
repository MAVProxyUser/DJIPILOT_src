package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.RoleMapping;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class RoleMappingJsonUnmarshaller implements Unmarshaller {
    private static RoleMappingJsonUnmarshaller instance;

    public static RoleMappingJsonUnmarshaller getInstance() {
        if(RoleMappingJsonUnmarshaller.instance == null) {
            RoleMappingJsonUnmarshaller.instance = new RoleMappingJsonUnmarshaller();
        }
        return RoleMappingJsonUnmarshaller.instance;
    }

    public RoleMapping unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        if(!awsJsonReader0.isContainer()) {
            awsJsonReader0.skipValue();
            return null;
        }
        RoleMapping roleMapping0 = new RoleMapping();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s = awsJsonReader0.nextName();
            if(s.equals("Type")) {
                roleMapping0.setType(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("AmbiguousRoleResolution")) {
                roleMapping0.setAmbiguousRoleResolution(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("RulesConfiguration")) {
                roleMapping0.setRulesConfiguration(RulesConfigurationTypeJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return roleMapping0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

