package com.alibaba.sdk.android.oss.model;

import android.util.Xml;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

public class ListMultipartUploadsResult extends OSSResult {
    private String bucketName;
    private List commonPrefixes;
    private String delimiter;
    private boolean isTruncated;
    private String keyMarker;
    private int maxUploads;
    private List multipartUploads;
    private String nextKeyMarker;
    private String nextUploadIdMarker;
    private String prefix;
    private String uploadIdMarker;

    public ListMultipartUploadsResult() {
        this.multipartUploads = new ArrayList();
        this.commonPrefixes = new ArrayList();
    }

    public ListMultipartUploadsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseMessage responseMessage0) throws Exception {
        ArrayList arrayList0 = new ArrayList();
        XmlPullParser xmlPullParser0 = Xml.newPullParser();
        xmlPullParser0.setInput(responseMessage0.getContent(), "utf-8");
        int v = xmlPullParser0.getEventType();
        Object object0 = null;
        int v1 = 0;
    label_6:
        switch(v) {
            case 1: {
                break;
            }
            case 2: {
                String s = xmlPullParser0.getName();
                if("Bucket".equals(s)) {
                    this.setBucketName(xmlPullParser0.nextText());
                }
                else if("Delimiter".equals(s)) {
                    this.setDelimiter(xmlPullParser0.nextText());
                }
                else if(!"Prefix".equals(s)) {
                    if("MaxUploads".equals(s)) {
                        String s2 = xmlPullParser0.nextText();
                        if(!OSSUtils.isEmptyString(s2)) {
                            this.setMaxUploads(Integer.valueOf(s2).intValue());
                        }
                    }
                    else if("IsTruncated".equals(s)) {
                        String s3 = xmlPullParser0.nextText();
                        if(!OSSUtils.isEmptyString(s3)) {
                            this.setTruncated(Boolean.valueOf(s3).booleanValue());
                        }
                    }
                    else if("KeyMarker".equals(s)) {
                        this.setKeyMarker(xmlPullParser0.nextText());
                    }
                    else if("UploadIdMarker".equals(s)) {
                        this.setUploadIdMarker(xmlPullParser0.nextText());
                    }
                    else if("NextKeyMarker".equals(s)) {
                        this.setNextKeyMarker(xmlPullParser0.nextText());
                    }
                    else if("NextUploadIdMarker".equals(s)) {
                        this.setNextUploadIdMarker(xmlPullParser0.nextText());
                    }
                    else if("Upload".equals(s)) {
                        object0 = new MultipartUpload();
                    }
                    else if("Key".equals(s)) {
                        ((MultipartUpload)object0).setKey(xmlPullParser0.nextText());
                    }
                    else if("UploadId".equals(s)) {
                        ((MultipartUpload)object0).setUploadId(xmlPullParser0.nextText());
                    }
                    else if("Initiated".equals(s)) {
                        ((MultipartUpload)object0).setInitiated(DateUtil.parseIso8601Date(xmlPullParser0.nextText()));
                    }
                    else if("StorageClass".equals(s)) {
                        ((MultipartUpload)object0).setStorageClass(xmlPullParser0.nextText());
                    }
                    else if("CommonPrefixes".equals(s)) {
                        v1 = 1;
                    }
                }
                else if(v1 != 0) {
                    String s1 = xmlPullParser0.nextText();
                    if(!OSSUtils.isEmptyString(s1)) {
                        this.Zzzzz(s1);
                    }
                }
                else {
                    this.setPrefix(xmlPullParser0.nextText());
                }
                goto label_69;
            }
            case 3: {
                if("Upload".equals(xmlPullParser0.getName())) {
                    arrayList0.add(object0);
                }
                else if("CommonPrefixes".equals(xmlPullParser0.getName())) {
                    v1 = 0;
                }
            label_69:
                v = xmlPullParser0.next();
                if(v != 4) {
                    goto label_6;
                }
                v = xmlPullParser0.next();
                goto label_6;
            }
            default: {
                goto label_69;
            }
        }
        if(arrayList0.size() > 0) {
            this.setMultipartUploads(arrayList0);
        }
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipartUpload multipartUpload0) {
        this.multipartUploads.add(multipartUpload0);
    }

    public void Zzzzz(String s) {
    }

    public String getBucketName() {
    }

    public List getCommonPrefixes() {
    }

    public String getDelimiter() {
        return this.delimiter;
    }

    public String getKeyMarker() {
    }

    public int getMaxUploads() {
    }

    public List getMultipartUploads() {
        return this.multipartUploads;
    }

    public String getNextKeyMarker() {
        return this.nextKeyMarker;
    }

    public String getNextUploadIdMarker() {
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getUploadIdMarker() {
    }

    public boolean isTruncated() {
    }

    public void setBucketName(String s) {
    }

    public void setCommonPrefixes(List list0) {
    }

    public void setDelimiter(String s) {
    }

    public void setKeyMarker(String s) {
        this.keyMarker = s;
    }

    public void setMaxUploads(int v) {
    }

    public void setMultipartUploads(List list0) {
    }

    public void setNextKeyMarker(String s) {
    }

    public void setNextUploadIdMarker(String s) {
    }

    public void setPrefix(String s) {
    }

    public void setTruncated(boolean z) {
    }

    public void setUploadIdMarker(String s) {
    }
}

