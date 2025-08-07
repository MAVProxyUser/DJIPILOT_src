package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;

public class AppleMakernoteDescriptor extends TagDescriptor {
    public AppleMakernoteDescriptor(AppleMakernoteDirectory appleMakernoteDirectory0) {
        super(appleMakernoteDirectory0);
    }

    public String cfi() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(10, 3, new String[]{"HDR Image", "Original Image"});
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        return v == 10 ? this.cfi() : super.zL(v);
    }
}

