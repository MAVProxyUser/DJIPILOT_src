package com.drew.metadata.icc;

import com.drew.metadata.TagDescriptor;
import java.io.IOException;

public class IccDescriptor extends TagDescriptor {
    private static final int hNC;
    private static final int hND;
    private static final int hNE;
    private static final int hNF;
    private static final int hNG;
    private static final int hNH;
    private static final int hNI;

    public IccDescriptor(IccDirectory iccDirectory0) {
    }

    private String Ah(int v) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, int v, boolean z) {
    }

    private String clJ() {
    }

    private String clK() {
    }

    private String clL() {
    }

    private String clM() {
        Integer integer0 = ((IccDirectory)this.hrk).zA(8);
        return integer0 == null ? null : String.format("%d.%d.%d", ((int)((((int)integer0) & 0xFF000000) >> 24)), ((int)((((int)integer0) & 0xF00000) >> 20)), ((int)((((int)integer0) & 0xF0000) >> 16)));
    }

    private static int pt(String s) throws IOException {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

