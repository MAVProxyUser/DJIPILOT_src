package com.alibaba.sdk.android.oss.exception;

import java.io.IOException;

public class InconsistentException extends IOException {
    private Long clientChecksum;
    private String requestId;
    private Long serverChecksum;

    public InconsistentException(Long long0, Long long1, String s) {
    }

    @Override
    public String getMessage() {
    }
}

