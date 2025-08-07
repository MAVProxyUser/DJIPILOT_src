package org.bouncycastle.cms;

import org.bouncycastle.operator.OperatorCreationException;

public interface SignerInformationVerifierProvider {
    SignerInformationVerifier get(SignerId arg1) throws OperatorCreationException;
}

