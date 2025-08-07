package com.amazonaws.services.s3.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Permission extends Enum {
    private static final Permission[] $VALUES;
    public static final enum Permission FullControl;
    public static final enum Permission Read;
    public static final enum Permission ReadAcp;
    public static final enum Permission Write;
    public static final enum Permission WriteAcp;
    private String headerName;
    private String permissionString;

    static {
        Permission.FullControl = new Permission("FullControl", 0, "FULL_CONTROL", "x-amz-grant-full-control");
        Permission.Read = new Permission("Read", 1, "READ", "x-amz-grant-read");
        Permission.Write = new Permission("Write", 2, "WRITE", "x-amz-grant-write");
        Permission.ReadAcp = new Permission("ReadAcp", 3, "READ_ACP", "x-amz-grant-read-acp");
        Permission.WriteAcp = new Permission("WriteAcp", 4, "WRITE_ACP", "x-amz-grant-write-acp");
        Permission.$VALUES = new Permission[]{Permission.FullControl, Permission.Read, Permission.Write, Permission.ReadAcp, Permission.WriteAcp};
    }

    private Permission(String s, int v, String s1, String s2) {
        super(s, v);
        this.permissionString = s1;
        this.headerName = s2;
    }

    public String getHeaderName() {
    }

    public static Permission parsePermission(String s) {
    }

    @Override
    public String toString() {
    }

    public static Permission valueOf(String s) {
    }

    public static Permission[] values() {
    }
}

