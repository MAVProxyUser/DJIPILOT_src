package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.internal.ObjectExpirationResult;
import com.amazonaws.services.s3.internal.ObjectRestoreResult;
import com.amazonaws.services.s3.internal.S3RequesterChargedResult;
import com.amazonaws.services.s3.internal.ServerSideEncryptionResult;
import com.amazonaws.util.DateUtils;
import java.io.Serializable;
import java.util.Date;
import java.util.Map;

public class ObjectMetadata implements ObjectExpirationResult, ObjectRestoreResult, S3RequesterChargedResult, ServerSideEncryptionResult, Serializable, Cloneable {
    public static final String AES_256_SERVER_SIDE_ENCRYPTION;
    public static final String KMS_SERVER_SIDE_ENCRYPTION;
    private Date expirationTime;
    private String expirationTimeRuleId;
    private Date httpExpiresDate;
    private Map metadata;
    private Boolean ongoingRestore;
    private Date restoreExpirationTime;
    private Map userMetadata;

    static {
    }

    public ObjectMetadata() {
    }

    private ObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    public void addUserMetadata(String s, String s1) {
    }

    public ObjectMetadata clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public String getCacheControl() {
    }

    public String getContentDisposition() {
    }

    public String getContentEncoding() {
    }

    public String getContentLanguage() {
    }

    public long getContentLength() {
    }

    public String getContentMD5() {
    }

    public Long[] getContentRange() {
        String s = (String)this.metadata.get("Content-Range");
        if(s != null) {
            String[] arr_s = s.split("[ -/]+");
            try {
                return new Long[]{Long.parseLong(arr_s[1]), Long.parseLong(arr_s[2])};
            }
            catch(NumberFormatException numberFormatException0) {
                throw new AmazonClientException("Unable to parse content range. Header \'Content-Range\' has corrupted data" + numberFormatException0.getMessage(), numberFormatException0);
            }
        }
        return null;
    }

    public String getContentType() {
    }

    public String getETag() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public Date getExpirationTime() {
        return DateUtils.cloneDate(this.expirationTime);
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public String getExpirationTimeRuleId() {
    }

    public Date getHttpExpiresDate() {
        return DateUtils.cloneDate(this.httpExpiresDate);
    }

    public long getInstanceLength() {
    }

    public Date getLastModified() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectRestoreResult
    public Boolean getOngoingRestore() {
    }

    public Integer getPartCount() {
    }

    public Map getRawMetadata() {
    }

    public Object getRawMetadataValue(String s) {
    }

    public String getReplicationStatus() {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectRestoreResult
    public Date getRestoreExpirationTime() {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public String getSSEAlgorithm() {
    }

    public String getSSEAwsKmsKeyId() {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public String getSSECustomerAlgorithm() {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public String getSSECustomerKeyMd5() {
    }

    public String getServerSideEncryption() {
    }

    public String getStorageClass() {
    }

    public String getUserMetaDataOf(String s) {
    }

    public Map getUserMetadata() {
    }

    public String getVersionId() {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public boolean isRequesterCharged() {
    }

    public void setCacheControl(String s) {
    }

    public void setContentDisposition(String s) {
        this.metadata.put("Content-Disposition", s);
    }

    public void setContentEncoding(String s) {
        this.metadata.put("Content-Encoding", s);
    }

    public void setContentLanguage(String s) {
    }

    public void setContentLength(long v) {
    }

    public void setContentMD5(String s) {
    }

    public void setContentType(String s) {
        this.metadata.put("Content-Type", s);
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTime(Date date0) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectExpirationResult
    public void setExpirationTimeRuleId(String s) {
    }

    public void setHeader(String s, Object object0) {
    }

    public void setHttpExpiresDate(Date date0) {
    }

    public void setLastModified(Date date0) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectRestoreResult
    public void setOngoingRestore(boolean z) {
    }

    @Override  // com.amazonaws.services.s3.internal.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
    }

    @Override  // com.amazonaws.services.s3.internal.ObjectRestoreResult
    public void setRestoreExpirationTime(Date date0) {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public void setSSEAlgorithm(String s) {
        this.metadata.put("x-amz-server-side-encryption", s);
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public void setSSECustomerAlgorithm(String s) {
    }

    @Override  // com.amazonaws.services.s3.internal.ServerSideEncryptionResult
    public void setSSECustomerKeyMd5(String s) {
    }

    @Deprecated
    public void setServerSideEncryption(String s) {
        this.metadata.put("x-amz-server-side-encryption", s);
    }

    public void setStorageClass(StorageClass storageClass0) {
        this.metadata.put("x-amz-storage-class", storageClass0);
    }

    public void setUserMetadata(Map map0) {
    }
}

