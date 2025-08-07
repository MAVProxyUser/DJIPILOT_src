package com.amazonaws.http;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.transform.VoidStaxUnmarshaller;
import org.xmlpull.v1.XmlPullParserFactory;

public class StaxResponseHandler implements HttpResponseHandler {
    private static final XmlPullParserFactory XML_PULL_PARSER_FACTORY;
    private static final Log log;
    private Unmarshaller responseUnmarshaller;

    static {
    }

    public StaxResponseHandler(Unmarshaller unmarshaller0) {
        this.responseUnmarshaller = unmarshaller0;
        if(this.responseUnmarshaller == null) {
            this.responseUnmarshaller = new VoidStaxUnmarshaller();
        }
    }

    public AmazonWebServiceResponse handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public Object handle(HttpResponse httpResponse0) throws Exception {
    }

    @Override  // com.amazonaws.http.HttpResponseHandler
    public boolean needsConnectionLeftOpen() {
        return false;
    }

    protected void registerAdditionalMetadataExpressions(StaxUnmarshallerContext staxUnmarshallerContext0) {
    }
}

