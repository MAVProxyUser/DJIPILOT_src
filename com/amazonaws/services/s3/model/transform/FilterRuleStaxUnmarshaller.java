package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.model.FilterRule;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

class FilterRuleStaxUnmarshaller implements Unmarshaller {
    private static FilterRuleStaxUnmarshaller instance;

    static {
    }

    public static FilterRuleStaxUnmarshaller getInstance() {
    }

    public FilterRule unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        int v = staxUnmarshallerContext0.getCurrentDepth();
        int v1 = staxUnmarshallerContext0.isStartOfDocument() ? v + 3 : v + 1;
        FilterRule filterRule0 = new FilterRule();
    alab1:
        do {
        label_3:
            int v2 = staxUnmarshallerContext0.nextEvent();
            if(v2 == 1) {
                return filterRule0;
            }
            switch(v2) {
                case 2: {
                    goto label_8;
                }
                case 3: {
                    continue alab1;
                }
            }
            goto label_3;
        label_8:
            if(staxUnmarshallerContext0.testExpression("Name", v1)) {
                filterRule0.setName(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                goto label_3;
            }
            if(!staxUnmarshallerContext0.testExpression("Value", v1)) {
                goto label_3;
            }
            filterRule0.setValue(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
            goto label_3;
        }
        while(staxUnmarshallerContext0.getCurrentDepth() >= v);
        return filterRule0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

