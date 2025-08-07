package com.google.firebase.installations;

import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.List;

public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
    }

    static FirebaseInstallationsApi lambda$getComponents$0(ComponentContainer componentContainer0) {
        return new FirebaseInstallations(((FirebaseApp)componentContainer0.get(FirebaseApp.class)), ((UserAgentPublisher)componentContainer0.get(UserAgentPublisher.class)), ((HeartBeatInfo)componentContainer0.get(HeartBeatInfo.class)));
    }
}

