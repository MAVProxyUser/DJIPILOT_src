package com.amazonaws.services.s3.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.internal.XmlWriter;
import com.amazonaws.services.s3.model.DeleteObjectsRequest.KeyVersion;
import com.amazonaws.services.s3.model.DeleteObjectsRequest;

public class MultiObjectDeleteXmlFactory {
    public byte[] convertToXmlByteArray(DeleteObjectsRequest deleteObjectsRequest0) throws AmazonClientException {
        XmlWriter xmlWriter0 = new XmlWriter();
        xmlWriter0.start("Delete");
        if(deleteObjectsRequest0.getQuiet()) {
            xmlWriter0.start("Quiet").value("true").end();
        }
        for(Object object0: deleteObjectsRequest0.getKeys()) {
            this.writeKeyVersion(xmlWriter0, ((KeyVersion)object0));
        }
        xmlWriter0.end();
        return xmlWriter0.getBytes();
    }

    private void writeKeyVersion(XmlWriter xmlWriter0, KeyVersion deleteObjectsRequest$KeyVersion0) {
    }
}

