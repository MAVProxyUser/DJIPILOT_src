package dji.proto.djigo_services;

import android.util.Base64;
import com.dji.proto.DJIProtoUtil;
import java.io.IOException;

public class AbTestResponseWrapper {
    private static final String KEY;
    private static final String lAg;
    private String lAh;
    PostAbfuncsResponse lAi;
    private String message;
    private int status;

    public AbTestResponseWrapper(String s) {
    }

    private void Ab(String s) {
    }

    private PostAbfuncsResponse dMi() throws IOException {
    }

    public Boolean dMj() {
    }

    public String dMk() {
        try {
            this.lAi = this.dMi();
            if(this.lAi != null) {
                return new String(DJIProtoUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Base64.decode(this.lAi.aes_result, 2), this.lAh));
            }
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
        return "";
    }
}

