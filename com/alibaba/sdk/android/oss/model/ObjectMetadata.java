package com.alibaba.sdk.android.oss.model;

import java.text.ParseException;
import java.util.Date;
import java.util.Map;

public class ObjectMetadata {
    public static final String AES_256_SERVER_SIDE_ENCRYPTION;
    private Map metadata;
    private Map userMetadata;

    public void Zzz(String s) {
        this.metadata.put("x-oss-hash-sha1", s);
    }

    public void addUserMetadata(String s, String s1) {
    }

    public String getCacheControl() {
        return (String)this.metadata.get("Cache-Control");
    }

    public String getContentDisposition() {
    }

    public String getContentEncoding() {
    }

    public long getContentLength() {
    }

    public String getContentMD5() {
    }

    public String getContentType() {
    }

    public String getETag() {
        return (String)this.metadata.get("ETag");
    }

    public Date getExpirationTime() throws ParseException {
    }

    public Date getLastModified() {
        return (Date)this.metadata.get("Last-Modified");
    }

    public Map getRawMetadata() {
    }

    public String getServerSideEncryption() {
        return (String)this.metadata.get("x-oss-server-side-encryption");
    }

    public Map getUserMetadata() {
        return this.userMetadata;
    }

    public void setCacheControl(String s) {
    }

    public void setContentDisposition(String s) {
    }

    public void setContentEncoding(String s) {
    }

    public void setContentLength(long v) {
    }

    public void setContentMD5(String s) {
    }

    public void setContentType(String s) {
    }

    public void setExpirationTime(Date date0) {
    }

    public void setHeader(String s, Object object0) {
    }

    public void setLastModified(Date date0) {
    }

    public void setServerSideEncryption(String s) {
        this.metadata.put("x-oss-server-side-encryption", s);
    }

    public void setUserMetadata(Map map0) {
    }

    @Override
    public String toString() {
    }

    public String zq() {
    }

    public String zr() {
    }

    public String zs() {
        return (String)this.metadata.get("x-oss-object-type");
    }
}

