package org.bouncycastle.x509;

import java.io.InputStream;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;
import org.bouncycastle.x509.util.StreamParser;
import org.bouncycastle.x509.util.StreamParsingException;

public class X509StreamParser implements StreamParser {
    private Provider _provider;
    private X509StreamParserSpi _spi;

    private X509StreamParser(Provider provider0, X509StreamParserSpi x509StreamParserSpi0) {
    }

    private static X509StreamParser createParser(Implementation x509Util$Implementation0) {
    }

    public static X509StreamParser getInstance(String s) throws NoSuchParserException {
    }

    public static X509StreamParser getInstance(String s, String s1) throws NoSuchParserException, NoSuchProviderException {
        return X509StreamParser.getInstance(s, X509Util.getProvider(s1));
    }

    public static X509StreamParser getInstance(String s, Provider provider0) throws NoSuchParserException {
    }

    public Provider getProvider() {
    }

    public void init(InputStream inputStream0) {
        this._spi.engineInit(inputStream0);
    }

    public void init(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.x509.util.StreamParser
    public Object read() throws StreamParsingException {
    }

    @Override  // org.bouncycastle.x509.util.StreamParser
    public Collection readAll() throws StreamParsingException {
        return this._spi.engineReadAll();
    }
}

