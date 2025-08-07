package com.drew.metadata.gif;

import com.drew.metadata.Directory;
import java.util.HashMap;

public class GifControlDirectory extends Directory {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DisposalMethod extends Enum {
        public static final enum DisposalMethod DO_NOT_DISPOSE;
        public static final enum DisposalMethod INVALID;
        public static final enum DisposalMethod NOT_SPECIFIED;
        public static final enum DisposalMethod RESTORE_TO_BACKGROUND_COLOR;
        public static final enum DisposalMethod RESTORE_TO_PREVIOUS;
        public static final enum DisposalMethod TO_BE_DEFINED;
        private static final DisposalMethod[] hNm;

        static {
        }

        private DisposalMethod(String s, int v) {
        }

        @Override
        public String toString() {
        }

        public static DisposalMethod typeOf(int v) {
        }

        public static DisposalMethod valueOf(String s) {
            return (DisposalMethod)Enum.valueOf(DisposalMethod.class, s);
        }

        public static DisposalMethod[] values() {
            return (DisposalMethod[])DisposalMethod.hNm.clone();
        }
    }

    public static final int hNg;
    public static final int hNh;
    public static final int hNi;
    public static final int hNj;
    public static final int hNk;
    protected static final HashMap hrp;

    static {
        GifControlDirectory.hrp = new HashMap();
        GifControlDirectory.hrp.put(Integer.valueOf(1), "Delay");
        GifControlDirectory.hrp.put(Integer.valueOf(2), "Disposal Method");
        GifControlDirectory.hrp.put(Integer.valueOf(3), "User Input Flag");
        GifControlDirectory.hrp.put(Integer.valueOf(4), "Transparent Color Flag");
        GifControlDirectory.hrp.put(Integer.valueOf(5), "Transparent Color Index");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public DisposalMethod clH() {
    }

    public boolean clI() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
        return "GIF Control";
    }

    class com.drew.metadata.gif.GifControlDirectory.1 {
        static final int[] hNl;

        static {
        }
    }

}

