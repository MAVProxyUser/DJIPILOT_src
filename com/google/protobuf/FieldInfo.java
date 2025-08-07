package com.google.protobuf;

import java.lang.reflect.Field;

final class FieldInfo implements Comparable {
    public static final class Builder {
        private Field cachedSizeField;
        private boolean enforceUtf8;
        private EnumVerifier enumVerifier;
        private Field field;
        private int fieldNumber;
        private Object mapDefaultEntry;
        private OneofInfo oneof;
        private Class oneofStoredType;
        private Field presenceField;
        private int presenceMask;
        private boolean required;
        private FieldType type;

        private Builder() {
        }

        Builder(com.google.protobuf.FieldInfo.1 fieldInfo$10) {
        }

        public FieldInfo build() {
        }

        public Builder withCachedSizeField(Field field0) {
        }

        public Builder withEnforceUtf8(boolean z) {
        }

        public Builder withEnumVerifier(EnumVerifier internal$EnumVerifier0) {
        }

        public Builder withField(Field field0) {
        }

        public Builder withFieldNumber(int v) {
            this.fieldNumber = v;
            return this;
        }

        public Builder withMapDefaultEntry(Object object0) {
        }

        public Builder withOneof(OneofInfo oneofInfo0, Class class0) {
        }

        public Builder withPresence(Field field0, int v) {
            this.presenceField = (Field)Internal.checkNotNull(field0, "presenceField");
            this.presenceMask = v;
            return this;
        }

        public Builder withRequired(boolean z) {
            this.required = z;
            return this;
        }

        public Builder withType(FieldType fieldType0) {
        }
    }

    private final Field cachedSizeField;
    private final boolean enforceUtf8;
    private final EnumVerifier enumVerifier;
    private final Field field;
    private final int fieldNumber;
    private final Object mapDefaultEntry;
    private final Class messageClass;
    private final OneofInfo oneof;
    private final Class oneofStoredType;
    private final Field presenceField;
    private final int presenceMask;
    private final boolean required;
    private final FieldType type;

    private FieldInfo(Field field0, int v, FieldType fieldType0, Class class0, Field field1, int v1, boolean z, boolean z1, OneofInfo oneofInfo0, Class class1, Object object0, EnumVerifier internal$EnumVerifier0, Field field2) {
    }

    private static void checkFieldNumber(int v) {
    }

    public int compareTo(FieldInfo fieldInfo0) {
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((FieldInfo)object0));
    }

    public static FieldInfo forField(Field field0, int v, FieldType fieldType0, boolean z) {
    }

    public static FieldInfo forFieldWithEnumVerifier(Field field0, int v, FieldType fieldType0, EnumVerifier internal$EnumVerifier0) {
        FieldInfo.checkFieldNumber(v);
        Internal.checkNotNull(field0, "field");
        return new FieldInfo(field0, v, fieldType0, null, null, 0, false, false, null, null, null, internal$EnumVerifier0, null);
    }

    public static FieldInfo forMapField(Field field0, int v, Object object0, EnumVerifier internal$EnumVerifier0) {
    }

    public static FieldInfo forOneofMemberField(int v, FieldType fieldType0, OneofInfo oneofInfo0, Class class0, boolean z, EnumVerifier internal$EnumVerifier0) {
    }

    public static FieldInfo forPackedField(Field field0, int v, FieldType fieldType0, Field field1) {
        FieldInfo.checkFieldNumber(v);
        Internal.checkNotNull(field0, "field");
        Internal.checkNotNull(fieldType0, "fieldType");
        if(fieldType0 != FieldType.MESSAGE_LIST && fieldType0 != FieldType.GROUP_LIST) {
            return new FieldInfo(field0, v, fieldType0, null, null, 0, false, false, null, null, null, null, field1);
        }
        throw new IllegalStateException("Shouldn\'t be called for repeated message fields.");
    }

    public static FieldInfo forPackedFieldWithEnumVerifier(Field field0, int v, FieldType fieldType0, EnumVerifier internal$EnumVerifier0, Field field1) {
        FieldInfo.checkFieldNumber(v);
        Internal.checkNotNull(field0, "field");
        return new FieldInfo(field0, v, fieldType0, null, null, 0, false, false, null, null, null, internal$EnumVerifier0, field1);
    }

    public static FieldInfo forProto2OptionalField(Field field0, int v, FieldType fieldType0, Field field1, int v1, boolean z, EnumVerifier internal$EnumVerifier0) {
    }

    public static FieldInfo forProto2RequiredField(Field field0, int v, FieldType fieldType0, Field field1, int v1, boolean z, EnumVerifier internal$EnumVerifier0) {
    }

    public static FieldInfo forRepeatedMessageField(Field field0, int v, FieldType fieldType0, Class class0) {
    }

    public Field getCachedSizeField() {
        return this.cachedSizeField;
    }

    public EnumVerifier getEnumVerifier() {
    }

    public Field getField() {
    }

    public int getFieldNumber() {
        return this.fieldNumber;
    }

    public Class getListElementType() {
    }

    public Object getMapDefaultEntry() {
    }

    public Class getMessageFieldClass() {
        switch(com.google.protobuf.FieldInfo.1.$SwitchMap$com$google$protobuf$FieldType[this.type.ordinal()]) {
            case 1: 
            case 2: {
                return this.field == null ? this.oneofStoredType : this.field.getType();
            }
            case 3: 
            case 4: {
                return this.messageClass;
            }
            default: {
                return null;
            }
        }
    }

    public OneofInfo getOneof() {
        return this.oneof;
    }

    public Class getOneofStoredType() {
    }

    public Field getPresenceField() {
    }

    public int getPresenceMask() {
    }

    public FieldType getType() {
        return this.type;
    }

    public boolean isEnforceUtf8() {
    }

    private static boolean isExactlyOneBitSet(int v) {
    }

    public boolean isRequired() {
        return this.required;
    }

    public static Builder newBuilder() {
    }

    class com.google.protobuf.FieldInfo.1 {
        static final int[] $SwitchMap$com$google$protobuf$FieldType;

        static {
        }
    }

}

