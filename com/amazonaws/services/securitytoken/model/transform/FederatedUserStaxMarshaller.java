package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.FederatedUser;

class FederatedUserStaxMarshaller {
    private static FederatedUserStaxMarshaller instance;

    public static FederatedUserStaxMarshaller getInstance() {
        if(FederatedUserStaxMarshaller.instance == null) {
            FederatedUserStaxMarshaller.instance = new FederatedUserStaxMarshaller();
        }
        return FederatedUserStaxMarshaller.instance;
    }

    public void marshall(FederatedUser federatedUser0, Request request0, String s) {
    }
}

