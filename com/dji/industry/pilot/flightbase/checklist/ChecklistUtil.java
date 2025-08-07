package com.dji.industry.pilot.flightbase.checklist;

import android.widget.TextView;
import dji.internal.logics.Message;

public class ChecklistUtil {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type DEFAULT;
        public static final enum Type ERROR;
        public static final enum Type NORMAL;
        public static final enum Type WARNING;
        private static final Type[] dtc;

        static {
            Type.DEFAULT = new Type("DEFAULT", 0);
            Type.NORMAL = new Type("NORMAL", 1);
            Type.WARNING = new Type("WARNING", 2);
            Type.ERROR = new Type("ERROR", 3);
            Type.dtc = new Type[]{Type.DEFAULT, Type.NORMAL, Type.WARNING, Type.ERROR};
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type checklistUtil$Type0) {
        switch(com.dji.industry.pilot.flightbase.checklist.ChecklistUtil.1.dta[checklistUtil$Type0.ordinal()]) {
            case 1: {
                return 0x7F111565;  // string:normal "Normal"
            }
            case 2: {
                return 0x7F1102B6;  // string:checklist_manual_caution_status "Warning"
            }
            case 3: {
                return 0x7F110028;  // string:abnormal "Abnormal"
            }
            default: {
                return 0x7F111566;  // string:not_a_num "N/A"
            }
        }
    }

    public static Type Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.logics.Message.Type message$Type0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, Type checklistUtil$Type0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, String s, Type checklistUtil$Type0) {
    }

    public static Type mQ(int v) {
        switch(v) {
            case 2: {
                return Type.WARNING;
            }
            case 3: 
            case 4: {
                return Type.ERROR;
            }
            default: {
                return Type.NORMAL;
            }
        }
    }

    public static Message mR(int v) {
    }

    class com.dji.industry.pilot.flightbase.checklist.ChecklistUtil.1 {
        static final int[] dta;
        static final int[] dtb;

        static {
        }
    }

}

