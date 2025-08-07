package com.amazonaws.mobile.config;

import android.content.Context;
import com.amazonaws.ClientConfiguration;

public interface AWSConfigurable {
    AWSConfigurable initialize(Context arg1) throws Exception;

    AWSConfigurable initialize(Context arg1, AWSConfiguration arg2) throws Exception;

    AWSConfigurable initialize(Context arg1, AWSConfiguration arg2, ClientConfiguration arg3) throws Exception;
}

