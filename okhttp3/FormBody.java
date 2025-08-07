package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import okio.BufferedSink;

public final class FormBody extends RequestBody {
    public static final class Builder {
        private final Charset charset;
        private final List names;
        private final List values;

        public Builder() {
        }

        public Builder(Charset charset0) {
        }

        public Builder add(String s, String s1) {
            if(s != null) {
                if(s1 != null) {
                    String s2 = HttpUrl.canonicalize(s, " \"\':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.charset);
                    this.names.add(s2);
                    String s3 = HttpUrl.canonicalize(s1, " \"\':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.charset);
                    this.values.add(s3);
                    return this;
                }
                throw new NullPointerException("value == null");
            }
            throw new NullPointerException("name == null");
        }

        public Builder addEncoded(String s, String s1) {
            if(s != null) {
                if(s1 != null) {
                    String s2 = HttpUrl.canonicalize(s, " \"\':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.charset);
                    this.names.add(s2);
                    String s3 = HttpUrl.canonicalize(s1, " \"\':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.charset);
                    this.values.add(s3);
                    return this;
                }
                throw new NullPointerException("value == null");
            }
            throw new NullPointerException("name == null");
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
    }

    @Override  // okhttp3.RequestBody
    public long contentLength() {
    }

    @Override  // okhttp3.RequestBody
    public MediaType contentType() {
    }

    public String encodedName(int v) {
    }

    public String encodedValue(int v) {
    }

    public String name(int v) {
    }

    public int size() {
        return this.encodedNames.size();
    }

    public String value(int v) {
    }

    private long writeOrCountBytes(BufferedSink bufferedSink0, boolean z) {
    }

    @Override  // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink0) throws IOException {
    }
}

