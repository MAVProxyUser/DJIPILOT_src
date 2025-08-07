package org.bouncycastle.cert.dane;

public class DANEEntryStoreBuilder {
    private final DANEEntryFetcherFactory daneEntryFetcher;

    public DANEEntryStoreBuilder(DANEEntryFetcherFactory dANEEntryFetcherFactory0) {
    }

    public DANEEntryStore build(String s) throws DANEException {
        return new DANEEntryStore(this.daneEntryFetcher.build(s).getEntries());
    }
}

