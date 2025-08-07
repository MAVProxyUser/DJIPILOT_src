package dji.thirdparty.okhttp3;

import dji.thirdparty.okhttp3.internal.Util;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okio.BufferedSink;

public final class FormBody extends RequestBody {
    public static final class Builder {
        private final Charset charset;
        private final List names;
        private final List values;

        public Builder() {
            this(null);
        }

        public Builder(Charset charset0) {
            this.names = new ArrayList();
            this.values = new ArrayList();
            this.charset = charset0;
        }

        public Builder add(String s, String s1) {
        }

        public Builder addEncoded(String s, String s1) {
        }

        public FormBody build() {
        }
    }

    private static final MediaType CONTENT_TYPE;
    private final List encodedNames;
    private final List encodedValues;

    static {
    }

    FormBody(List list0, List list1) {
        this.encodedNames = Util.immutableList(list0);
        this.encodedValues = Util.immutableList(list1);
    }

    @Override  // dji.thirdparty.okhttp3.RequestBody
    public long contentLength() {
    }

    @Override  // dji.thirdparty.okhttp3.RequestBody
    public MediaType contentType() {
    }

    public String encodedName(int v) {
    }

    public String encodedValue(int v) {
        return (String)this.encodedValues.get(v);
    }

    public String name(int v) {
    }

    public int size() {
    }

    public String value(int v) {
    }

    private long writeOrCountBytes(BufferedSink bufferedSink0, boolean z) {
    }

    @Override  // dji.thirdparty.okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink0) throws IOException {
    }
}

