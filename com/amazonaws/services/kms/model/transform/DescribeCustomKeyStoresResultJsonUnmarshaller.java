package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.DescribeCustomKeyStoresResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class DescribeCustomKeyStoresResultJsonUnmarshaller implements Unmarshaller {
    private static DescribeCustomKeyStoresResultJsonUnmarshaller instance;

    public static DescribeCustomKeyStoresResultJsonUnmarshaller getInstance() {
        if(DescribeCustomKeyStoresResultJsonUnmarshaller.instance == null) {
            DescribeCustomKeyStoresResultJsonUnmarshaller.instance = new DescribeCustomKeyStoresResultJsonUnmarshaller();
        }
        return DescribeCustomKeyStoresResultJsonUnmarshaller.instance;
    }

    public DescribeCustomKeyStoresResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

