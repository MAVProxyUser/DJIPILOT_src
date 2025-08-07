package dji.thirdparty.okhttp3;

import java.io.IOException;

public interface Callback {
    void onFailure(Call arg1, IOException arg2);

    void onResponse(Call arg1, Response arg2) throws IOException;
}

