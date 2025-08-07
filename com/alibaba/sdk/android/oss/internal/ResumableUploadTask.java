package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PartSummary;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

public class ResumableUploadTask extends BaseMultipartUploadTask implements Callable {
    private File boG;
    private List boH;
    private OSSSharedPreferences boI;
    private File boJ;

    public ResumableUploadTask(ResumableUploadRequest resumableUploadRequest0, OSSCompletedCallback oSSCompletedCallback0, ExecutionContext executionContext0, InternalRequestOperation internalRequestOperation0) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartETag partETag0) throws Exception {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void xS() {
        if(this.bnT != null) {
            AbortMultipartUploadRequest abortMultipartUploadRequest0 = new AbortMultipartUploadRequest(((ResumableUploadRequest)this.bnZ).getBucketName(), ((ResumableUploadRequest)this.bnZ).yl(), this.bnT);
            this.bnO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(abortMultipartUploadRequest0, null).yh();
        }
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void xT() throws IOException, ClientException, ServiceException {
        int v1;
        boolean z;
        Map map0;
        if(!OSSUtils.isEmptyString(((ResumableUploadRequest)this.bnZ).zy())) {
            OSSLog.Oooooooooo(("[initUploadId] - mUploadFilePath : " + this.bod));
            String s = BinaryUtil.Llllllll(this.bod);
            OSSLog.Oooooooooo(("[initUploadId] - mRequest.getPartSize() : " + ((ResumableUploadRequest)this.bnZ).getPartSize()));
            this.boG = new File(((ResumableUploadRequest)this.bnZ).zy() + File.separator + BinaryUtil.Wwwwwwwwwwwwwwwwwwwwwwwww((s + ((ResumableUploadRequest)this.bnZ).getBucketName() + ((ResumableUploadRequest)this.bnZ).yl() + ((ResumableUploadRequest)this.bnZ).getPartSize() + (this.bnY ? "-crc64" : "")).getBytes()));
            if(this.boG.exists()) {
                BufferedReader bufferedReader0 = new BufferedReader(new FileReader(this.boG));
                this.bnT = bufferedReader0.readLine();
                bufferedReader0.close();
            }
            OSSLog.Oooooooooo(("[initUploadId] - mUploadId : " + this.bnT));
            if(!OSSUtils.isEmptyString(this.bnT)) {
                if(this.bnY) {
                    File file0 = new File(((ResumableUploadRequest)this.bnZ).zy() + File.separator + this.bnT);
                    if(file0.exists()) {
                        ObjectInputStream objectInputStream0 = new ObjectInputStream(new FileInputStream(file0));
                        try {
                            map0 = (Map)objectInputStream0.readObject();
                            goto label_20;
                        }
                        catch(ClassNotFoundException classNotFoundException0) {
                            map0 = null;
                            goto label_24;
                            try {
                            label_20:
                                file0.delete();
                            }
                            catch(ClassNotFoundException classNotFoundException0) {
                                try {
                                label_24:
                                    OSSLog.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(classNotFoundException0);
                                }
                                catch(Throwable throwable0) {
                                    objectInputStream0.close();
                                    file0.delete();
                                    throw throwable0;
                                }
                            }
                            catch(Throwable throwable0) {
                                objectInputStream0.close();
                                file0.delete();
                                throw throwable0;
                            }
                        }
                        catch(Throwable throwable0) {
                            objectInputStream0.close();
                            file0.delete();
                            throw throwable0;
                        }
                        objectInputStream0.close();
                        file0.delete();
                    }
                    else {
                        map0 = null;
                    }
                }
                else {
                    map0 = null;
                }
                int v = 0;
                do {
                label_38:
                    ListPartsRequest listPartsRequest0 = new ListPartsRequest(((ResumableUploadRequest)this.bnZ).getBucketName(), ((ResumableUploadRequest)this.bnZ).yl(), this.bnT);
                    if(v > 0) {
                        listPartsRequest0.setPartNumberMarker(Integer.valueOf(v));
                    }
                    OSSAsyncTask oSSAsyncTask0 = this.bnO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listPartsRequest0, null);
                    try {
                        ListPartsResult listPartsResult0 = (ListPartsResult)oSSAsyncTask0.yg();
                        z = listPartsResult0.isTruncated();
                        v = listPartsResult0.zk();
                        List list0 = listPartsResult0.getParts();
                        v1 = 0;
                        while(true) {
                        label_47:
                            if(v1 >= list0.size()) {
                                goto label_67;
                            }
                            PartSummary partSummary0 = (PartSummary)list0.get(v1);
                            PartETag partETag0 = new PartETag(partSummary0.getPartNumber(), partSummary0.getETag());
                            partETag0.setPartSize(partSummary0.getSize());
                            if(map0 != null && map0.size() > 0 && (map0.containsKey(Integer.valueOf(partETag0.getPartNumber())))) {
                                partETag0.Kkkkkkkkkkkkkkkkkk(((Long)map0.get(Integer.valueOf(partETag0.getPartNumber()))).longValue());
                            }
                            OSSLog.Oooooooooo(("[initUploadId] -  " + v1 + " part.getPartNumber() : " + partSummary0.getPartNumber()));
                            OSSLog.Oooooooooo(("[initUploadId] -  " + v1 + " part.getSize() : " + partSummary0.getSize()));
                            this.bnN.add(partETag0);
                            this.bnX += partSummary0.getSize();
                            this.boH.add(Integer.valueOf(partSummary0.getPartNumber()));
                            break;
                        }
                    }
                    catch(ServiceException serviceException0) {
                        if(serviceException0.getStatusCode() == 404) {
                            this.bnT = null;
                            z = false;
                            goto label_67;
                        }
                        throw serviceException0;
                    }
                    ++v1;
                    goto label_47;
                label_67:
                    oSSAsyncTask0.yh();
                    if(z) {
                        goto label_38;
                    }
                    break;
                }
                while(true);
            }
            if(!this.boG.exists() && !this.boG.createNewFile()) {
                throw new ClientException("Can\'t create file at path: " + this.boG.getAbsolutePath() + "\nPlease make sure the directory exist!");
            }
        }
        if(OSSUtils.isEmptyString(this.bnT)) {
            InitiateMultipartUploadRequest initiateMultipartUploadRequest0 = new InitiateMultipartUploadRequest(((ResumableUploadRequest)this.bnZ).getBucketName(), ((ResumableUploadRequest)this.bnZ).yl(), ((ResumableUploadRequest)this.bnZ).yv());
            this.bnT = ((InitiateMultipartUploadResult)this.bnO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(initiateMultipartUploadRequest0, null).yg()).getUploadId();
            File file1 = this.boG;
            if(file1 != null) {
                BufferedWriter bufferedWriter0 = new BufferedWriter(new FileWriter(file1));
                bufferedWriter0.write(this.bnT);
                bufferedWriter0.close();
            }
        }
        ((ResumableUploadRequest)this.bnZ).setUploadId(this.bnT);
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected CompleteMultipartUploadResult xU() throws IOException, ServiceException, ClientException, InterruptedException {
        return this.yu();
    }

    @Override  // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void ya() throws IOException, ServiceException, ClientException {
    }

    protected ResumableUploadResult yu() throws IOException, ClientException, ServiceException, InterruptedException {
        long v = this.bnX;
        this.xV();
        int v2 = this.boc[0];
        int v3 = this.boc[1];
        if(this.bnN.size() > 0 && this.boH.size() > 0) {
            if(this.bnX <= this.bnU) {
                long v4 = ((PartETag)this.bnN.get(0)).getPartSize();
                OSSLog.Oooooooooo(("[initUploadId] - firstPartSize : " + v4));
                if(v4 > 0L && v4 != ((long)v2) && v4 < this.bnU) {
                    throw new ClientException("current part size " + v2 + " setting is inconsistent with before " + v4);
                }
                long v5 = TextUtils.isEmpty(this.boI.Lll(this.bnT)) ? this.bnX : ((long)Long.valueOf(this.boI.Lll(this.bnT)));
                if(this.bob != null) {
                    this.bob.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bnZ, v5, this.bnU);
                }
                this.boI.removeKey(this.bnT);
                goto label_17;
            }
            throw new ClientException("The uploading file is inconsistent with before");
        }
    label_17:
        this.bnW = this.bnN.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            if((this.boH.size() == 0 || !this.boH.contains(Integer.valueOf(v1 + 1))) && this.bnM != null) {
                if(v1 == v3 - 1) {
                    v2 = (int)(this.bnU - v);
                }
                v += (long)v2;
                this.bnM.execute(new Runnable(v1, v2, v3) {
                    final ResumableUploadTask boK;
                    final int bos;
                    final int bot;
                    final int val$byteCount;

                    @Override
                    public void run() {
                    }
                });
            }
        }
        if(this.dn(v3)) {
            Object object0 = this.mLock;
            synchronized(object0) {
                this.mLock.wait();
            }
        }
        this.ya();
        CompleteMultipartUploadResult completeMultipartUploadResult0 = this.xY();
        ResumableUploadResult resumableUploadResult0 = completeMultipartUploadResult0 == null ? null : new ResumableUploadResult(completeMultipartUploadResult0);
        File file0 = this.boG;
        if(file0 != null) {
            file0.delete();
        }
        File file1 = this.boJ;
        if(file1 != null) {
            file1.delete();
        }
        this.xZ();
        return resumableUploadResult0;
    }
}

