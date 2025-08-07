package com.drew.metadata.photoshop;

import com.drew.lang.ByteArrayReader;
import com.drew.metadata.TagDescriptor;
import java.io.IOException;

public class PhotoshopDescriptor extends TagDescriptor {
    public PhotoshopDescriptor(PhotoshopDirectory photoshopDirectory0) {
    }

    public String Ao(int v) {
    }

    private String Ap(int v) {
    }

    private String Aq(int v) {
    }

    private String Ar(int v) {
    }

    private String As(int v) {
    }

    public String ckL() {
    }

    public String cmY() {
    }

    public String cmZ() {
        try {
            byte[] arr_b = ((PhotoshopDirectory)this.hrk).getByteArray(1064);
            return arr_b == null ? null : Double.toString(new ByteArrayReader(arr_b).zx(4));
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public String cna() {
    }

    public String cnb() {
    }

    public String cnc() {
        try {
            byte[] arr_b = ((PhotoshopDirectory)this.hrk).getByteArray(1050);
            if(arr_b == null) {
                return null;
            }
            ByteArrayReader byteArrayReader0 = new ByteArrayReader(arr_b);
            int v = byteArrayReader0.ee(20) * 2;
            String s = byteArrayReader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(24, v, "UTF-16");
            int v1 = byteArrayReader0.ee(v + 24);
            return String.format("%s (%d,%d,%d,%d) %d Slices", s, byteArrayReader0.ee(4), byteArrayReader0.ee(8), byteArrayReader0.ee(12), byteArrayReader0.ee(16), v1);
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }
}

