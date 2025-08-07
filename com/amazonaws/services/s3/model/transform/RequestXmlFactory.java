package com.amazonaws.services.s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.model.PartETag;
import com.amazonaws.services.s3.model.RestoreObjectRequest;
import java.util.Comparator;
import java.util.List;

public class RequestXmlFactory {
    public static byte[] convertToXmlByteArray(RestoreObjectRequest restoreObjectRequest0) throws AmazonClientException {
    }

    public static byte[] convertToXmlByteArray(List list0) {

        final class com.amazonaws.services.s3.model.transform.RequestXmlFactory.1 implements Comparator {
            com.amazonaws.services.s3.model.transform.RequestXmlFactory.1() {
                super();
            }

            public int compare(PartETag partETag0, PartETag partETag1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.compare(((PartETag)object0), ((PartETag)object1));
            }
        }

    }
}

