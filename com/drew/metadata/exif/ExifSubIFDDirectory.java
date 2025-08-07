package com.drew.metadata.exif;

import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

public class ExifSubIFDDirectory extends ExifDirectoryBase {
    protected static final HashMap hrp;
    public static final int huE;

    static {
    }

    public ExifSubIFDDirectory() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ExifSubIFDDescriptor(this));
    }

    public Date Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeZone timeZone0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x9004, this.getString(0x9292), timeZone0);
    }

    public Date Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeZone timeZone0) {
    }

    public Date aip() {
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public Date ceK() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

