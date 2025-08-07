package com.amazonaws.transform;

public class VoidStaxUnmarshaller implements Unmarshaller {
    public Object unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((StaxUnmarshallerContext)object0));
    }
}

