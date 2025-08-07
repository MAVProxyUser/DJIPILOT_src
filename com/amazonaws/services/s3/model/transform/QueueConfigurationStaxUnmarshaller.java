package com.amazonaws.services.s3.model.transform;

import com.amazonaws.services.s3.model.NotificationConfiguration;
import com.amazonaws.services.s3.model.QueueConfiguration;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller;
import com.amazonaws.transform.StaxUnmarshallerContext;

class QueueConfigurationStaxUnmarshaller extends NotificationConfigurationStaxUnmarshaller {
    private static QueueConfigurationStaxUnmarshaller instance;

    static {
        QueueConfigurationStaxUnmarshaller.instance = new QueueConfigurationStaxUnmarshaller();
    }

    @Override  // com.amazonaws.services.s3.model.transform.NotificationConfigurationStaxUnmarshaller
    protected NotificationConfiguration createConfiguration() {
    }

    protected QueueConfiguration createConfiguration() {
        return new QueueConfiguration();
    }

    public static QueueConfigurationStaxUnmarshaller getInstance() {
        return QueueConfigurationStaxUnmarshaller.instance;
    }

    @Override  // com.amazonaws.services.s3.model.transform.NotificationConfigurationStaxUnmarshaller
    protected boolean handleXmlEvent(NotificationConfiguration notificationConfiguration0, StaxUnmarshallerContext staxUnmarshallerContext0, int v) throws Exception {
    }

    protected boolean handleXmlEvent(QueueConfiguration queueConfiguration0, StaxUnmarshallerContext staxUnmarshallerContext0, int v) throws Exception {
        if(staxUnmarshallerContext0.testExpression("Queue", v)) {
            queueConfiguration0.setQueueARN(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
            return true;
        }
        return false;
    }
}

