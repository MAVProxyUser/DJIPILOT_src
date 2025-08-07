package com.drew.metadata.jpeg;

import com.drew.metadata.TagDescriptor;

public class JpegDescriptor extends TagDescriptor {
    public JpegDescriptor(JpegDirectory jpegDirectory0) {
    }

    public String Am(int v) {
    }

    public String cdN() {
        String s = ((JpegDirectory)this.hrk).getString(3);
        return s == null ? null : s + " pixels";
    }

    public String cdO() {
        String s = ((JpegDirectory)this.hrk).getString(1);
        return s == null ? null : s + " pixels";
    }

    public String cmT() {
    }

    public String cmU() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        if(v != -3) {
            switch(v) {
                case 0: {
                    return this.cmU();
                }
                case 3: {
                    break;
                }
                default: {
                    if(v != 1) {
                        switch(v) {
                            case 6: {
                                return this.Am(0);
                            }
                            case 7: {
                                return this.Am(1);
                            }
                            case 8: {
                                return this.Am(2);
                            }
                            case 9: {
                                return this.Am(3);
                            }
                        }
                        return super.zL(v);
                    }
                    return this.cdO();
                }
            }
            return this.cdN();
        }
        return this.cmT();
    }
}

