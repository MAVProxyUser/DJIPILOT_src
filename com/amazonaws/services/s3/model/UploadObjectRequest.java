package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.services.s3.UploadObjectObserver;
import com.amazonaws.services.s3.internal.MultiFileOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class UploadObjectRequest extends AbstractPutObjectRequest implements MaterialsDescriptionProvider, Serializable {
    static final int MIN_PART_SIZE;
    private long diskLimit;
    private transient ExecutorService executorService;
    private Map materialsDescription;
    private transient MultiFileOutputStream multiFileOutputStream;
    private long partSize;
    private static final long serialVersionUID;
    private transient UploadObjectObserver uploadObjectObserver;
    private ObjectMetadata uploadPartMetadata;

    public UploadObjectRequest(String s, String s1, File file0) {
    }

    public UploadObjectRequest(String s, String s1, InputStream inputStream0, ObjectMetadata objectMetadata0) {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AmazonWebServiceRequest clone() {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public AbstractPutObjectRequest clone() {
    }

    public UploadObjectRequest clone() {
    }

    @Override  // com.amazonaws.services.s3.model.AbstractPutObjectRequest
    public Object clone() throws CloneNotSupportedException {
    }

    public long getDiskLimit() {
    }

    public ExecutorService getExecutorService() {
        return this.executorService;
    }

    @Override  // com.amazonaws.services.s3.model.MaterialsDescriptionProvider
    public Map getMaterialsDescription() {
        return this.materialsDescription;
    }

    public MultiFileOutputStream getMultiFileOutputStream() {
    }

    public long getPartSize() {
    }

    public UploadObjectObserver getUploadObjectObserver() {
    }

    public ObjectMetadata getUploadPartMetadata() {
        return this.uploadPartMetadata;
    }

    public void setMaterialsDescription(Map map0) {
    }

    public void setUploadPartMetadata(ObjectMetadata objectMetadata0) {
    }

    public UploadObjectRequest withDiskLimit(long v) {
        this.diskLimit = v;
        return this;
    }

    public UploadObjectRequest withExecutorService(ExecutorService executorService0) {
    }

    public UploadObjectRequest withMaterialsDescription(Map map0) {
    }

    public UploadObjectRequest withMultiFileOutputStream(MultiFileOutputStream multiFileOutputStream0) {
    }

    public UploadObjectRequest withPartSize(long v) {
    }

    public UploadObjectRequest withUploadObjectObserver(UploadObjectObserver uploadObjectObserver0) {
    }

    public UploadObjectRequest withUploadPartMetadata(ObjectMetadata objectMetadata0) {
    }
}

