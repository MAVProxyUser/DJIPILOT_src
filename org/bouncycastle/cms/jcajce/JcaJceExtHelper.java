package org.bouncycastle.cms.jcajce;

import java.security.PrivateKey;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.operator.SymmetricKeyUnwrapper;
import org.bouncycastle.operator.jcajce.JceAsymmetricKeyUnwrapper;
import org.bouncycastle.operator.jcajce.JceKTSKeyUnwrapper;

interface JcaJceExtHelper extends JcaJceHelper {
    JceAsymmetricKeyUnwrapper createAsymmetricUnwrapper(AlgorithmIdentifier arg1, PrivateKey arg2);

    JceKTSKeyUnwrapper createAsymmetricUnwrapper(AlgorithmIdentifier arg1, PrivateKey arg2, byte[] arg3, byte[] arg4);

    SymmetricKeyUnwrapper createSymmetricUnwrapper(AlgorithmIdentifier arg1, SecretKey arg2);
}

