package com.alibaba.sdk.android.oss.internal;

import android.content.Context;
import android.net.Proxy;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.AppendObjectRequest;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.CreateBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteObjectRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLRequest;
import com.alibaba.sdk.android.oss.model.GetBucketInfoRequest;
import com.alibaba.sdk.android.oss.model.GetObjectACLRequest;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetSymlinkRequest;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectRequest;
import com.alibaba.sdk.android.oss.model.ImagePersistRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkRequest;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectRequest;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackRequest;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import com.alibaba.sdk.android.oss.network.OSSRequestTask;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;

public class InternalRequestOperation {
    private Context applicationContext;
    private OSSCredentialProvider bkZ;
    private ClientConfiguration blc;
    private static final int bok;
    private static final int bol;
    private URI bom;
    private OkHttpClient bon;
    private int boo;
    private volatile URI endpoint;
    private static ExecutorService executorService;

    static {
    }

    public InternalRequestOperation(Context context0, OSSCredentialProvider oSSCredentialProvider0, ClientConfiguration clientConfiguration0) {

        class com.alibaba.sdk.android.oss.internal.InternalRequestOperation.3 implements HostnameVerifier {
            final InternalRequestOperation boq;

            com.alibaba.sdk.android.oss.internal.InternalRequestOperation.3() {
                InternalRequestOperation.this = internalRequestOperation0;
                super();
            }

            @Override  // javax.net.ssl.HostnameVerifier
            public boolean verify(String s, SSLSession sSLSession0) {
                return HttpsURLConnection.getDefaultHostnameVerifier().verify(InternalRequestOperation.this.bom.getHost(), sSLSession0);
            }
        }

    }

    public InternalRequestOperation(Context context0, URI uRI0, OSSCredentialProvider oSSCredentialProvider0, ClientConfiguration clientConfiguration0) {

        class com.alibaba.sdk.android.oss.internal.InternalRequestOperation.2 implements HostnameVerifier {
            final URI bop;
            final InternalRequestOperation boq;

            com.alibaba.sdk.android.oss.internal.InternalRequestOperation.2(InternalRequestOperation internalRequestOperation0, URI uRI0) {
            }

            @Override  // javax.net.ssl.HostnameVerifier
            public boolean verify(String s, SSLSession sSLSession0) {
                return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.bop.getHost(), sSLSession0);
            }
        }

    }

    private long Wwwwwwww(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0) throws ClientException {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortMultipartUploadRequest abortMultipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest appendObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {

        class com.alibaba.sdk.android.oss.internal.InternalRequestOperation.5 implements OSSCompletedCallback {
            final InternalRequestOperation boq;
            final OSSCompletedCallback bor;

            com.alibaba.sdk.android.oss.internal.InternalRequestOperation.5(InternalRequestOperation internalRequestOperation0, OSSCompletedCallback oSSCompletedCallback0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest appendObjectRequest0, ClientException clientException0, ServiceException serviceException0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest appendObjectRequest0, AppendObjectResult appendObjectResult0) {
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, ClientException clientException0, ServiceException serviceException0) {
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0) {
            }
        }

    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest completeMultipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        RequestMessage requestMessage0 = new RequestMessage();
        requestMessage0.Xxxx(completeMultipartUploadRequest0.yo());
        requestMessage0.setEndpoint(this.endpoint);
        requestMessage0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpMethod.POST);
        requestMessage0.setBucketName(completeMultipartUploadRequest0.getBucketName());
        requestMessage0.Uuuu(completeMultipartUploadRequest0.yl());
        requestMessage0.Uuuuu(OSSUtils.Wwwwwwwww(completeMultipartUploadRequest0.getPartETags()));
        requestMessage0.getParameters().put("uploadId", completeMultipartUploadRequest0.getUploadId());
        if(completeMultipartUploadRequest0.yA() != null) {
            requestMessage0.getHeaders().put("x-oss-callback", OSSUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completeMultipartUploadRequest0.yA()));
        }
        if(completeMultipartUploadRequest0.yB() != null) {
            requestMessage0.getHeaders().put("x-oss-callback-var", OSSUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completeMultipartUploadRequest0.yB()));
        }
        OSSUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestMessage0.getHeaders(), completeMultipartUploadRequest0.yv());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestMessage0, completeMultipartUploadRequest0);
        ExecutionContext executionContext0 = new ExecutionContext(this.ye(), completeMultipartUploadRequest0, this.applicationContext);
        if(oSSCompletedCallback0 != null) {
            executionContext0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OSSCompletedCallback(oSSCompletedCallback0) {
                final InternalRequestOperation boq;
                final OSSCompletedCallback bor;

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest completeMultipartUploadRequest0, ClientException clientException0, ServiceException serviceException0) {
                    this.bor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completeMultipartUploadRequest0, clientException0, serviceException0);
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest completeMultipartUploadRequest0, CompleteMultipartUploadResult completeMultipartUploadResult0) {
                }

                @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, ClientException clientException0, ServiceException serviceException0) {
                }

                @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0) {
                }
            });
        }
        OSSRequestTask oSSRequestTask0 = new OSSRequestTask(requestMessage0, new CompleteMultipartUploadResponseParser(), executionContext0, this.boo);
        return OSSAsyncTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalRequestOperation.executorService.submit(oSSRequestTask0), executionContext0);
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CopyObjectRequest copyObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateBucketRequest createBucketRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteBucketRequest deleteBucketRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteMultipleObjectRequest deleteMultipleObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        RequestMessage requestMessage0 = new RequestMessage();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("delete", "");
        requestMessage0.Xxxx(deleteMultipleObjectRequest0.yo());
        requestMessage0.setEndpoint(this.endpoint);
        requestMessage0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpMethod.POST);
        requestMessage0.setBucketName(deleteMultipleObjectRequest0.getBucketName());
        requestMessage0.setParameters(linkedHashMap0);
        try {
            byte[] arr_b = requestMessage0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deleteMultipleObjectRequest0.yK(), deleteMultipleObjectRequest0.yL().booleanValue());
            if(arr_b != null && arr_b.length > 0) {
                requestMessage0.getHeaders().put("Content-MD5", BinaryUtil.Wwwwwwwwwwwwwwwwwwwwwwww(arr_b));
                requestMessage0.getHeaders().put("Content-Length", String.valueOf(arr_b.length));
            }
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            return null;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestMessage0, deleteMultipleObjectRequest0);
        ExecutionContext executionContext0 = new ExecutionContext(this.ye(), deleteMultipleObjectRequest0, this.applicationContext);
        if(oSSCompletedCallback0 != null) {
            executionContext0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(oSSCompletedCallback0);
        }
        OSSRequestTask oSSRequestTask0 = new OSSRequestTask(requestMessage0, new DeleteMultipleObjectResponseParser(), executionContext0, this.boo);
        return OSSAsyncTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalRequestOperation.executorService.submit(oSSRequestTask0), executionContext0);
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteObjectRequest deleteObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketACLRequest getBucketACLRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketInfoRequest getBucketInfoRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectACLRequest getObjectACLRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectRequest getObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        RequestMessage requestMessage0 = new RequestMessage();
        requestMessage0.Xxxx(getObjectRequest0.yo());
        requestMessage0.setEndpoint(this.endpoint);
        requestMessage0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpMethod.GET);
        requestMessage0.setBucketName(getObjectRequest0.getBucketName());
        requestMessage0.Uuuu(getObjectRequest0.yl());
        if(getObjectRequest0.yX() != null) {
            requestMessage0.getHeaders().put("Range", getObjectRequest0.yX().toString());
        }
        if(getObjectRequest0.yY() != null) {
            requestMessage0.getParameters().put("x-oss-process", getObjectRequest0.yY());
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestMessage0, getObjectRequest0);
        if(getObjectRequest0.getRequestHeaders() != null) {
            for(Object object0: getObjectRequest0.getRequestHeaders().entrySet()) {
                requestMessage0.getHeaders().put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
            }
        }
        ExecutionContext executionContext0 = new ExecutionContext(this.ye(), getObjectRequest0, this.applicationContext);
        if(oSSCompletedCallback0 != null) {
            executionContext0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(oSSCompletedCallback0);
        }
        executionContext0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getObjectRequest0.yZ());
        OSSRequestTask oSSRequestTask0 = new OSSRequestTask(requestMessage0, new GetObjectResponseParser(), executionContext0, this.boo);
        return OSSAsyncTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalRequestOperation.executorService.submit(oSSRequestTask0), executionContext0);
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetSymlinkRequest getSymlinkRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadObjectRequest headObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImagePersistRequest imagePersistRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InitiateMultipartUploadRequest initiateMultipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBucketsRequest listBucketsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListMultipartUploadsRequest listMultipartUploadsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListObjectsRequest listObjectsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListPartsRequest listPartsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {

        class com.alibaba.sdk.android.oss.internal.InternalRequestOperation.4 implements OSSCompletedCallback {
            final InternalRequestOperation boq;
            final OSSCompletedCallback bor;

            com.alibaba.sdk.android.oss.internal.InternalRequestOperation.4(InternalRequestOperation internalRequestOperation0, OSSCompletedCallback oSSCompletedCallback0) {
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, ClientException clientException0, ServiceException serviceException0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PutObjectRequest)oSSRequest0), clientException0, serviceException0);
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, ClientException clientException0, ServiceException serviceException0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, PutObjectResult putObjectResult0) {
            }
        }

    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutSymlinkRequest putSymlinkRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        RequestMessage requestMessage0 = new RequestMessage();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        linkedHashMap0.put("symlink", "");
        requestMessage0.setEndpoint(this.endpoint);
        requestMessage0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HttpMethod.PUT);
        requestMessage0.setBucketName(putSymlinkRequest0.getBucketName());
        requestMessage0.Uuuu(putSymlinkRequest0.yl());
        requestMessage0.setParameters(linkedHashMap0);
        if(!OSSUtils.isEmptyString(putSymlinkRequest0.zc())) {
            requestMessage0.getHeaders().put("x-oss-symlink-target", HttpUtil.Kkkkkkkkkkkkkkkkkkkkkkkkk(putSymlinkRequest0.zc(), "utf-8"));
        }
        OSSUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestMessage0.getHeaders(), putSymlinkRequest0.yv());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(requestMessage0, putSymlinkRequest0);
        ExecutionContext executionContext0 = new ExecutionContext(this.ye(), putSymlinkRequest0, this.applicationContext);
        if(oSSCompletedCallback0 != null) {
            executionContext0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(oSSCompletedCallback0);
        }
        OSSRequestTask oSSRequestTask0 = new OSSRequestTask(requestMessage0, new PutSymlinkResponseParser(), executionContext0, this.boo);
        return OSSAsyncTask.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalRequestOperation.executorService.submit(oSSRequestTask0), executionContext0);
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RestoreObjectRequest restoreObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TriggerCallbackRequest triggerCallbackRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest uploadPartRequest0, OSSCompletedCallback oSSCompletedCallback0) {

        class com.alibaba.sdk.android.oss.internal.InternalRequestOperation.6 implements OSSCompletedCallback {
            final InternalRequestOperation boq;
            final OSSCompletedCallback bor;

            com.alibaba.sdk.android.oss.internal.InternalRequestOperation.6(InternalRequestOperation internalRequestOperation0, OSSCompletedCallback oSSCompletedCallback0) {
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, ClientException clientException0, ServiceException serviceException0) {
            }

            @Override  // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((UploadPartRequest)oSSRequest0), ((UploadPartResult)oSSResult0));
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest uploadPartRequest0, ClientException clientException0, ServiceException serviceException0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest uploadPartRequest0, UploadPartResult uploadPartResult0) {
            }
        }

    }

    public AppendObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest appendObjectRequest0) throws ClientException, ServiceException {
    }

    public CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest completeMultipartUploadRequest0) throws ClientException, ServiceException {
        CompleteMultipartUploadResult completeMultipartUploadResult0 = (CompleteMultipartUploadResult)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completeMultipartUploadRequest0, null).yg();
        if(completeMultipartUploadResult0.zp() != null) {
            completeMultipartUploadResult0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(this.Wwwwwwww(completeMultipartUploadRequest0.getPartETags())));
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completeMultipartUploadRequest0, completeMultipartUploadResult0);
        return completeMultipartUploadResult0;
    }

    public GetSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetSymlinkRequest getSymlinkRequest0) throws ClientException, ServiceException {
        return (GetSymlinkResult)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getSymlinkRequest0, null).yg();
    }

    public PutObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0) throws ClientException, ServiceException {
    }

    public PutSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutSymlinkRequest putSymlinkRequest0) throws ClientException, ServiceException {
    }

    public RestoreObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RestoreObjectRequest restoreObjectRequest0) throws ClientException, ServiceException {
    }

    public TriggerCallbackResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TriggerCallbackRequest triggerCallbackRequest0) throws ClientException, ServiceException {
    }

    public UploadPartResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest uploadPartRequest0) throws ClientException, ServiceException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSCredentialProvider oSSCredentialProvider0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalRequestOperation internalRequestOperation0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InternalRequestOperation internalRequestOperation0, OSSRequest oSSRequest0, OSSResult oSSResult0, OSSCompletedCallback oSSCompletedCallback0) {
        internalRequestOperation0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(oSSRequest0, oSSResult0, oSSCompletedCallback0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestMessage requestMessage0, OSSRequest oSSRequest0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSRequest oSSRequest0, OSSResult oSSResult0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    private boolean Xxxxx(boolean z) {
        int v = 0;
        if(z) {
            if(this.applicationContext == null) {
                return false;
            }
            if(Build.VERSION.SDK_INT >= 14) {
                v = 1;
            }
            String s = v == 0 ? Proxy.getHost(this.applicationContext) : System.getProperty("http.proxyHost");
            String s1 = this.blc.getProxyHost();
            if(!TextUtils.isEmpty(s1)) {
                s = s1;
            }
            return TextUtils.isEmpty(s);
        }
        return false;
    }

    public Context getApplicationContext() {
        return this.applicationContext;
    }

    public OkHttpClient ye() {
        return this.bon;
    }

    public ClientConfiguration yf() {
    }

    final class com.alibaba.sdk.android.oss.internal.InternalRequestOperation.1 implements ThreadFactory {
        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

