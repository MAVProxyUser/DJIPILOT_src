package com.dji.diagnostic.faq.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ModuleModel extends Enum {
    public static final enum ModuleModel APP;
    public static final enum ModuleModel AVIONICS;
    public static final enum ModuleModel BATTERY;
    public static final enum ModuleModel CAMERA;
    public static final enum ModuleModel CENTER_BOARD;
    public static final enum ModuleModel ESC;
    public static final enum ModuleModel FLYC;
    public static final enum ModuleModel GIMBAL;
    public static final enum ModuleModel GUIDE;
    public static final enum ModuleModel MAINTENANCE_RULE;
    public static final enum ModuleModel OTHER;
    public static final enum ModuleModel PERCEPTION;
    public static final enum ModuleModel RC;
    public static final enum ModuleModel RTK;
    public static final enum ModuleModel UNKNOWN;
    public static final enum ModuleModel VISION;
    private static final ModuleModel[] bXh;
    private String moduleId;
    private int moduleNameResId;

    static {
    }

    private ModuleModel(String s, int v, String s1, int v1) {
        super(s, v);
        this.moduleId = s1;
        this.moduleNameResId = v1;
    }

    public static ModuleModel find(String s) {
    }

    public String getModuleId() {
    }

    public String getModuleName() {
    }

    public static ModuleModel valueOf(String s) {
    }

    public static ModuleModel[] values() {
        return (ModuleModel[])ModuleModel.bXh.clone();
    }
}

