package com.drew.metadata.exif;

import com.drew.metadata.TagDescriptor;

public class PanasonicRawWbInfoDescriptor extends TagDescriptor {
    public PanasonicRawWbInfoDescriptor(PanasonicRawWbInfoDirectory panasonicRawWbInfoDirectory0) {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }

    public String zY(int v) {
        Integer integer0 = ((PanasonicRawWbInfoDirectory)this.hrk).zA(v);
        return integer0 == null ? null : super.Wwwwwwwwwwwwwwwwwwwwww(integer0.shortValue());
    }
}

