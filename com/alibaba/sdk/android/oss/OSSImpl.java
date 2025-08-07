package com.alibaba.sdk.android.oss;

import android.content.Context;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.internal.ExtensionRequestOperation;
import com.alibaba.sdk.android.oss.internal.InternalRequestOperation;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.internal.ObjectURLPresigner;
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
import java.net.URI;

class OSSImpl implements OSS {
    private URI bkY;
    private OSSCredentialProvider bkZ;
    private InternalRequestOperation bla;
    private ExtensionRequestOperation blb;
    private ClientConfiguration blc;

    public OSSImpl(Context context0, OSSCredentialProvider oSSCredentialProvider0, ClientConfiguration clientConfiguration0) {
    }

    public OSSImpl(Context context0, String s, OSSCredentialProvider oSSCredentialProvider0, ClientConfiguration clientConfiguration0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public String Wwwww(String s, String s1) {
        return new ObjectURLPresigner(this.bkY, this.bkZ, this.blc).Kkkkkkkkkkkkkkkkkkkkkkk(s, s1);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest resumableUploadRequest0) throws IOException {
        this.blb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resumableUploadRequest0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest resumableUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ResumableUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest resumableUploadRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, long v) throws ClientException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortMultipartUploadRequest abortMultipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(abortMultipartUploadRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest appendObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appendObjectRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest completeMultipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completeMultipartUploadRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CopyObjectRequest copyObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(copyObjectRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateBucketRequest createBucketRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteBucketRequest deleteBucketRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteMultipleObjectRequest deleteMultipleObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deleteMultipleObjectRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteObjectRequest deleteObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketACLRequest getBucketACLRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketInfoRequest getBucketInfoRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectACLRequest getObjectACLRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectRequest getObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetSymlinkRequest getSymlinkRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadObjectRequest headObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImagePersistRequest imagePersistRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imagePersistRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InitiateMultipartUploadRequest initiateMultipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBucketsRequest listBucketsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListMultipartUploadsRequest listMultipartUploadsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListObjectsRequest listObjectsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListPartsRequest listPartsRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipartUploadRequest multipartUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(putObjectRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutSymlinkRequest putSymlinkRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RestoreObjectRequest restoreObjectRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest resumableUploadRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TriggerCallbackRequest triggerCallbackRequest0, OSSCompletedCallback oSSCompletedCallback0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public OSSAsyncTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest uploadPartRequest0, OSSCompletedCallback oSSCompletedCallback0) {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uploadPartRequest0, oSSCompletedCallback0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public AbortMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbortMultipartUploadRequest abortMultipartUploadRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public AppendObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppendObjectRequest appendObjectRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompleteMultipartUploadRequest completeMultipartUploadRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipartUploadRequest multipartUploadRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public CopyObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CopyObjectRequest copyObjectRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public CreateBucketResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CreateBucketRequest createBucketRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public DeleteBucketResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteBucketRequest deleteBucketRequest0) throws ClientException, ServiceException {
        return (DeleteBucketResult)this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deleteBucketRequest0, null).yg();
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public DeleteMultipleObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteMultipleObjectRequest deleteMultipleObjectRequest0) throws ClientException, ServiceException {
        return (DeleteMultipleObjectResult)this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deleteMultipleObjectRequest0, null).yg();
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public DeleteObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeleteObjectRequest deleteObjectRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public GetBucketACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketACLRequest getBucketACLRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public GetBucketInfoResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetBucketInfoRequest getBucketInfoRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public GetObjectACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectACLRequest getObjectACLRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public GetObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetObjectRequest getObjectRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public GetSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GetSymlinkRequest getSymlinkRequest0) throws ClientException, ServiceException {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getSymlinkRequest0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public HeadObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadObjectRequest headObjectRequest0) throws ClientException, ServiceException {
        return (HeadObjectResult)this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(headObjectRequest0, null).yg();
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ImagePersistResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImagePersistRequest imagePersistRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public InitiateMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InitiateMultipartUploadRequest initiateMultipartUploadRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ListBucketsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListBucketsRequest listBucketsRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ListMultipartUploadsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListMultipartUploadsRequest listMultipartUploadsRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ListObjectsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListObjectsRequest listObjectsRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ListPartsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListPartsRequest listPartsRequest0) throws ClientException, ServiceException {
        return (ListPartsResult)this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listPartsRequest0, null).yg();
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public PutObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutObjectRequest putObjectRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public PutSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PutSymlinkRequest putSymlinkRequest0) throws ClientException, ServiceException {
        return this.bla.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(putSymlinkRequest0);
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public RestoreObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RestoreObjectRequest restoreObjectRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public ResumableUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResumableUploadRequest resumableUploadRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public TriggerCallbackResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TriggerCallbackRequest triggerCallbackRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public UploadPartResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadPartRequest uploadPartRequest0) throws ClientException, ServiceException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeneratePresignedUrlRequest generatePresignedUrlRequest0) throws ClientException {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSSCredentialProvider oSSCredentialProvider0) {
    }

    @Override  // com.alibaba.sdk.android.oss.OSS
    public boolean doesObjectExist(String s, String s1) throws ClientException, ServiceException {
    }
}

