package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.IOException;
import java.util.concurrent.Callable;

public class MultipartUploadTask extends BaseMultipartUploadTask implements Callable {
    public MultipartUploadTask(InternalRequestOperation internalRequestOperation0, MultipartUploadRequest multipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0, ExecutionContext executionContext0) {
        super(internalRequestOperation0, multipartUploadRequest0, oSSCompletedCallback0, executionContext0);
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void Wwww(int v, int v1, int v2) throws Exception {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void xS() {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void xT() throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected CompleteMultipartUploadResult xU() throws IOException, ServiceException, ClientException, InterruptedException {

        class com.alibaba.sdk.android.oss.internal.MultipartUploadTask.1 implements Runnable {
            final int bos;
            final int bot;
            final MultipartUploadTask bou;
            final int val$byteCount;

            com.alibaba.sdk.android.oss.internal.MultipartUploadTask.1(MultipartUploadTask multipartUploadTask0, int v, int v1, int v2) {
            }

            @Override
            public void run() {
            }
        }

    }
}

