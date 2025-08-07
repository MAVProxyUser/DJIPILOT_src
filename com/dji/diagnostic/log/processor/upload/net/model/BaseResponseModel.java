package com.dji.diagnostic.log.processor.upload.net.model;

import java.io.Serializable;

public class BaseResponseModel implements Serializable {
    public static class ResultMsg {
        public int code;
        public String message;

    }

    public Object data;
    public ResultMsg result;

    public int getCode() {
    }

    public String getMsg() {
    }

    public boolean isSuccess() {
        return this.result.code == 0;
    }
}

