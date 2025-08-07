package okhttp3;

import java.io.IOException;
import javax.annotation.Nullable;

public interface Authenticator {
    public static final Authenticator NONE;

    static {
    }

    @Nullable
    Request authenticate(@Nullable Route arg1, Response arg2) throws IOException;

    class okhttp3.Authenticator.1 implements Authenticator {
        @Override  // okhttp3.Authenticator
        public Request authenticate(Route route0, Response response0) {
        }
    }

}

