package org.bouncycastle.est;

public class ESTServiceBuilder {
    protected ESTClientProvider clientProvider;
    protected String label;
    protected final String server;

    public ESTServiceBuilder(String s) {
    }

    public ESTService build() {
    }

    public ESTServiceBuilder withClientProvider(ESTClientProvider eSTClientProvider0) {
        this.clientProvider = eSTClientProvider0;
        return this;
    }

    public ESTServiceBuilder withLabel(String s) {
    }
}

