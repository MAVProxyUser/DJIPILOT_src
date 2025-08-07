package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSAESOAEPparams;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import org.bouncycastle.jcajce.util.MessageDigestUtils;

public abstract class AlgorithmParametersSpi extends java.security.AlgorithmParametersSpi {
    public static class OAEP extends AlgorithmParametersSpi {
        OAEPParameterSpec currentSpec;

        @Override
        protected byte[] engineGetEncoded() {
        }

        @Override
        protected byte[] engineGetEncoded(String s) {
            return (this.isASN1FormatString(s)) || (s.equalsIgnoreCase("X.509")) ? this.engineGetEncoded() : null;
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
            if((algorithmParameterSpec0 instanceof OAEPParameterSpec)) {
                this.currentSpec = (OAEPParameterSpec)algorithmParameterSpec0;
                return;
            }
            throw new InvalidParameterSpecException("OAEPParameterSpec required to initialise an OAEP algorithm parameters object");
        }

        @Override
        protected void engineInit(byte[] arr_b) throws IOException {
            try {
                RSAESOAEPparams rSAESOAEPparams0 = RSAESOAEPparams.getInstance(arr_b);
                if(rSAESOAEPparams0.getMaskGenAlgorithm().getAlgorithm().equals(PKCSObjectIdentifiers.id_mgf1)) {
                    this.currentSpec = new OAEPParameterSpec(MessageDigestUtils.getDigestName(rSAESOAEPparams0.getHashAlgorithm().getAlgorithm()), OAEPParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(MessageDigestUtils.getDigestName(AlgorithmIdentifier.getInstance(rSAESOAEPparams0.getMaskGenAlgorithm().getParameters()).getAlgorithm())), new PSource.PSpecified(ASN1OctetString.getInstance(rSAESOAEPparams0.getPSourceAlgorithm().getParameters()).getOctets()));
                    return;
                }
                throw new IOException("unknown mask generation function: " + rSAESOAEPparams0.getMaskGenAlgorithm().getAlgorithm());
            }
            catch(ClassCastException unused_ex) {
                throw new IOException("Not a valid OAEP Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException unused_ex) {
                throw new IOException("Not a valid OAEP Parameter encoding.");
            }
        }

        @Override
        protected void engineInit(byte[] arr_b, String s) throws IOException {
        }

        @Override
        protected String engineToString() {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi
        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    public static class PSS extends AlgorithmParametersSpi {
        PSSParameterSpec currentSpec;

        @Override
        protected byte[] engineGetEncoded() throws IOException {
            PSSParameterSpec pSSParameterSpec0 = this.currentSpec;
            AlgorithmIdentifier algorithmIdentifier0 = new AlgorithmIdentifier(DigestFactory.getOID(pSSParameterSpec0.getDigestAlgorithm()), DERNull.INSTANCE);
            AlgorithmIdentifier algorithmIdentifier1 = new AlgorithmIdentifier(DigestFactory.getOID(((MGF1ParameterSpec)pSSParameterSpec0.getMGFParameters()).getDigestAlgorithm()), DERNull.INSTANCE);
            return new RSASSAPSSparams(algorithmIdentifier0, new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, algorithmIdentifier1), new ASN1Integer(((long)pSSParameterSpec0.getSaltLength())), new ASN1Integer(((long)pSSParameterSpec0.getTrailerField()))).getEncoded("DER");
        }

        @Override
        protected byte[] engineGetEncoded(String s) throws IOException {
        }

        @Override
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
        }

        @Override
        protected void engineInit(byte[] arr_b) throws IOException {
            try {
                RSASSAPSSparams rSASSAPSSparams0 = RSASSAPSSparams.getInstance(arr_b);
                if(rSASSAPSSparams0.getMaskGenAlgorithm().getAlgorithm().equals(PKCSObjectIdentifiers.id_mgf1)) {
                    this.currentSpec = new PSSParameterSpec(MessageDigestUtils.getDigestName(rSASSAPSSparams0.getHashAlgorithm().getAlgorithm()), "MGF1", new MGF1ParameterSpec(MessageDigestUtils.getDigestName(AlgorithmIdentifier.getInstance(rSASSAPSSparams0.getMaskGenAlgorithm().getParameters()).getAlgorithm())), rSASSAPSSparams0.getSaltLength().intValue(), rSASSAPSSparams0.getTrailerField().intValue());
                    return;
                }
                throw new IOException("unknown mask generation function: " + rSASSAPSSparams0.getMaskGenAlgorithm().getAlgorithm());
            }
            catch(ClassCastException unused_ex) {
                throw new IOException("Not a valid PSS Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException unused_ex) {
                throw new IOException("Not a valid PSS Parameter encoding.");
            }
        }

        @Override
        protected void engineInit(byte[] arr_b, String s) throws IOException {
            if(!this.isASN1FormatString(s) && !s.equalsIgnoreCase("X.509")) {
                throw new IOException("Unknown parameter format " + s);
            }
            this.engineInit(arr_b);
        }

        @Override
        protected String engineToString() {
        }

        @Override  // org.bouncycastle.jcajce.provider.asymmetric.rsa.AlgorithmParametersSpi
        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        }
    }

    @Override
    protected AlgorithmParameterSpec engineGetParameterSpec(Class class0) throws InvalidParameterSpecException {
        if(class0 != null) {
            return this.localEngineGetParameterSpec(class0);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }

    protected boolean isASN1FormatString(String s) {
    }

    protected abstract AlgorithmParameterSpec localEngineGetParameterSpec(Class arg1) throws InvalidParameterSpecException;
}

