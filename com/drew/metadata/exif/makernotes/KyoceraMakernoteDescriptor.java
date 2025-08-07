package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

public class KyoceraMakernoteDescriptor extends TagDescriptor {
    public KyoceraMakernoteDescriptor(KyoceraMakernoteDirectory kyoceraMakernoteDirectory0) {
    }

    public String cgJ() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        return v == 1 ? this.cgJ() : super.zL(v);
    }
}

