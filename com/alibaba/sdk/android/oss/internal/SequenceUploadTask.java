package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.TaskCancelException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.zip.CheckedInputStream;

public class SequenceUploadTask extends BaseMultipartUploadTask implements Callable {
    private File boG;
    private List boH;
    private OSSSharedPreferences boI;
    private File boJ;
    private long boL;

    public SequenceUploadTask(ResumableUploadRequest resumableUploadRequest0, OSSCompletedCallback oSSCompletedCallback0, ExecutionContext executionContext0, InternalRequestOperation internalRequestOperation0) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public void Www(int v, int v1, int v2) {
        UploadPartRequest uploadPartRequest0;
        RandomAccessFile randomAccessFile1;
        RandomAccessFile randomAccessFile0 = null;
        try {
            if(this.bnP.zD().isCancelled()) {
                return;
            }
            ++this.bnW;
            this.Wwww(v, v1, v2);
            randomAccessFile1 = new RandomAccessFile(this.bnS, "r");
            uploadPartRequest0 = new UploadPartRequest(((ResumableUploadRequest)this.bnZ).getBucketName(), ((ResumableUploadRequest)this.bnZ).yl(), this.bnT, v + 1);
            goto label_17;
        }
        catch(ServiceException serviceException0) {
            uploadPartRequest0 = null;
            goto label_50;
        }
        catch(Exception exception0) {
            goto label_42;
            try {
                uploadPartRequest0 = new UploadPartRequest(((ResumableUploadRequest)this.bnZ).getBucketName(), ((ResumableUploadRequest)this.bnZ).yl(), this.bnT, v + 1);
                goto label_17;
            }
            catch(ServiceException serviceException0) {
            }
            catch(Exception exception0) {
                goto label_40;
            }
            catch(Throwable throwable0) {
                goto label_63;
            }
            uploadPartRequest0 = null;
            goto label_48;
            try {
            label_17:
                long v3 = ((long)v) * ((ResumableUploadRequest)this.bnZ).getPartSize();
                byte[] arr_b = new byte[v1];
                randomAccessFile1.seek(v3);
                randomAccessFile1.readFully(arr_b, 0, v1);
                uploadPartRequest0.Wwwwwwwwwwwwwwwwwwww(arr_b);
                uploadPartRequest0.setMd5Digest(BinaryUtil.Wwwwwwwwwwwwwwwwwwwwwwww(arr_b));
                uploadPartRequest0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ResumableUploadRequest)this.bnZ).zn());
                UploadPartResult uploadPartResult0 = this.bnO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadPartRequest0);
                PartETag partETag0 = new PartETag(uploadPartRequest0.getPartNumber(), uploadPartResult0.getETag());
                partETag0.setPartSize(((long)v1));
                if(this.bnY) {
                    partETag0.Kkkkkkkkkkkkkkkkkk(uploadPartResult0.zb().longValue());
                }
                this.bnN.add(partETag0);
                this.bnX += (long)v1;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(partETag0);
                if(this.bnP.zD().isCancelled()) {
                    throw new ClientException("[ErrorMessage]: sequence upload task cancel", new TaskCancelException("sequence upload task cancel"), Boolean.valueOf(true));
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bnZ, this.bnX, this.bnU);
            }
            catch(ServiceException serviceException0) {
                goto label_48;
            }
            catch(Exception exception0) {
                goto label_40;
            }
            catch(Throwable throwable0) {
                goto label_63;
            }
            try {
                randomAccessFile1.close();
            }
            catch(IOException iOException0) {
                OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iOException0);
                return;
            }
            return;
            try {
                throw new ClientException("[ErrorMessage]: sequence upload task cancel", new TaskCancelException("sequence upload task cancel"), Boolean.valueOf(true));
            }
            catch(ServiceException serviceException0) {
                goto label_48;
            }
            catch(Exception exception0) {
                goto label_40;
            }
            catch(Throwable throwable0) {
            }
            goto label_63;
        label_40:
            randomAccessFile0 = randomAccessFile1;
            try {
            label_42:
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exception0);
            }
            catch(Throwable throwable0) {
                goto label_61;
            }
            if(randomAccessFile0 != null) {
                try {
                    randomAccessFile0.close();
                }
                catch(IOException iOException0) {
                    OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iOException0);
                    return;
                }
                return;
            label_48:
                randomAccessFile0 = randomAccessFile1;
                try {
                label_50:
                    if(serviceException0.getStatusCode() == 409) {
                        PartETag partETag1 = new PartETag(uploadPartRequest0.getPartNumber(), serviceException0.getPartEtag());
                        partETag1.setPartSize(((long)uploadPartRequest0.zA().length));
                        if(this.bnY) {
                            partETag1.Kkkkkkkkkkkkkkkkkk(new CheckedInputStream(new ByteArrayInputStream(uploadPartRequest0.zA()), new CRC64()).getChecksum().getValue());
                        }
                        this.bnN.add(partETag1);
                        this.bnX += (long)v1;
                    }
                    else {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(serviceException0);
                    }
                    goto label_71;
                }
                catch(Throwable throwable0) {
                    goto label_61;
                }
            }
            return;
        }
        catch(Throwable throwable0) {
        label_61:
            randomAccessFile1 = randomAccessFile0;
        }
    label_63:
        if(randomAccessFile1 != null) {
            try {
                randomAccessFile1.close();
                throw throwable0;
            }
            catch(IOException iOException1) {
            }
            OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iOException1);
        }
        throw throwable0;
    label_71:
        if(randomAccessFile0 != null) {
            try {
                randomAccessFile0.close();
                return;
            }
            catch(IOException iOException0) {
            }
            OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iOException0);
            return;
        }
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartETag partETag0) throws Exception {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
        if(this.bnQ == null || !exception0.getMessage().equals(this.bnQ.getMessage())) {
            this.bnQ = exception0;
        }
        OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(exception0);
        if((this.bnP.zD().isCancelled()) && !this.bnR) {
            this.bnR = true;
        }
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void xS() {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void xT() throws IOException, ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected CompleteMultipartUploadResult xU() throws IOException, ServiceException, ClientException, InterruptedException {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void ya() throws IOException, ServiceException, ClientException {
    }

    protected ResumableUploadResult yu() throws IOException, ClientException, ServiceException, InterruptedException {
    }
}

