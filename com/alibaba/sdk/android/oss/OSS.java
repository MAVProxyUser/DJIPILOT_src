package com.alibaba.sdk.android.oss;

import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.AppendObjectRequest;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.CopyObjectResult;
import com.alibaba.sdk.android.oss.model.CreateBucketRequest;
import com.alibaba.sdk.android.oss.model.CreateBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectResult;
import com.alibaba.sdk.android.oss.model.DeleteObjectRequest;
import com.alibaba.sdk.android.oss.model.DeleteObjectResult;
import com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLResult;
import com.alibaba.sdk.android.oss.model.GetBucketInfoRequest;
import com.alibaba.sdk.android.oss.model.GetBucketInfoResult;
import com.alibaba.sdk.android.oss.model.GetObjectACLRequest;
import com.alibaba.sdk.android.oss.model.GetObjectACLResult;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.GetSymlinkRequest;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectRequest;
import com.alibaba.sdk.android.oss.model.HeadObjectResult;
import com.alibaba.sdk.android.oss.model.ImagePersistRequest;
import com.alibaba.sdk.android.oss.model.ImagePersistResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsResult;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.MultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkRequest;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectRequest;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackRequest;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import java.io.IOException;

public interface OSS {
    String Wwwww(String arg1, String arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest arg1) throws IOException;

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest arg1, OSSCompletedCallback arg2);

    ResumableUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest arg1) throws ClientException, ServiceException;

    String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, long arg3) throws ClientException;

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortMultipartUploadRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CopyObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateBucketRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteBucketRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteMultipleObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketACLRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketInfoRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectACLRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetSymlinkRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImagePersistRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InitiateMultipartUploadRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBucketsRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListMultipartUploadsRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListObjectsRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListPartsRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipartUploadRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutSymlinkRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RestoreObjectRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TriggerCallbackRequest arg1, OSSCompletedCallback arg2);

    OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest arg1, OSSCompletedCallback arg2);

    AbortMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortMultipartUploadRequest arg1) throws ClientException, ServiceException;

    AppendObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest arg1) throws ClientException, ServiceException;

    CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest arg1) throws ClientException, ServiceException;

    CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipartUploadRequest arg1) throws ClientException, ServiceException;

    CopyObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CopyObjectRequest arg1) throws ClientException, ServiceException;

    CreateBucketResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateBucketRequest arg1) throws ClientException, ServiceException;

    DeleteBucketResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteBucketRequest arg1) throws ClientException, ServiceException;

    DeleteMultipleObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteMultipleObjectRequest arg1) throws ClientException, ServiceException;

    DeleteObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteObjectRequest arg1) throws ClientException, ServiceException;

    GetBucketACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketACLRequest arg1) throws ClientException, ServiceException;

    GetBucketInfoResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketInfoRequest arg1) throws ClientException, ServiceException;

    GetObjectACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectACLRequest arg1) throws ClientException, ServiceException;

    GetObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectRequest arg1) throws ClientException, ServiceException;

    GetSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetSymlinkRequest arg1) throws ClientException, ServiceException;

    HeadObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadObjectRequest arg1) throws ClientException, ServiceException;

    ImagePersistResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImagePersistRequest arg1) throws ClientException, ServiceException;

    InitiateMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InitiateMultipartUploadRequest arg1) throws ClientException, ServiceException;

    ListBucketsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBucketsRequest arg1) throws ClientException, ServiceException;

    ListMultipartUploadsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListMultipartUploadsRequest arg1) throws ClientException, ServiceException;

    ListObjectsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListObjectsRequest arg1) throws ClientException, ServiceException;

    ListPartsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListPartsRequest arg1) throws ClientException, ServiceException;

    PutObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest arg1) throws ClientException, ServiceException;

    PutSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutSymlinkRequest arg1) throws ClientException, ServiceException;

    RestoreObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RestoreObjectRequest arg1) throws ClientException, ServiceException;

    ResumableUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest arg1) throws ClientException, ServiceException;

    TriggerCallbackResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TriggerCallbackRequest arg1) throws ClientException, ServiceException;

    UploadPartResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest arg1) throws ClientException, ServiceException;

    String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeneratePresignedUrlRequest arg1) throws ClientException;

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSCredentialProvider arg1);

    boolean doesObjectExist(String arg1, String arg2) throws ClientException, ServiceException;
}

