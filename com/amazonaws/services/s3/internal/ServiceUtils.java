package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.Request;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.StringUtils;
import java.io.File;
import java.net.URL;
import java.util.Date;
import java.util.List;

public class ServiceUtils {
    public interface RetryableS3DownloadTask {
        S3Object getS3ObjectStream();

        boolean needIntegrityCheck();
    }

    public static final boolean APPEND_MODE;
    protected static final DateUtils DATE_UTILS;
    private static final int DEAFAULT_BYTE_SIZE;
    public static final boolean OVERWRITE_MODE;
    private static final Log log;

    static {
    }

    public static URL convertRequestToUrl(Request request0) {
    }

    public static URL convertRequestToUrl(Request request0, boolean z) {
    }

    public static void downloadObjectToFile(S3Object s3Object0, File file0, boolean z, boolean z1) {
    }

    public static String formatIso8601Date(Date date0) {
    }

    public static String formatRfc822Date(Date date0) {
    }

    public static boolean isMultipartUploadETag(String s) {
    }

    public static String join(List list0) {
    }

    public static Date parseIso8601Date(String s) {
    }

    public static Date parseRfc822Date(String s) {
        return DateUtils.parseRFC822Date(s);
    }

    public static String removeQuotes(String s) {
    }

    public static S3Object retryableDownloadS3ObjectToFile(File file0, RetryableS3DownloadTask serviceUtils$RetryableS3DownloadTask0, boolean z) {
    }

    public static boolean skipMd5CheckPerRequest(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    public static boolean skipMd5CheckPerRequest(AmazonWebServiceRequest amazonWebServiceRequest0, S3ClientOptions s3ClientOptions0) {
    }

    public static boolean skipMd5CheckPerResponse(ObjectMetadata objectMetadata0) {
    }

    public static boolean skipMd5CheckPerResponse(ObjectMetadata objectMetadata0, S3ClientOptions s3ClientOptions0) {
    }

    public static byte[] toByteArray(String s) {
        return s.getBytes(StringUtils.UTF8);
    }
}

