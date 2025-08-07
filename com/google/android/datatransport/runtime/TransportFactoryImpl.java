package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import java.util.Set;

final class TransportFactoryImpl implements TransportFactory {
    private final Set supportedPayloadEncodings;
    private final TransportContext transportContext;
    private final TransportInternal transportInternal;

    TransportFactoryImpl(Set set0, TransportContext transportContext0, TransportInternal transportInternal0) {
    }

    @Override  // com.google.android.datatransport.TransportFactory
    public Transport getTransport(String s, Class class0, Encoding encoding0, Transformer transformer0) {
    }

    @Override  // com.google.android.datatransport.TransportFactory
    public Transport getTransport(String s, Class class0, Transformer transformer0) {
    }
}

