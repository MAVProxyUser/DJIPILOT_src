package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import java.util.Set;

public class DefaultUserAgentPublisher implements UserAgentPublisher {
    private final GlobalLibraryVersionRegistrar gamesSDKRegistrar;
    private final String javaSDKVersionUserAgent;

    DefaultUserAgentPublisher(Set set0, GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar0) {
    }

    public static Component component() {
    }

    @Override  // com.google.firebase.platforminfo.UserAgentPublisher
    public String getUserAgent() {
    }

    static UserAgentPublisher lambda$component$0(ComponentContainer componentContainer0) {
    }

    private static String toUserAgent(Set set0) {
    }
}

