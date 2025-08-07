package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectResult;
import com.alibaba.sdk.android.oss.model.CreateBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectResult;
import com.alibaba.sdk.android.oss.model.DeleteObjectResult;
import com.alibaba.sdk.android.oss.model.GetBucketACLResult;
import com.alibaba.sdk.android.oss.model.GetBucketInfoResult;
import com.alibaba.sdk.android.oss.model.GetObjectACLResult;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectResult;
import com.alibaba.sdk.android.oss.model.ImagePersistResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListBucketsResult;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.OSSBucketSummary;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class ResponseParsers {
    public static final class AbortMultipartUploadResponseParser extends AbstractResponseParser {
        public AbortMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, AbortMultipartUploadResult abortMultipartUploadResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseMessage0, ((AbortMultipartUploadResult)oSSResult0));
        }
    }

    public static final class AppendObjectResponseParser extends AbstractResponseParser {
        public AppendObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, AppendObjectResult appendObjectResult0) throws IOException {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class CompleteMultipartUploadResponseParser extends AbstractResponseParser {
        public CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, CompleteMultipartUploadResult completeMultipartUploadResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class CopyObjectResponseParser extends AbstractResponseParser {
        public CopyObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, CopyObjectResult copyObjectResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class CreateBucketResponseParser extends AbstractResponseParser {
        public CreateBucketResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, CreateBucketResult createBucketResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class DeleteBucketResponseParser extends AbstractResponseParser {
        public DeleteBucketResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, DeleteBucketResult deleteBucketResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class DeleteMultipleObjectResponseParser extends AbstractResponseParser {
        DeleteMultipleObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, DeleteMultipleObjectResult deleteMultipleObjectResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class DeleteObjectResponseParser extends AbstractResponseParser {
        public DeleteObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, DeleteObjectResult deleteObjectResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseMessage0, ((DeleteObjectResult)oSSResult0));
        }
    }

    public static final class GetBucketACLResponseParser extends AbstractResponseParser {
        public GetBucketACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, GetBucketACLResult getBucketACLResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class GetBucketInfoResponseParser extends AbstractResponseParser {
        public GetBucketInfoResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, GetBucketInfoResult getBucketInfoResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class GetObjectACLResponseParser extends AbstractResponseParser {
        GetObjectACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, GetObjectACLResult getObjectACLResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class GetObjectResponseParser extends AbstractResponseParser {
        public GetObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, GetObjectResult getObjectResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public boolean xR() {
        }
    }

    public static final class GetSymlinkResponseParser extends AbstractResponseParser {
        GetSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, GetSymlinkResult getSymlinkResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseMessage0, ((GetSymlinkResult)oSSResult0));
        }
    }

    public static final class HeadObjectResponseParser extends AbstractResponseParser {
        public HeadObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, HeadObjectResult headObjectResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class ImagePersistResponseParser extends AbstractResponseParser {
        public ImagePersistResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, ImagePersistResult imagePersistResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class InitMultipartResponseParser extends AbstractResponseParser {
        public InitiateMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, InitiateMultipartUploadResult initiateMultipartUploadResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class ListBucketResponseParser extends AbstractResponseParser {
        ListBucketsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, ListBucketsResult listBucketsResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseMessage0, ((ListBucketsResult)oSSResult0));
        }
    }

    public static final class ListMultipartUploadsResponseParser extends AbstractResponseParser {
        public ListMultipartUploadsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, ListMultipartUploadsResult listMultipartUploadsResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseMessage0, ((ListMultipartUploadsResult)oSSResult0));
        }
    }

    public static final class ListObjectsResponseParser extends AbstractResponseParser {
        public ListObjectsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, ListObjectsResult listObjectsResult0) throws Exception {
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class ListPartsResponseParser extends AbstractResponseParser {
        public ListPartsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, ListPartsResult listPartsResult0) throws Exception {
            return ResponseParsers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(responseMessage0.getContent(), listPartsResult0);
        }

        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }
    }

    public static final class PutObjectResponseParser extends AbstractResponseParser {
        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }

        public PutObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, PutObjectResult putObjectResult0) throws IOException {
        }
    }

    public static final class PutSymlinkResponseParser extends AbstractResponseParser {
        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }

        PutSymlinkResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, PutSymlinkResult putSymlinkResult0) throws Exception {
        }
    }

    public static final class RestoreObjectResponseParser extends AbstractResponseParser {
        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }

        RestoreObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, RestoreObjectResult restoreObjectResult0) throws Exception {
        }
    }

    public static final class TriggerCallbackResponseParser extends AbstractResponseParser {
        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }

        public TriggerCallbackResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, TriggerCallbackResult triggerCallbackResult0) throws Exception {
            String s = responseMessage0.ys().body().string();
            if(!TextUtils.isEmpty(s)) {
                triggerCallbackResult0.Xxxxxxxxxx(s);
            }
            return triggerCallbackResult0;
        }
    }

    public static final class UploadPartResponseParser extends AbstractResponseParser {
        @Override  // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public OSSResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, OSSResult oSSResult0) throws Exception {
        }

        public UploadPartResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, UploadPartResult uploadPartResult0) throws Exception {
        }
    }

    public static String Uu(String s) {
    }

    public static ObjectMetadata Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0) throws Exception {
        String s;
        ObjectMetadata objectMetadata0;
        try {
            objectMetadata0 = new ObjectMetadata();
            Iterator iterator0 = map0.keySet().iterator();
            while(true) {
            label_2:
                if(!iterator0.hasNext()) {
                    return objectMetadata0;
                }
                Object object0 = iterator0.next();
                s = (String)object0;
                if(s.indexOf("x-oss-meta-") >= 0) {
                    objectMetadata0.addUserMetadata(s, ((String)map0.get(s)));
                    break;
                }
                if((s.equalsIgnoreCase("Last-Modified")) || (s.equalsIgnoreCase("Date"))) {
                    goto label_17;
                }
                if(s.equalsIgnoreCase("Content-Length")) {
                    objectMetadata0.setHeader(s, Long.valueOf(((String)map0.get(s))));
                    break;
                }
                if(s.equalsIgnoreCase("ETag")) {
                    objectMetadata0.setHeader(s, ResponseParsers.Uu(((String)map0.get(s))));
                    break;
                }
                objectMetadata0.setHeader(s, map0.get(s));
            }
        }
        catch(Exception exception0) {
            throw new IOException(exception0.getMessage(), exception0);
        }
        goto label_2;
        try {
        label_17:
            objectMetadata0.setHeader(s, DateUtil.parseRfc822Date(((String)map0.get(s))));
            goto label_2;
        }
        catch(ParseException parseException0) {
        }
        catch(Exception exception0) {
            throw new IOException(exception0.getMessage(), exception0);
        }
        try {
            throw new IOException(parseException0.getMessage(), parseException0);
        }
        catch(Exception exception0) {
        }
        throw new IOException(exception0.getMessage(), exception0);
    }

    static CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, CompleteMultipartUploadResult completeMultipartUploadResult0) throws Exception {
    }

    static CopyObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, CopyObjectResult copyObjectResult0) throws Exception {
        return ResponseParsers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, copyObjectResult0);
    }

    static DeleteMultipleObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, DeleteMultipleObjectResult deleteMultipleObjectResult0) throws Exception {
    }

    static GetBucketACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, GetBucketACLResult getBucketACLResult0) throws Exception {
    }

    static GetBucketInfoResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, GetBucketInfoResult getBucketInfoResult0) throws Exception {
    }

    static GetObjectACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, GetObjectACLResult getObjectACLResult0) throws Exception {
    }

    static InitiateMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, InitiateMultipartUploadResult initiateMultipartUploadResult0) throws Exception {
        return ResponseParsers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, initiateMultipartUploadResult0);
    }

    static ListBucketsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ListBucketsResult listBucketsResult0) throws Exception {
        return ResponseParsers.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0, listBucketsResult0);
    }

    static ListObjectsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ListObjectsResult listObjectsResult0) throws Exception {
    }

    public static ServiceException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0, boolean z) throws ClientException {
        CharSequence charSequence1;
        String s8;
        String s7;
        String s6;
        CharSequence charSequence0;
        String s4;
        int v = responseMessage0.getStatusCode();
        String s = responseMessage0.ys().header("x-oss-request-id");
        String s1 = null;
        if(z) {
            s7 = s;
            charSequence1 = null;
            s6 = null;
            s4 = null;
            s8 = null;
            charSequence0 = null;
        }
        else {
            try {
                String s2 = responseMessage0.ys().body().string();
                OSSLog.Oooooooooo(("errorMessage  ：  \n " + s2));
                XmlPullParser xmlPullParser0 = Xml.newPullParser();
                xmlPullParser0.setInput(new ByteArrayInputStream(s2.getBytes()), "utf-8");
                int v1 = xmlPullParser0.getEventType();
                String s3 = null;
                s4 = null;
                String s5 = null;
                charSequence0 = null;
            label_13:
                switch(v1) {
                    case 1: {
                        s6 = s1;
                        s1 = s3;
                        s7 = s;
                        s8 = s2;
                        charSequence1 = s5;
                        goto label_53;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        goto label_38;
                    }
                }
                if("Code".equals(xmlPullParser0.getName())) {
                    s1 = xmlPullParser0.nextText();
                }
                else if("Message".equals(xmlPullParser0.getName())) {
                    s3 = xmlPullParser0.nextText();
                }
                else if("RequestId".equals(xmlPullParser0.getName())) {
                    s = xmlPullParser0.nextText();
                }
                else if("HostId".equals(xmlPullParser0.getName())) {
                    s4 = xmlPullParser0.nextText();
                }
                else if("PartNumber".equals(xmlPullParser0.getName())) {
                    s5 = xmlPullParser0.nextText();
                }
                else if("PartEtag".equals(xmlPullParser0.getName())) {
                    charSequence0 = xmlPullParser0.nextText();
                }
            label_38:
                v1 = xmlPullParser0.next();
                if(v1 != 4) {
                    goto label_13;
                }
                v1 = xmlPullParser0.next();
                goto label_13;
            }
            catch(IOException iOException0) {
                throw new ClientException(iOException0);
            }
            catch(XmlPullParserException xmlPullParserException0) {
                throw new ClientException(xmlPullParserException0);
            }
        }
    label_53:
        ServiceException serviceException0 = new ServiceException(v, s1, s6, s7, s4, s8);
        if(!TextUtils.isEmpty(charSequence0)) {
            serviceException0.setPartEtag(((String)charSequence0));
        }
        if(!TextUtils.isEmpty(charSequence1)) {
            serviceException0.setPartNumber(((String)charSequence1));
        }
        return serviceException0;
    }

    private static CompleteMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, CompleteMultipartUploadResult completeMultipartUploadResult0) throws Exception {
    }

    private static CopyObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, CopyObjectResult copyObjectResult0) throws Exception {
        XmlPullParser xmlPullParser0 = Xml.newPullParser();
        xmlPullParser0.setInput(inputStream0, "utf-8");
        int v = xmlPullParser0.getEventType();
    label_3:
        switch(v) {
            case 1: {
                return copyObjectResult0;
            }
            case 2: {
                String s = xmlPullParser0.getName();
                if("LastModified".equals(s)) {
                    copyObjectResult0.setLastModified(DateUtil.parseIso8601Date(xmlPullParser0.nextText()));
                }
                else if("ETag".equals(s)) {
                    copyObjectResult0.setEtag(xmlPullParser0.nextText());
                }
            label_11:
                v = xmlPullParser0.next();
                if(v != 4) {
                    goto label_3;
                }
                v = xmlPullParser0.next();
                goto label_3;
            }
            default: {
                goto label_11;
            }
        }
    }

    private static DeleteMultipleObjectResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, DeleteMultipleObjectResult deleteMultipleObjectResult0) throws Exception {
    }

    private static GetBucketACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, GetBucketACLResult getBucketACLResult0) throws Exception {
    }

    private static GetBucketInfoResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, GetBucketInfoResult getBucketInfoResult0) throws Exception {
    }

    private static GetObjectACLResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, GetObjectACLResult getObjectACLResult0) throws Exception {
    }

    private static InitiateMultipartUploadResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, InitiateMultipartUploadResult initiateMultipartUploadResult0) throws Exception {
    }

    private static ListBucketsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ListBucketsResult listBucketsResult0) throws Exception {
        listBucketsResult0.zg();
        XmlPullParser xmlPullParser0 = Xml.newPullParser();
        xmlPullParser0.setInput(inputStream0, "utf-8");
        int v = xmlPullParser0.getEventType();
        OSSBucketSummary oSSBucketSummary0 = null;
    label_5:
        switch(v) {
            case 1: {
                return listBucketsResult0;
            }
            case 2: {
                String s = xmlPullParser0.getName();
                if(s != null) {
                    if("Prefix".equals(s)) {
                        listBucketsResult0.setPrefix(xmlPullParser0.nextText());
                    }
                    else if("Marker".equals(s)) {
                        listBucketsResult0.setMarker(xmlPullParser0.nextText());
                    }
                    else if("MaxKeys".equals(s)) {
                        String s1 = xmlPullParser0.nextText();
                        if(s1 != null) {
                            listBucketsResult0.setMaxKeys(Integer.valueOf(s1).intValue());
                        }
                    }
                    else if("IsTruncated".equals(s)) {
                        String s2 = xmlPullParser0.nextText();
                        if(s2 != null) {
                            listBucketsResult0.setTruncated(Boolean.valueOf(s2).booleanValue());
                        }
                    }
                    else if("NextMarker".equals(s)) {
                        listBucketsResult0.setNextMarker(xmlPullParser0.nextText());
                    }
                    else if("ID".equals(s)) {
                        listBucketsResult0.Zzzzzzz(xmlPullParser0.nextText());
                    }
                    else if("DisplayName".equals(s)) {
                        listBucketsResult0.Zzzzzz(xmlPullParser0.nextText());
                    }
                    else if("Bucket".equals(s)) {
                        oSSBucketSummary0 = new OSSBucketSummary();
                    }
                    else if(!"CreationDate".equals(s)) {
                        if(!"ExtranetEndpoint".equals(s)) {
                            if(!"IntranetEndpoint".equals(s)) {
                                if(!"Location".equals(s)) {
                                    if(!"Name".equals(s)) {
                                        if(("StorageClass".equals(s)) && oSSBucketSummary0 != null) {
                                            oSSBucketSummary0.storageClass = xmlPullParser0.nextText();
                                        }
                                    }
                                    else if(oSSBucketSummary0 != null) {
                                        oSSBucketSummary0.name = xmlPullParser0.nextText();
                                    }
                                }
                                else if(oSSBucketSummary0 != null) {
                                    oSSBucketSummary0.location = xmlPullParser0.nextText();
                                }
                            }
                            else if(oSSBucketSummary0 != null) {
                                oSSBucketSummary0.bpH = xmlPullParser0.nextText();
                            }
                        }
                        else if(oSSBucketSummary0 != null) {
                            oSSBucketSummary0.bpG = xmlPullParser0.nextText();
                        }
                    }
                    else if(oSSBucketSummary0 != null) {
                        oSSBucketSummary0.bpF = DateUtil.parseIso8601Date(xmlPullParser0.nextText());
                    }
                }
                goto label_63;
            }
            case 3: {
                if(("Bucket".equals(xmlPullParser0.getName())) && oSSBucketSummary0 != null) {
                    listBucketsResult0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(oSSBucketSummary0);
                }
            label_63:
                v = xmlPullParser0.next();
                if(v != 4) {
                    goto label_5;
                }
                v = xmlPullParser0.next();
                goto label_5;
            }
            default: {
                goto label_63;
            }
        }
    }

    private static ListObjectsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ListObjectsResult listObjectsResult0) throws Exception {
    }

    private static ListPartsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, ListPartsResult listPartsResult0) throws Exception {
    }
}

