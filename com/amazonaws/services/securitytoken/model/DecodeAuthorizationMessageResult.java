package com.amazonaws.services.securitytoken.model;

import java.io.Serializable;

public class DecodeAuthorizationMessageResult implements Serializable {
    private String decodedMessage;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(!(object0 instanceof DecodeAuthorizationMessageResult)) {
            return false;
        }
        return ((((DecodeAuthorizationMessageResult)object0).getDecodedMessage() == null ? 1 : 0) ^ (this.getDecodedMessage() == null ? 1 : 0)) != 0 ? false : ((DecodeAuthorizationMessageResult)object0).getDecodedMessage() == null || (((DecodeAuthorizationMessageResult)object0).getDecodedMessage().equals(this.getDecodedMessage()));
    }

    public String getDecodedMessage() {
    }

    @Override
    public int hashCode() {
    }

    public void setDecodedMessage(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("{");
        if(this.getDecodedMessage() != null) {
            stringBuilder0.append("DecodedMessage: " + this.getDecodedMessage());
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    public DecodeAuthorizationMessageResult withDecodedMessage(String s) {
    }
}

