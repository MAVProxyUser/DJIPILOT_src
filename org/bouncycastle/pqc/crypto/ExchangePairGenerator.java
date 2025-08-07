package org.bouncycastle.pqc.crypto;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public interface ExchangePairGenerator {
    ExchangePair GenerateExchange(AsymmetricKeyParameter arg1);

    ExchangePair generateExchange(AsymmetricKeyParameter arg1);
}

