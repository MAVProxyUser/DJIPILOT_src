package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.auth.Signer;
import com.amazonaws.http.ExecutionContext;
import java.net.URI;
import java.util.List;

public class S3ExecutionContext extends ExecutionContext {
    private Signer signer;

    public S3ExecutionContext(List list0, boolean z, AmazonWebServiceClient amazonWebServiceClient0) {
    }

    @Override  // com.amazonaws.http.ExecutionContext
    public Signer getSignerByURI(URI uRI0) {
    }

    @Override  // com.amazonaws.http.ExecutionContext
    public void setSigner(Signer signer0) {
    }
}

