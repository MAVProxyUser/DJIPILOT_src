package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ExtraMaterialsDescription implements Serializable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ConflictResolution extends Enum {
        private static final ConflictResolution[] $VALUES;
        public static final enum ConflictResolution FAIL_FAST;
        public static final enum ConflictResolution OVERRIDDEN;
        public static final enum ConflictResolution OVERRIDE;

        static {
            ConflictResolution.FAIL_FAST = new ConflictResolution("FAIL_FAST", 0);
            ConflictResolution.OVERRIDE = new ConflictResolution("OVERRIDE", 1);
            ConflictResolution.OVERRIDDEN = new ConflictResolution("OVERRIDDEN", 2);
            ConflictResolution.$VALUES = new ConflictResolution[]{ConflictResolution.FAIL_FAST, ConflictResolution.OVERRIDE, ConflictResolution.OVERRIDDEN};
        }

        private ConflictResolution(String s, int v) {
        }

        public static ConflictResolution valueOf(String s) {
        }

        public static ConflictResolution[] values() {
        }
    }

    public static final ExtraMaterialsDescription NONE;
    private final Map extra;
    private final ConflictResolution resolve;

    static {
        ExtraMaterialsDescription.NONE = new ExtraMaterialsDescription(Collections.EMPTY_MAP);
    }

    public ExtraMaterialsDescription(Map map0) {
        this(map0, ConflictResolution.FAIL_FAST);
    }

    public ExtraMaterialsDescription(Map map0, ConflictResolution extraMaterialsDescription$ConflictResolution0) {
        if(map0 != null && extraMaterialsDescription$ConflictResolution0 != null) {
            this.extra = Collections.unmodifiableMap(new HashMap(map0));
            this.resolve = extraMaterialsDescription$ConflictResolution0;
            return;
        }
        throw new IllegalArgumentException();
    }

    public ConflictResolution getConflictResolution() {
    }

    public Map getMaterialDescription() {
    }

    public Map mergeInto(Map map0) {
    }

    class com.amazonaws.services.s3.model.ExtraMaterialsDescription.1 {
        static final int[] $SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution;

        static {
            com.amazonaws.services.s3.model.ExtraMaterialsDescription.1.$SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution = new int[ConflictResolution.values().length];
            try {
                com.amazonaws.services.s3.model.ExtraMaterialsDescription.1.$SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution[ConflictResolution.FAIL_FAST.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.services.s3.model.ExtraMaterialsDescription.1.$SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution[ConflictResolution.OVERRIDDEN.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amazonaws.services.s3.model.ExtraMaterialsDescription.1.$SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution[ConflictResolution.OVERRIDE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

