package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.model.NotificationConfiguration;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import java.util.Map.Entry;

abstract class NotificationConfigurationStaxUnmarshaller implements Unmarshaller {
    protected abstract NotificationConfiguration createConfiguration();

    protected abstract boolean handleXmlEvent(NotificationConfiguration arg1, StaxUnmarshallerContext arg2, int arg3) throws Exception;

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }

    public Map.Entry unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
    }
}

