package org.bouncycastle.crypto.params;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Locale;
import org.bouncycastle.crypto.CipherParameters;

public class SkeinParameters implements CipherParameters {
    public static class Builder {
        private Hashtable parameters;

        public Builder() {
        }

        public Builder(Hashtable hashtable0) {
        }

        public Builder(SkeinParameters skeinParameters0) {
        }

        public SkeinParameters build() {
        }

        public Builder set(int v, byte[] arr_b) {
        }

        public Builder setKey(byte[] arr_b) {
        }

        public Builder setKeyIdentifier(byte[] arr_b) {
        }

        public Builder setNonce(byte[] arr_b) {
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
    private Hashtable parameters;

    public SkeinParameters() {
    }

    private SkeinParameters(Hashtable hashtable0) {
    }

    SkeinParameters(Hashtable hashtable0, org.bouncycastle.crypto.params.SkeinParameters.1 skeinParameters$10) {
    }

    static Hashtable access$000(SkeinParameters skeinParameters0) {
    }

    public byte[] getKey() {
    }

    public byte[] getKeyIdentifier() {
    }

    public byte[] getNonce() {
    }

    public Hashtable getParameters() {
    }

    public byte[] getPersonalisation() {
    }

    public byte[] getPublicKey() {
    }

    class org.bouncycastle.crypto.params.SkeinParameters.1 {
    }

}

