package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

public abstract class BaseMultipartUploadTask implements Callable {
    protected final int bnH;
    protected final int bnI;
    protected final int bnJ;
    protected final int bnK;
    protected final int bnL;
    protected ThreadPoolExecutor bnM;
    protected List bnN;
    protected InternalRequestOperation bnO;
    protected ExecutionContext bnP;
    protected Exception bnQ;
    protected boolean bnR;
    protected File bnS;
    protected String bnT;
    protected long bnU;
    protected int bnV;
    protected int bnW;
    protected long bnX;
    protected boolean bnY;
    protected MultipartUploadRequest bnZ;
    protected OSSCompletedCallback boa;
    protected OSSProgressCallback bob;
    protected int[] boc;
    protected String bod;
    protected Object mLock;

    public BaseMultipartUploadTask(InternalRequestOperation internalRequestOperation0, MultipartUploadRequest multipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0, ExecutionContext executionContext0) {
    }

    protected void Www(int v, int v1, int v2) {
    }

    protected void Wwww(int v, int v1, int v2) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipartUploadRequest multipartUploadRequest0, long v, long v1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartETag partETag0) throws Exception {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception arg1);

    @Override
    public Object call() throws Exception {
    }

    protected boolean dn(int v) {
        return this.bnN.size() != v;
    }

    protected abstract void xS();

    protected abstract void xT() throws IOException, ClientException, ServiceException;

    protected abstract CompleteMultipartUploadResult xU() throws IOException, ServiceException, ClientException, InterruptedException;

    protected void xV() throws ClientException {
    }

    public CompleteMultipartUploadResult xW() throws Exception {
    }

    protected void xX() throws ClientException {
        this.bod = this.bnZ.ym();
        this.bnX = 0L;
        this.bnS = new File(this.bod);
        this.bnU = this.bnS.length();
        if(this.bnU != 0L) {
            this.Wwwwwwwwwwwwwwwwwww(this.boc);
            long v = this.bnZ.getPartSize();
            int v1 = this.boc[1];
            OSSLog.Oooooooooo(("[checkInitData] - partNumber : " + v1));
            OSSLog.Oooooooooo(("[checkInitData] - partSize : " + v));
            if(v1 > 1 && v < 0x19000L) {
                throw new ClientException("Part size must be greater than or equal to 100KB!");
            }
            return;
        }
        throw new ClientException("file length must not be 0");
    }

    protected CompleteMultipartUploadResult xY() throws ClientException, ServiceException {

        class com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask.2 implements Comparator {
            final BaseMultipartUploadTask boe;

            com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask.2(BaseMultipartUploadTask baseMultipartUploadTask0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartETag partETag0, PartETag partETag1) {
                if(partETag0.getPartNumber() < partETag1.getPartNumber()) {
                    return -1;
                }
                return partETag0.getPartNumber() <= partETag1.getPartNumber() ? 0 : 1;
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PartETag)object0), ((PartETag)object1));
            }
        }

    }

    protected void xZ() {
    }

    protected void ya() throws IOException, ServiceException, ClientException {
    }

    protected void yb() {
    }

    class com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask.1 implements ThreadFactory {
        final BaseMultipartUploadTask boe;

        com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask.1(BaseMultipartUploadTask baseMultipartUploadTask0) {
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

