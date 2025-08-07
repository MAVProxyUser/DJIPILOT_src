package com.amazonaws.auth;

import com.amazonaws.Request;

public class NoOpSigner implements Signer {
    @Override  // com.amazonaws.auth.Signer
    public void sign(Request request0, AWSCredentials aWSCredentials0) {
    }
}

