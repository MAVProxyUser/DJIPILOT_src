package com.amazonaws.services.s3.model;

import com.amazonaws.services.s3.model.lifecycle.LifecycleFilter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class BucketLifecycleConfiguration implements Serializable {
    public static class NoncurrentVersionTransition implements Serializable {
        private int days;
        private String storageClass;

        public int getDays() {
        }

        @Deprecated
        public StorageClass getStorageClass() {
            try {
                return StorageClass.fromValue(this.storageClass);
            }
            catch(IllegalArgumentException unused_ex) {
                return null;
            }
        }

        public String getStorageClassAsString() {
        }

        public void setDays(int v) {
        }

        public void setStorageClass(StorageClass storageClass0) {
            if(storageClass0 == null) {
                this.setStorageClass(((String)0));
                return;
            }
            this.setStorageClass(storageClass0.toString());
        }

        public void setStorageClass(String s) {
        }

        public NoncurrentVersionTransition withDays(int v) {
        }

        public NoncurrentVersionTransition withStorageClass(StorageClass storageClass0) {
        }

        public NoncurrentVersionTransition withStorageClass(String s) {
        }
    }

    public static class Rule implements Serializable {
        private AbortIncompleteMultipartUpload abortIncompleteMultipartUpload;
        private Date expirationDate;
        private int expirationInDays;
        private boolean expiredObjectDeleteMarker;
        private LifecycleFilter filter;
        private String id;
        private int noncurrentVersionExpirationInDays;
        private List noncurrentVersionTransitions;
        private String prefix;
        private String status;
        private List transitions;

        public Rule addNoncurrentVersionTransition(NoncurrentVersionTransition bucketLifecycleConfiguration$NoncurrentVersionTransition0) {
        }

        public Rule addTransition(Transition bucketLifecycleConfiguration$Transition0) {
        }

        public AbortIncompleteMultipartUpload getAbortIncompleteMultipartUpload() {
        }

        public Date getExpirationDate() {
            return this.expirationDate;
        }

        public int getExpirationInDays() {
        }

        public LifecycleFilter getFilter() {
        }

        public String getId() {
        }

        public int getNoncurrentVersionExpirationInDays() {
        }

        public NoncurrentVersionTransition getNoncurrentVersionTransition() {
        }

        public List getNoncurrentVersionTransitions() {
        }

        @Deprecated
        public String getPrefix() {
            return this.prefix;
        }

        public String getStatus() {
        }

        public Transition getTransition() {
        }

        public List getTransitions() {
        }

        public boolean isExpiredObjectDeleteMarker() {
        }

        public void setAbortIncompleteMultipartUpload(AbortIncompleteMultipartUpload abortIncompleteMultipartUpload0) {
        }

        public void setExpirationDate(Date date0) {
        }

        public void setExpirationInDays(int v) {
        }

        public void setExpiredObjectDeleteMarker(boolean z) {
            this.expiredObjectDeleteMarker = z;
        }

        public void setFilter(LifecycleFilter lifecycleFilter0) {
            this.filter = lifecycleFilter0;
        }

        public void setId(String s) {
        }

        public void setNoncurrentVersionExpirationInDays(int v) {
        }

        public void setNoncurrentVersionTransition(NoncurrentVersionTransition bucketLifecycleConfiguration$NoncurrentVersionTransition0) {
        }

        public void setNoncurrentVersionTransitions(List list0) {
        }

        public void setPrefix(String s) {
        }

        public void setStatus(String s) {
        }

        @Deprecated
        public void setTransition(Transition bucketLifecycleConfiguration$Transition0) {
            this.setTransitions(Arrays.asList(new Transition[]{bucketLifecycleConfiguration$Transition0}));
        }

        public void setTransitions(List list0) {
        }

        public Rule withAbortIncompleteMultipartUpload(AbortIncompleteMultipartUpload abortIncompleteMultipartUpload0) {
        }

        public Rule withExpirationDate(Date date0) {
        }

        public Rule withExpirationInDays(int v) {
        }

        public Rule withExpiredObjectDeleteMarker(boolean z) {
            this.expiredObjectDeleteMarker = z;
            return this;
        }

        public Rule withFilter(LifecycleFilter lifecycleFilter0) {
        }

        public Rule withId(String s) {
        }

        public Rule withNoncurrentVersionExpirationInDays(int v) {
            this.setNoncurrentVersionExpirationInDays(v);
            return this;
        }

        @Deprecated
        public Rule withNoncurrentVersionTransition(NoncurrentVersionTransition bucketLifecycleConfiguration$NoncurrentVersionTransition0) {
            this.setNoncurrentVersionTransitions(Arrays.asList(new NoncurrentVersionTransition[]{bucketLifecycleConfiguration$NoncurrentVersionTransition0}));
            return this;
        }

        public Rule withNoncurrentVersionTransitions(List list0) {
        }

        public Rule withPrefix(String s) {
        }

        public Rule withStatus(String s) {
        }

        @Deprecated
        public Rule withTransition(Transition bucketLifecycleConfiguration$Transition0) {
            this.setTransitions(Arrays.asList(new Transition[]{bucketLifecycleConfiguration$Transition0}));
            return this;
        }

        public Rule withTransitions(List list0) {
        }
    }

    public static class Transition implements Serializable {
        private Date date;
        private int days;
        private String storageClass;

        public Transition() {
            this.days = -1;
        }

        public Date getDate() {
        }

        public int getDays() {
        }

        public StorageClass getStorageClass() {
        }

        public String getStorageClassAsString() {
            return this.storageClass;
        }

        public void setDate(Date date0) {
        }

        public void setDays(int v) {
        }

        public void setStorageClass(StorageClass storageClass0) {
        }

        public void setStorageClass(String s) {
        }

        public Transition withDate(Date date0) {
        }

        public Transition withDays(int v) {
        }

        public Transition withStorageClass(StorageClass storageClass0) {
        }

        public Transition withStorageClass(String s) {
        }
    }

    public static final String DISABLED;
    public static final String ENABLED;
    private List rules;

    public BucketLifecycleConfiguration() {
    }

    public BucketLifecycleConfiguration(List list0) {
    }

    public List getRules() {
        return this.rules;
    }

    public void setRules(List list0) {
    }

    public BucketLifecycleConfiguration withRules(List list0) {
    }

    public BucketLifecycleConfiguration withRules(Rule[] arr_bucketLifecycleConfiguration$Rule) {
    }
}

