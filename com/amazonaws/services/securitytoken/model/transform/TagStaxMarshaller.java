package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.Tag;

class TagStaxMarshaller {
    private static TagStaxMarshaller instance;

    public static TagStaxMarshaller getInstance() {
        if(TagStaxMarshaller.instance == null) {
            TagStaxMarshaller.instance = new TagStaxMarshaller();
        }
        return TagStaxMarshaller.instance;
    }

    public void marshall(Tag tag0, Request request0, String s) {
    }
}

