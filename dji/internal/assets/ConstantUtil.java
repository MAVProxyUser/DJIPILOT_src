package dji.internal.assets;

import java.io.File;
import java.io.IOException;

public class ConstantUtil {
    public static final String ACTION_CREATE;
    public static final String ACTION_FIND;
    public static final String ASSETS_EXTERNAL_HEAD;
    public static final String ASSETS_INTERNAL_HEAD;
    public static final String DJI_PATH;
    public static final String EXPANSION_PATH;
    public static final String joO;

    static {
    }

    public static void Illlllllllllllllllllll(File file0) throws IOException {
        if(file0.exists()) {
            if(file0.isDirectory()) {
                return;
            }
            throw new IOException("Can\'t create directory, a file is in the way");
        }
        file0.mkdirs();
        if(file0.isDirectory()) {
            return;
        }
        throw new IOException("Unable to create directory");
    }

    public static String cq(String s) {
    }

    public static String cr(String s) {
        return s.charAt(0) == 0x2F ? s : "/" + s;
    }
}

