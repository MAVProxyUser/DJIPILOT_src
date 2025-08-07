package com.amazonaws.auth;

import com.amazonaws.Request;
import java.util.Date;

public interface Presigner {
    void presignRequest(Request arg1, AWSCredentials arg2, Date arg3);
}

