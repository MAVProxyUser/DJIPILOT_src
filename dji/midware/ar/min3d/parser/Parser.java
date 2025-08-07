package dji.midware.ar.min3d.parser;

import android.content.res.Resources;
import java.io.InputStream;

public class Parser {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type MAX_3DS;
        public static final enum Type MD2;
        public static final enum Type OBJ;
        private static final Type[] kam;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
            return (Type[])Type.kam.clone();
        }
    }

    public static IParser Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type parser$Type0, Resources resources0, InputStream inputStream0, boolean z) {
    }

    public static IParser Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type parser$Type0, Resources resources0, String s, boolean z) {
        switch(dji.midware.ar.min3d.parser.Parser.1.kal[parser$Type0.ordinal()]) {
            case 1: {
                return new ObjParser(resources0, s, z);
            }
            case 2: {
                return new Max3DSParser(resources0, s, z);
            }
            case 3: {
                return new MD2Parser(resources0, s, z);
            }
            default: {
                return null;
            }
        }
    }

    class dji.midware.ar.min3d.parser.Parser.1 {
        static final int[] kal;

        static {
        }
    }

}

