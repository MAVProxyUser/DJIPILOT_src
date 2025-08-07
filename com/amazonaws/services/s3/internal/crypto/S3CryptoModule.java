package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.services.s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.s3.model.CopyPartRequest;
import com.amazonaws.services.s3.model.CopyPartResult;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutInstructionFileRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.UploadObjectRequest;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.services.s3.model.UploadPartResult;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

public abstract class S3CryptoModule {
    public abstract void abortMultipartUploadSecurely(AbortMultipartUploadRequest arg1);

    public abstract CompleteMultipartUploadResult completeMultipartUploadSecurely(CompleteMultipartUploadRequest arg1);

    public abstract CopyPartResult copyPartSecurely(CopyPartRequest arg1);

    public abstract ObjectMetadata getObjectSecurely(GetObjectRequest arg1, File arg2);

    public abstract S3Object getObjectSecurely(GetObjectRequest arg1);

    public abstract InitiateMultipartUploadResult initiateMultipartUploadSecurely(InitiateMultipartUploadRequest arg1);

    public abstract PutObjectResult putInstructionFileSecurely(PutInstructionFileRequest arg1);

    public abstract void putLocalObjectSecurely(UploadObjectRequest arg1, String arg2, OutputStream arg3) throws IOException;

    public abstract PutObjectResult putObjectSecurely(PutObjectRequest arg1);

    public abstract UploadPartResult uploadPartSecurely(UploadPartRequest arg1);
}

