package okhttp3;

import java.nio.charset.Charset;
import java.util.Map;

public final class Challenge {
    private final Map authParams;
    private final String scheme;

    public Challenge(String s, String s1) {
    }

    public Challenge(String s, Map map0) {
    }

    public Map authParams() {
    }

    public Charset charset() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public String realm() {
        return (String)this.authParams.get("realm");
    }

    public String scheme() {
    }

    @Override
    public String toString() {
    }

    public Challenge withCharset(Charset charset0) {
    }
}

