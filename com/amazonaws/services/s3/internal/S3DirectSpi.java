package com.amazonaws.services.s3.internal;

import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.CopyPartResult;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import java.io.File;

public interface S3DirectSpi {
    void abortMultipartUpload(AbortMultipartUploadRequest arg1);

    CompleteMultipartUploadResult completeMultipartUpload(CompleteMultipartUploadRequest arg1);

    CopyPartResult copyPart(CopyPartRequest arg1);

    ObjectMetadata getObject(GetObjectRequest arg1, File arg2);

    S3Object getObject(GetObjectRequest arg1);

    InitiateMultipartUploadResult initiateMultipartUpload(InitiateMultipartUploadRequest arg1);

    PutObjectResult putObject(PutObjectRequest arg1);

    UploadPartResult uploadPart(UploadPartRequest arg1);
}

