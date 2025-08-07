package com.amazonaws.auth;

import com.amazonaws.Request;

public interface Signer {
    void sign(Request arg1, AWSCredentials arg2);
}

