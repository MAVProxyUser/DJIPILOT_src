package org.bouncycastle.jcajce.spec;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.security.spec.AlgorithmParameterSpec;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class SkeinParameterSpec implements AlgorithmParameterSpec {
    public static class Builder {
        private Map parameters;

        public Builder() {
            this.parameters = new HashMap();
        }

        public Builder(SkeinParameterSpec skeinParameterSpec0) {
            this.parameters = new HashMap();
            for(Object object0: SkeinParameterSpec.access$000(skeinParameterSpec0).keySet()) {
                this.parameters.put(((Integer)object0), SkeinParameterSpec.access$000(skeinParameterSpec0).get(((Integer)object0)));
            }
        }

        public SkeinParameterSpec build() {
        }

        public Builder set(int v, byte[] arr_b) {
        }

        public Builder setKey(byte[] arr_b) {
        }

        public Builder setKeyIdentifier(byte[] arr_b) {
            return this.set(16, arr_b);
        }

        public Builder setNonce(byte[] arr_b) {
            return this.set(20, arr_b);
        }

        public Builder setPersonalisation(Date date0, String s, String s1) {
            try {
                ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(byteArrayOutputStream0, "UTF-8");
                outputStreamWriter0.write(new SimpleDateFormat("YYYYMMDD").format(date0));
                outputStreamWriter0.write(" ");
                outputStreamWriter0.write(s);
                outputStreamWriter0.write(" ");
                outputStreamWriter0.write(s1);
                outputStreamWriter0.close();
                return this.set(8, byteArrayOutputStream0.toByteArray());
            }
            catch(IOException iOException0) {
                throw new IllegalStateException("Byte I/O failed: " + iOException0);
            }
        }

        public Builder setPersonalisation(Date date0, Locale locale0, String s, String s1) {
        }

        public Builder setPersonalisation(byte[] arr_b) {
        }

        public Builder setPublicKey(byte[] arr_b) {
            return this.set(12, arr_b);
        }
    }

    public static final int PARAM_TYPE_CONFIG;
    public static final int PARAM_TYPE_KEY;
    public static final int PARAM_TYPE_KEY_IDENTIFIER;
    public static final int PARAM_TYPE_MESSAGE;
    public static final int PARAM_TYPE_NONCE;
    public static final int PARAM_TYPE_OUTPUT;
    public static final int PARAM_TYPE_PERSONALISATION;
    public static final int PARAM_TYPE_PUBLIC_KEY;
    private Map parameters;

    public SkeinParameterSpec() {
    }

    private SkeinParameterSpec(Map map0) {
    }

    SkeinParameterSpec(Map map0, org.bouncycastle.jcajce.spec.SkeinParameterSpec.1 skeinParameterSpec$10) {
    }

    static Map access$000(SkeinParameterSpec skeinParameterSpec0) {
    }

    public byte[] getKey() {
    }

    public byte[] getKeyIdentifier() {
    }

    public byte[] getNonce() {
    }

    public Map getParameters() {
    }

    public byte[] getPersonalisation() {
    }

    public byte[] getPublicKey() {
    }

    class org.bouncycastle.jcajce.spec.SkeinParameterSpec.1 {
    }

}

