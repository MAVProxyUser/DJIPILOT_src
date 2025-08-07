package org.bouncycastle.util.io.pem;

import java.util.Collections;
import java.util.List;

public class PemObject implements PemObjectGenerator {
    private static final List EMPTY_LIST;
    private byte[] content;
    private List headers;
    private String type;

    static {
    }

    public PemObject(String s, List list0, byte[] arr_b) {
        this.type = s;
        this.headers = Collections.unmodifiableList(list0);
        this.content = arr_b;
    }

    public PemObject(String s, byte[] arr_b) {
        this(s, PemObject.EMPTY_LIST, arr_b);
    }

    @Override  // org.bouncycastle.util.io.pem.PemObjectGenerator
    public PemObject generate() throws PemGenerationException {
    }

    public byte[] getContent() {
    }

    public List getHeaders() {
    }

    public String getType() {
    }
}

