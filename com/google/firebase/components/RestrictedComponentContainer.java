package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Provider;
import java.util.Set;

final class RestrictedComponentContainer extends AbstractComponentContainer {
    static class RestrictedPublisher implements Publisher {
        private final Set allowedPublishedEvents;
        private final Publisher delegate;

        public RestrictedPublisher(Set set0, Publisher publisher0) {
        }

        @Override  // com.google.firebase.events.Publisher
        public void publish(Event event0) {
        }
    }

    private final Set allowedDirectInterfaces;
    private final Set allowedProviderInterfaces;
    private final Set allowedPublishedEvents;
    private final Set allowedSetDirectInterfaces;
    private final Set allowedSetProviderInterfaces;
    private final ComponentContainer delegateContainer;

    RestrictedComponentContainer(Component component0, ComponentContainer componentContainer0) {
    }

    @Override  // com.google.firebase.components.AbstractComponentContainer
    public Object get(Class class0) {
    }

    @Override  // com.google.firebase.components.ComponentContainer
    public Provider getProvider(Class class0) {
    }

    @Override  // com.google.firebase.components.AbstractComponentContainer
    public Set setOf(Class class0) {
    }

    @Override  // com.google.firebase.components.ComponentContainer
    public Provider setOfProvider(Class class0) {
    }
}

