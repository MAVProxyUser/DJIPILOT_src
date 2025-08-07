package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Logger;

public final class Descriptors {
    public static final class Descriptor extends GenericDescriptor {
        private final Descriptor containingType;
        private final EnumDescriptor[] enumTypes;
        private final FieldDescriptor[] extensions;
        private final FieldDescriptor[] fields;
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private final Descriptor[] nestedTypes;
        private final OneofDescriptor[] oneofs;
        private DescriptorProto proto;

        private Descriptor(DescriptorProto descriptorProtos$DescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v) throws DescriptorValidationException {
        }

        Descriptor(DescriptorProto descriptorProtos$DescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
        }

        Descriptor(String s) throws DescriptorValidationException {
        }

        static void access$1000(Descriptor descriptors$Descriptor0, DescriptorProto descriptorProtos$DescriptorProto0) {
        }

        static void access$700(Descriptor descriptors$Descriptor0) throws DescriptorValidationException {
        }

        private void crossLink() throws DescriptorValidationException {
            Descriptor[] arr_descriptors$Descriptor = this.nestedTypes;
            for(int v1 = 0; v1 < arr_descriptors$Descriptor.length; ++v1) {
                arr_descriptors$Descriptor[v1].crossLink();
            }
            FieldDescriptor[] arr_descriptors$FieldDescriptor = this.fields;
            for(int v2 = 0; v2 < arr_descriptors$FieldDescriptor.length; ++v2) {
                arr_descriptors$FieldDescriptor[v2].crossLink();
            }
            FieldDescriptor[] arr_descriptors$FieldDescriptor1 = this.extensions;
            for(int v = 0; v < arr_descriptors$FieldDescriptor1.length; ++v) {
                arr_descriptors$FieldDescriptor1[v].crossLink();
            }
        }

        public EnumDescriptor findEnumTypeByName(String s) {
        }

        public FieldDescriptor findFieldByName(String s) {
        }

        public FieldDescriptor findFieldByNumber(int v) {
        }

        public Descriptor findNestedTypeByName(String s) {
        }

        public Descriptor getContainingType() {
        }

        public List getEnumTypes() {
        }

        public List getExtensions() {
        }

        public List getFields() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public int getIndex() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
        }

        public List getNestedTypes() {
        }

        public List getOneofs() {
        }

        public MessageOptions getOptions() {
        }

        public boolean isExtendable() {
        }

        public boolean isExtensionNumber(int v) {
        }

        public boolean isReservedName(String s) {
        }

        public boolean isReservedNumber(int v) {
        }

        private void setProto(DescriptorProto descriptorProtos$DescriptorProto0) {
            this.proto = descriptorProtos$DescriptorProto0;
            for(int v1 = 0; true; ++v1) {
                Descriptor[] arr_descriptors$Descriptor = this.nestedTypes;
                if(v1 >= arr_descriptors$Descriptor.length) {
                    break;
                }
                arr_descriptors$Descriptor[v1].setProto(descriptorProtos$DescriptorProto0.getNestedType(v1));
            }
            for(int v2 = 0; true; ++v2) {
                OneofDescriptor[] arr_descriptors$OneofDescriptor = this.oneofs;
                if(v2 >= arr_descriptors$OneofDescriptor.length) {
                    break;
                }
                OneofDescriptor.access$2000(arr_descriptors$OneofDescriptor[v2], descriptorProtos$DescriptorProto0.getOneofDecl(v2));
            }
            for(int v3 = 0; true; ++v3) {
                EnumDescriptor[] arr_descriptors$EnumDescriptor = this.enumTypes;
                if(v3 >= arr_descriptors$EnumDescriptor.length) {
                    break;
                }
                EnumDescriptor.access$1100(arr_descriptors$EnumDescriptor[v3], descriptorProtos$DescriptorProto0.getEnumType(v3));
            }
            for(int v4 = 0; true; ++v4) {
                FieldDescriptor[] arr_descriptors$FieldDescriptor = this.fields;
                if(v4 >= arr_descriptors$FieldDescriptor.length) {
                    break;
                }
                arr_descriptors$FieldDescriptor[v4].setProto(descriptorProtos$DescriptorProto0.getField(v4));
            }
            for(int v = 0; true; ++v) {
                FieldDescriptor[] arr_descriptors$FieldDescriptor1 = this.extensions;
                if(v >= arr_descriptors$FieldDescriptor1.length) {
                    return;
                }
                arr_descriptors$FieldDescriptor1[v].setProto(descriptorProtos$DescriptorProto0.getExtension(v));
            }
        }

        public DescriptorProto toProto() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }
    }

    static final class DescriptorPool {
        static final class DescriptorIntPair {
            private final GenericDescriptor descriptor;
            private final int number;

            DescriptorIntPair(GenericDescriptor descriptors$GenericDescriptor0, int v) {
                this.descriptor = descriptors$GenericDescriptor0;
                this.number = v;
            }

            @Override
            public boolean equals(Object object0) {
            }

            @Override
            public int hashCode() {
            }
        }

        static final class PackageDescriptor extends GenericDescriptor {
            private final FileDescriptor file;
            private final String fullName;
            private final String name;

            PackageDescriptor(String s, String s1, FileDescriptor descriptors$FileDescriptor0) {
            }

            @Override  // com.google.protobuf.Descriptors$GenericDescriptor
            public FileDescriptor getFile() {
            }

            @Override  // com.google.protobuf.Descriptors$GenericDescriptor
            public String getFullName() {
            }

            @Override  // com.google.protobuf.Descriptors$GenericDescriptor
            public String getName() {
                return this.name;
            }

            @Override  // com.google.protobuf.Descriptors$GenericDescriptor
            public Message toProto() {
            }
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        static final class SearchFilter extends Enum {
            private static final SearchFilter[] $VALUES;
            public static final enum SearchFilter AGGREGATES_ONLY;
            public static final enum SearchFilter ALL_SYMBOLS;
            public static final enum SearchFilter TYPES_ONLY;

            static {
            }

            private SearchFilter(String s, int v) {
            }

            public static SearchFilter valueOf(String s) {
            }

            public static SearchFilter[] values() {
            }
        }

        private boolean allowUnknownDependencies;
        private final Set dependencies;
        private final Map descriptorsByName;
        private final Map enumValuesByNumber;
        private final Map fieldsByNumber;

        DescriptorPool(FileDescriptor[] arr_descriptors$FileDescriptor, boolean z) {
        }

        static Map access$1500(DescriptorPool descriptors$DescriptorPool0) {
        }

        static Map access$2400(DescriptorPool descriptors$DescriptorPool0) {
        }

        void addEnumValueByNumber(EnumValueDescriptor descriptors$EnumValueDescriptor0) {
            DescriptorIntPair descriptors$DescriptorPool$DescriptorIntPair0 = new DescriptorIntPair(descriptors$EnumValueDescriptor0.getType(), descriptors$EnumValueDescriptor0.getNumber());
            EnumValueDescriptor descriptors$EnumValueDescriptor1 = (EnumValueDescriptor)this.enumValuesByNumber.put(descriptors$DescriptorPool$DescriptorIntPair0, descriptors$EnumValueDescriptor0);
            if(descriptors$EnumValueDescriptor1 != null) {
                this.enumValuesByNumber.put(descriptors$DescriptorPool$DescriptorIntPair0, descriptors$EnumValueDescriptor1);
            }
        }

        void addFieldByNumber(FieldDescriptor descriptors$FieldDescriptor0) throws DescriptorValidationException {
        }

        void addPackage(String s, FileDescriptor descriptors$FileDescriptor0) throws DescriptorValidationException {
        }

        void addSymbol(GenericDescriptor descriptors$GenericDescriptor0) throws DescriptorValidationException {
        }

        GenericDescriptor findSymbol(String s) {
        }

        GenericDescriptor findSymbol(String s, SearchFilter descriptors$DescriptorPool$SearchFilter0) {
        }

        private void importPublicDependencies(FileDescriptor descriptors$FileDescriptor0) {
        }

        boolean isAggregate(GenericDescriptor descriptors$GenericDescriptor0) {
        }

        boolean isType(GenericDescriptor descriptors$GenericDescriptor0) {
        }

        GenericDescriptor lookupSymbol(String s, GenericDescriptor descriptors$GenericDescriptor0, SearchFilter descriptors$DescriptorPool$SearchFilter0) throws DescriptorValidationException {
        }

        static void validateSymbolName(GenericDescriptor descriptors$GenericDescriptor0) throws DescriptorValidationException {
        }
    }

    public static class DescriptorValidationException extends Exception {
        private final String description;
        private final String name;
        private final Message proto;
        private static final long serialVersionUID;

        private DescriptorValidationException(FileDescriptor descriptors$FileDescriptor0, String s) {
        }

        DescriptorValidationException(FileDescriptor descriptors$FileDescriptor0, String s, com.google.protobuf.Descriptors.1 descriptors$10) {
        }

        private DescriptorValidationException(GenericDescriptor descriptors$GenericDescriptor0, String s) {
        }

        DescriptorValidationException(GenericDescriptor descriptors$GenericDescriptor0, String s, com.google.protobuf.Descriptors.1 descriptors$10) {
        }

        private DescriptorValidationException(GenericDescriptor descriptors$GenericDescriptor0, String s, Throwable throwable0) {
        }

        DescriptorValidationException(GenericDescriptor descriptors$GenericDescriptor0, String s, Throwable throwable0, com.google.protobuf.Descriptors.1 descriptors$10) {
        }

        public String getDescription() {
        }

        public Message getProblemProto() {
        }

        public String getProblemSymbolName() {
        }
    }

    public static final class EnumDescriptor extends GenericDescriptor implements EnumLiteMap {
        private final Descriptor containingType;
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private EnumDescriptorProto proto;
        private final WeakHashMap unknownValues;
        private EnumValueDescriptor[] values;

        private EnumDescriptor(EnumDescriptorProto descriptorProtos$EnumDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v) throws DescriptorValidationException {
            this.unknownValues = new WeakHashMap();
            this.index = v;
            this.proto = descriptorProtos$EnumDescriptorProto0;
            this.fullName = Descriptors.access$1600(descriptors$FileDescriptor0, descriptors$Descriptor0, descriptorProtos$EnumDescriptorProto0.getName());
            this.file = descriptors$FileDescriptor0;
            this.containingType = descriptors$Descriptor0;
            if(descriptorProtos$EnumDescriptorProto0.getValueCount() != 0) {
                this.values = new EnumValueDescriptor[descriptorProtos$EnumDescriptorProto0.getValueCount()];
                for(int v1 = 0; v1 < descriptorProtos$EnumDescriptorProto0.getValueCount(); ++v1) {
                    EnumValueDescriptor[] arr_descriptors$EnumValueDescriptor = this.values;
                    arr_descriptors$EnumValueDescriptor[v1] = new EnumValueDescriptor(descriptorProtos$EnumDescriptorProto0.getValue(v1), descriptors$FileDescriptor0, this, v1, null);
                }
                FileDescriptor.access$1400(descriptors$FileDescriptor0).addSymbol(this);
                return;
            }
            throw new DescriptorValidationException(this, "Enums must contain at least one value.", null);
        }

        EnumDescriptor(EnumDescriptorProto descriptorProtos$EnumDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
            this(descriptorProtos$EnumDescriptorProto0, descriptors$FileDescriptor0, descriptors$Descriptor0, v);
        }

        static void access$1100(EnumDescriptor descriptors$EnumDescriptor0, EnumDescriptorProto descriptorProtos$EnumDescriptorProto0) {
        }

        public EnumValueDescriptor findValueByName(String s) {
        }

        public EnumValueDescriptor findValueByNumber(int v) {
        }

        @Override  // com.google.protobuf.Internal$EnumLiteMap
        public EnumLite findValueByNumber(int v) {
            return this.findValueByNumber(v);
        }

        public EnumValueDescriptor findValueByNumberCreatingIfUnknown(int v) {
        }

        public Descriptor getContainingType() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public int getIndex() {
            return this.index;
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
        }

        public EnumOptions getOptions() {
        }

        int getUnknownEnumValueDescriptorCount() {
            return this.unknownValues.size();
        }

        public List getValues() {
            return Collections.unmodifiableList(Arrays.asList(this.values));
        }

        private void setProto(EnumDescriptorProto descriptorProtos$EnumDescriptorProto0) {
        }

        public EnumDescriptorProto toProto() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }
    }

    public static final class EnumValueDescriptor extends GenericDescriptor implements EnumLite {
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private EnumValueDescriptorProto proto;
        private final EnumDescriptor type;

        private EnumValueDescriptor(EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, EnumDescriptor descriptors$EnumDescriptor0, int v) throws DescriptorValidationException {
        }

        EnumValueDescriptor(EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, EnumDescriptor descriptors$EnumDescriptor0, int v, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
        }

        private EnumValueDescriptor(FileDescriptor descriptors$FileDescriptor0, EnumDescriptor descriptors$EnumDescriptor0, Integer integer0) {
        }

        EnumValueDescriptor(FileDescriptor descriptors$FileDescriptor0, EnumDescriptor descriptors$EnumDescriptor0, Integer integer0, com.google.protobuf.Descriptors.1 descriptors$10) {
        }

        static void access$2700(EnumValueDescriptor descriptors$EnumValueDescriptor0, EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto0) {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public int getIndex() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
        }

        @Override  // com.google.protobuf.Internal$EnumLite
        public int getNumber() {
        }

        public EnumValueOptions getOptions() {
        }

        public EnumDescriptor getType() {
        }

        private void setProto(EnumValueDescriptorProto descriptorProtos$EnumValueDescriptorProto0) {
            this.proto = descriptorProtos$EnumValueDescriptorProto0;
        }

        public EnumValueDescriptorProto toProto() {
            return this.proto;
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }

        @Override
        public String toString() {
        }
    }

    public static final class FieldDescriptor extends GenericDescriptor implements FieldDescriptorLite, Comparable {
        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class JavaType extends Enum {
            private static final JavaType[] $VALUES;
            public static final enum JavaType BOOLEAN;
            public static final enum JavaType BYTE_STRING;
            public static final enum JavaType DOUBLE;
            public static final enum JavaType ENUM;
            public static final enum JavaType FLOAT;
            public static final enum JavaType INT;
            public static final enum JavaType LONG;
            public static final enum JavaType MESSAGE;
            public static final enum JavaType STRING;
            private final Object defaultDefault;

            static {
                JavaType.INT = new JavaType("INT", 0, ((int)0));
                JavaType.LONG = new JavaType("LONG", 1, ((long)0L));
                JavaType.FLOAT = new JavaType("FLOAT", 2, ((float)0.0f));
                JavaType.DOUBLE = new JavaType("DOUBLE", 3, ((double)0.0));
                JavaType.BOOLEAN = new JavaType("BOOLEAN", 4, Boolean.valueOf(false));
                JavaType.STRING = new JavaType("STRING", 5, "");
                JavaType.BYTE_STRING = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
                JavaType.ENUM = new JavaType("ENUM", 7, null);
                JavaType.MESSAGE = new JavaType("MESSAGE", 8, null);
                JavaType.$VALUES = new JavaType[]{JavaType.INT, JavaType.LONG, JavaType.FLOAT, JavaType.DOUBLE, JavaType.BOOLEAN, JavaType.STRING, JavaType.BYTE_STRING, JavaType.ENUM, JavaType.MESSAGE};
            }

            private JavaType(String s, int v, Object object0) {
                super(s, v);
                this.defaultDefault = object0;
            }

            static Object access$2300(JavaType descriptors$FieldDescriptor$JavaType0) {
            }

            public static JavaType valueOf(String s) {
            }

            public static JavaType[] values() {
            }
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class Type extends Enum {
            private static final Type[] $VALUES;
            public static final enum Type BOOL;
            public static final enum Type BYTES;
            public static final enum Type DOUBLE;
            public static final enum Type ENUM;
            public static final enum Type FIXED32;
            public static final enum Type FIXED64;
            public static final enum Type FLOAT;
            public static final enum Type GROUP;
            public static final enum Type INT32;
            public static final enum Type INT64;
            public static final enum Type MESSAGE;
            public static final enum Type SFIXED32;
            public static final enum Type SFIXED64;
            public static final enum Type SINT32;
            public static final enum Type SINT64;
            public static final enum Type STRING;
            public static final enum Type UINT32;
            public static final enum Type UINT64;
            private JavaType javaType;

            static {
                Type.DOUBLE = new Type("DOUBLE", 0, JavaType.DOUBLE);
                Type.FLOAT = new Type("FLOAT", 1, JavaType.FLOAT);
                Type.INT64 = new Type("INT64", 2, JavaType.LONG);
                Type.UINT64 = new Type("UINT64", 3, JavaType.LONG);
                Type.INT32 = new Type("INT32", 4, JavaType.INT);
                Type.FIXED64 = new Type("FIXED64", 5, JavaType.LONG);
                Type.FIXED32 = new Type("FIXED32", 6, JavaType.INT);
                Type.BOOL = new Type("BOOL", 7, JavaType.BOOLEAN);
                Type.STRING = new Type("STRING", 8, JavaType.STRING);
                Type.GROUP = new Type("GROUP", 9, JavaType.MESSAGE);
                Type.MESSAGE = new Type("MESSAGE", 10, JavaType.MESSAGE);
                Type.BYTES = new Type("BYTES", 11, JavaType.BYTE_STRING);
                Type.UINT32 = new Type("UINT32", 12, JavaType.INT);
                Type.ENUM = new Type("ENUM", 13, JavaType.ENUM);
                Type.SFIXED32 = new Type("SFIXED32", 14, JavaType.INT);
                Type.SFIXED64 = new Type("SFIXED64", 15, JavaType.LONG);
                Type.SINT32 = new Type("SINT32", 16, JavaType.INT);
                Type.SINT64 = new Type("SINT64", 17, JavaType.LONG);
                Type.$VALUES = new Type[]{Type.DOUBLE, Type.FLOAT, Type.INT64, Type.UINT64, Type.INT32, Type.FIXED64, Type.FIXED32, Type.BOOL, Type.STRING, Type.GROUP, Type.MESSAGE, Type.BYTES, Type.UINT32, Type.ENUM, Type.SFIXED32, Type.SFIXED64, Type.SINT32, Type.SINT64};
            }

            private Type(String s, int v, JavaType descriptors$FieldDescriptor$JavaType0) {
                super(s, v);
                this.javaType = descriptors$FieldDescriptor$JavaType0;
            }

            public JavaType getJavaType() {
            }

            public com.google.protobuf.DescriptorProtos.FieldDescriptorProto.Type toProto() {
            }

            public static Type valueOf(com.google.protobuf.DescriptorProtos.FieldDescriptorProto.Type descriptorProtos$FieldDescriptorProto$Type0) {
                return Type.values()[descriptorProtos$FieldDescriptorProto$Type0.getNumber() - 1];
            }

            public static Type valueOf(String s) {
            }

            public static Type[] values() {
            }
        }

        private OneofDescriptor containingOneof;
        private Descriptor containingType;
        private Object defaultValue;
        private EnumDescriptor enumType;
        private final Descriptor extensionScope;
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private final String jsonName;
        private Descriptor messageType;
        private FieldDescriptorProto proto;
        private static final FieldType[] table;
        private Type type;

        static {
        }

        private FieldDescriptor(FieldDescriptorProto descriptorProtos$FieldDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v, boolean z) throws DescriptorValidationException {
        }

        FieldDescriptor(FieldDescriptorProto descriptorProtos$FieldDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v, boolean z, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
        }

        public int compareTo(FieldDescriptor descriptors$FieldDescriptor0) {
        }

        @Override
        public int compareTo(Object object0) {
        }

        private void crossLink() throws DescriptorValidationException {
            if(this.proto.hasExtendee()) {
                GenericDescriptor descriptors$GenericDescriptor0 = FileDescriptor.access$1400(this.file).lookupSymbol(this.proto.getExtendee(), this, SearchFilter.TYPES_ONLY);
                if(!(descriptors$GenericDescriptor0 instanceof Descriptor)) {
                    throw new DescriptorValidationException(this, '\"' + this.proto.getExtendee() + "\" is not a message type.", null);
                }
                this.containingType = (Descriptor)descriptors$GenericDescriptor0;
                if(!this.getContainingType().isExtensionNumber(this.getNumber())) {
                    throw new DescriptorValidationException(this, '\"' + this.getContainingType().getFullName() + "\" does not declare " + this.getNumber() + " as an extension number.", null);
                }
            }
            if(this.proto.hasTypeName()) {
                GenericDescriptor descriptors$GenericDescriptor1 = FileDescriptor.access$1400(this.file).lookupSymbol(this.proto.getTypeName(), this, SearchFilter.TYPES_ONLY);
                if(!this.proto.hasType()) {
                    if((descriptors$GenericDescriptor1 instanceof Descriptor)) {
                        this.type = Type.MESSAGE;
                        goto label_17;
                    }
                    if((descriptors$GenericDescriptor1 instanceof EnumDescriptor)) {
                        this.type = Type.ENUM;
                        goto label_17;
                    }
                    throw new DescriptorValidationException(this, '\"' + this.proto.getTypeName() + "\" is not a type.", null);
                }
            label_17:
                if(this.getJavaType() == JavaType.MESSAGE) {
                    if((descriptors$GenericDescriptor1 instanceof Descriptor)) {
                        this.messageType = (Descriptor)descriptors$GenericDescriptor1;
                        if(!this.proto.hasDefaultValue()) {
                            goto label_30;
                        }
                        throw new DescriptorValidationException(this, "Messages can\'t have default values.", null);
                    }
                    throw new DescriptorValidationException(this, '\"' + this.proto.getTypeName() + "\" is not a message type.", null);
                }
                if(this.getJavaType() == JavaType.ENUM) {
                    if((descriptors$GenericDescriptor1 instanceof EnumDescriptor)) {
                        this.enumType = (EnumDescriptor)descriptors$GenericDescriptor1;
                        goto label_30;
                    }
                    throw new DescriptorValidationException(this, '\"' + this.proto.getTypeName() + "\" is not an enum type.", null);
                }
                throw new DescriptorValidationException(this, "Field with primitive type has type_name.", null);
            }
            if(this.getJavaType() != JavaType.MESSAGE && this.getJavaType() != JavaType.ENUM) {
            label_30:
                if((this.proto.getOptions().getPacked()) && !this.isPackable()) {
                    throw new DescriptorValidationException(this, "[packed = true] can only be specified for repeated primitive fields.", null);
                }
                if(this.proto.hasDefaultValue()) {
                    if(!this.isRepeated()) {
                        try {
                            int v = com.google.protobuf.Descriptors.1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[this.getType().ordinal()];
                            switch(v) {
                                case 1: 
                                case 2: 
                                case 3: {
                                    this.defaultValue = TextFormat.parseInt32(this.proto.getDefaultValue());
                                    break;
                                }
                                case 4: 
                                case 5: {
                                    this.defaultValue = TextFormat.parseUInt32(this.proto.getDefaultValue());
                                    break;
                                }
                                case 6: 
                                case 7: 
                                case 8: {
                                    this.defaultValue = TextFormat.parseInt64(this.proto.getDefaultValue());
                                    break;
                                }
                                case 9: 
                                case 10: {
                                    this.defaultValue = TextFormat.parseUInt64(this.proto.getDefaultValue());
                                    break;
                                }
                                case 11: {
                                    goto label_45;
                                }
                                case 12: {
                                    goto label_56;
                                }
                                case 13: {
                                    this.defaultValue = Boolean.valueOf(this.proto.getDefaultValue());
                                    break;
                                }
                                case 14: {
                                    this.defaultValue = this.proto.getDefaultValue();
                                    break;
                                }
                                case 15: {
                                    this.defaultValue = TextFormat.unescapeBytes(this.proto.getDefaultValue());
                                    break;
                                }
                                case 16: {
                                    goto label_76;
                                }
                                case 17: 
                                case 18: {
                                    throw new DescriptorValidationException(this, "Message type had default value.", null);
                                }
                            }
                            goto label_93;
                        label_45:
                            if(this.proto.getDefaultValue().equals("inf")) {
                                this.defaultValue = (float)Infinityf;
                            }
                            else if(this.proto.getDefaultValue().equals("-inf")) {
                                this.defaultValue = (float)-Infinityf;
                            }
                            else if(this.proto.getDefaultValue().equals("nan")) {
                                this.defaultValue = (float)NaNf;
                            }
                            else {
                                this.defaultValue = Float.valueOf(this.proto.getDefaultValue());
                                goto label_93;
                            label_56:
                                if(this.proto.getDefaultValue().equals("inf")) {
                                    this.defaultValue = (double)Infinity;
                                }
                                else if(this.proto.getDefaultValue().equals("-inf")) {
                                    this.defaultValue = (double)-Infinity;
                                }
                                else if(this.proto.getDefaultValue().equals("nan")) {
                                    this.defaultValue = (double)NaN;
                                }
                                else {
                                    this.defaultValue = Double.valueOf(this.proto.getDefaultValue());
                                    goto label_93;
                                    try {
                                        this.defaultValue = TextFormat.unescapeBytes(this.proto.getDefaultValue());
                                        goto label_93;
                                    }
                                    catch(InvalidEscapeSequenceException textFormat$InvalidEscapeSequenceException0) {
                                        throw new DescriptorValidationException(this, "Couldn\'t parse default value: " + textFormat$InvalidEscapeSequenceException0.getMessage(), textFormat$InvalidEscapeSequenceException0, null);
                                    }
                                label_76:
                                    this.defaultValue = this.enumType.findValueByName(this.proto.getDefaultValue());
                                    if(this.defaultValue != null) {
                                        goto label_93;
                                    }
                                    throw new DescriptorValidationException(this, "Unknown enum default value: \"" + this.proto.getDefaultValue() + '\"', null);
                                }
                            }
                            goto label_93;
                        }
                        catch(NumberFormatException numberFormatException0) {
                            throw new DescriptorValidationException(this, "Could not parse default value: \"" + this.proto.getDefaultValue() + '\"', numberFormatException0, null);
                        }
                    }
                    throw new DescriptorValidationException(this, "Repeated fields cannot have default values.", null);
                }
                if(this.isRepeated()) {
                    this.defaultValue = Collections.emptyList();
                }
                else {
                    switch(com.google.protobuf.Descriptors.1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[this.getJavaType().ordinal()]) {
                        case 1: {
                            this.defaultValue = this.enumType.getValues().get(0);
                            break;
                        }
                        case 2: {
                            this.defaultValue = null;
                            break;
                        }
                        default: {
                            this.defaultValue = JavaType.access$2300(this.getJavaType());
                        }
                    }
                }
            label_93:
                if(!this.isExtension()) {
                    FileDescriptor.access$1400(this.file).addFieldByNumber(this);
                }
                if(this.containingType != null && (this.containingType.getOptions().getMessageSetWireFormat())) {
                    if(this.isExtension()) {
                        if((this.isOptional()) && this.getType() == Type.MESSAGE) {
                            return;
                        }
                        throw new DescriptorValidationException(this, "Extensions of MessageSets must be optional messages.", null);
                    }
                    throw new DescriptorValidationException(this, "MessageSets cannot have fields, only extensions.", null);
                }
                return;
            }
            throw new DescriptorValidationException(this, "Field with message or enum type missing type_name.", null);
        }

        private static String fieldNameToJsonName(String s) {
        }

        public OneofDescriptor getContainingOneof() {
        }

        public Descriptor getContainingType() {
            return this.containingType;
        }

        public Object getDefaultValue() {
        }

        public EnumDescriptor getEnumType() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public EnumLiteMap getEnumType() {
        }

        public Descriptor getExtensionScope() {
            if(this.isExtension()) {
                return this.extensionScope;
            }
            throw new UnsupportedOperationException(String.format("This field is not an extension. (%s)", this.fullName));
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public int getIndex() {
        }

        public JavaType getJavaType() {
        }

        public String getJsonName() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public com.google.protobuf.WireFormat.JavaType getLiteJavaType() {
            return this.getLiteType().getJavaType();
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public FieldType getLiteType() {
        }

        public Descriptor getMessageType() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public int getNumber() {
        }

        public FieldOptions getOptions() {
        }

        public Type getType() {
            return this.type;
        }

        public boolean hasDefaultValue() {
            return this.proto.hasDefaultValue();
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public Builder internalMergeFrom(Builder messageLite$Builder0, MessageLite messageLite0) {
        }

        public boolean isExtension() {
        }

        public boolean isMapField() {
        }

        public boolean isOptional() {
        }

        public boolean isPackable() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public boolean isPacked() {
        }

        @Override  // com.google.protobuf.FieldSet$FieldDescriptorLite
        public boolean isRepeated() {
        }

        public boolean isRequired() {
            return this.proto.getLabel() == Label.LABEL_REQUIRED;
        }

        public boolean needsUtf8Check() {
        }

        private void setProto(FieldDescriptorProto descriptorProtos$FieldDescriptorProto0) {
        }

        public FieldDescriptorProto toProto() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }

        @Override
        public String toString() {
            return this.getFullName();
        }
    }

    public static final class FileDescriptor extends GenericDescriptor {
        public interface InternalDescriptorAssigner {
            ExtensionRegistry assignDescriptors(FileDescriptor arg1);
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class Syntax extends Enum {
            private static final Syntax[] $VALUES;
            public static final enum Syntax PROTO2;
            public static final enum Syntax PROTO3;
            public static final enum Syntax UNKNOWN;
            private final String name;

            static {
            }

            private Syntax(String s, int v, String s1) {
            }

            static String access$000(Syntax descriptors$FileDescriptor$Syntax0) {
            }

            public static Syntax valueOf(String s) {
            }

            public static Syntax[] values() {
                return (Syntax[])Syntax.$VALUES.clone();
            }
        }

        private final FileDescriptor[] dependencies;
        private final EnumDescriptor[] enumTypes;
        private final FieldDescriptor[] extensions;
        private final Descriptor[] messageTypes;
        private final DescriptorPool pool;
        private FileDescriptorProto proto;
        private final FileDescriptor[] publicDependencies;
        private final ServiceDescriptor[] services;

        private FileDescriptor(FileDescriptorProto descriptorProtos$FileDescriptorProto0, FileDescriptor[] arr_descriptors$FileDescriptor, DescriptorPool descriptors$DescriptorPool0, boolean z) throws DescriptorValidationException {
        }

        FileDescriptor(String s, Descriptor descriptors$Descriptor0) throws DescriptorValidationException {
            this.pool = new DescriptorPool(new FileDescriptor[0], true);
            this.proto = FileDescriptorProto.newBuilder().setName(descriptors$Descriptor0.getFullName() + ".placeholder.proto").setPackage(s).addMessageType(descriptors$Descriptor0.toProto()).build();
            this.dependencies = new FileDescriptor[0];
            this.publicDependencies = new FileDescriptor[0];
            this.messageTypes = new Descriptor[]{descriptors$Descriptor0};
            this.enumTypes = new EnumDescriptor[0];
            this.services = new ServiceDescriptor[0];
            this.extensions = new FieldDescriptor[0];
            this.pool.addPackage(s, this);
            this.pool.addSymbol(descriptors$Descriptor0);
        }

        static DescriptorPool access$1400(FileDescriptor descriptors$FileDescriptor0) {
        }

        public static FileDescriptor buildFrom(FileDescriptorProto descriptorProtos$FileDescriptorProto0, FileDescriptor[] arr_descriptors$FileDescriptor) throws DescriptorValidationException {
        }

        public static FileDescriptor buildFrom(FileDescriptorProto descriptorProtos$FileDescriptorProto0, FileDescriptor[] arr_descriptors$FileDescriptor, boolean z) throws DescriptorValidationException {
            FileDescriptor descriptors$FileDescriptor0 = new FileDescriptor(descriptorProtos$FileDescriptorProto0, arr_descriptors$FileDescriptor, new DescriptorPool(arr_descriptors$FileDescriptor, z), z);
            descriptors$FileDescriptor0.crossLink();
            return descriptors$FileDescriptor0;
        }

        private void crossLink() throws DescriptorValidationException {
        }

        private static FileDescriptor[] findDescriptors(Class class0, String[] arr_s, String[] arr_s1) {
        }

        public EnumDescriptor findEnumTypeByName(String s) {
        }

        public FieldDescriptor findExtensionByName(String s) {
            if(s.indexOf(46) != -1) {
                return null;
            }
            String s1 = this.getPackage();
            if(!s1.isEmpty()) {
                s = s1 + '.' + s;
            }
            GenericDescriptor descriptors$GenericDescriptor0 = this.pool.findSymbol(s);
            return descriptors$GenericDescriptor0 == null || !(descriptors$GenericDescriptor0 instanceof FieldDescriptor) || descriptors$GenericDescriptor0.getFile() != this ? null : ((FieldDescriptor)descriptors$GenericDescriptor0);
        }

        public Descriptor findMessageTypeByName(String s) {
        }

        public ServiceDescriptor findServiceByName(String s) {
        }

        public List getDependencies() {
        }

        public List getEnumTypes() {
        }

        public List getExtensions() {
            return Collections.unmodifiableList(Arrays.asList(this.extensions));
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public List getMessageTypes() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
        }

        public FileOptions getOptions() {
        }

        public String getPackage() {
        }

        public List getPublicDependencies() {
        }

        public List getServices() {
        }

        public Syntax getSyntax() {
            return Syntax.access$000(Syntax.PROTO3).equals(this.proto.getSyntax()) ? Syntax.PROTO3 : Syntax.PROTO2;
        }

        public static FileDescriptor internalBuildGeneratedFileFrom(String[] arr_s, Class class0, String[] arr_s1, String[] arr_s2) {
            return FileDescriptor.internalBuildGeneratedFileFrom(arr_s, FileDescriptor.findDescriptors(class0, arr_s1, arr_s2));
        }

        public static FileDescriptor internalBuildGeneratedFileFrom(String[] arr_s, FileDescriptor[] arr_descriptors$FileDescriptor) {
        }

        public static void internalBuildGeneratedFileFrom(String[] arr_s, Class class0, String[] arr_s1, String[] arr_s2, InternalDescriptorAssigner descriptors$FileDescriptor$InternalDescriptorAssigner0) {
        }

        public static void internalBuildGeneratedFileFrom(String[] arr_s, FileDescriptor[] arr_descriptors$FileDescriptor, InternalDescriptorAssigner descriptors$FileDescriptor$InternalDescriptorAssigner0) {
        }

        public static void internalUpdateFileDescriptor(FileDescriptor descriptors$FileDescriptor0, ExtensionRegistry extensionRegistry0) {
        }

        private static byte[] latin1Cat(String[] arr_s) {
        }

        private void setProto(FileDescriptorProto descriptorProtos$FileDescriptorProto0) {
            this.proto = descriptorProtos$FileDescriptorProto0;
            for(int v1 = 0; true; ++v1) {
                Descriptor[] arr_descriptors$Descriptor = this.messageTypes;
                if(v1 >= arr_descriptors$Descriptor.length) {
                    break;
                }
                Descriptor.access$1000(arr_descriptors$Descriptor[v1], descriptorProtos$FileDescriptorProto0.getMessageType(v1));
            }
            for(int v2 = 0; true; ++v2) {
                EnumDescriptor[] arr_descriptors$EnumDescriptor = this.enumTypes;
                if(v2 >= arr_descriptors$EnumDescriptor.length) {
                    break;
                }
                EnumDescriptor.access$1100(arr_descriptors$EnumDescriptor[v2], descriptorProtos$FileDescriptorProto0.getEnumType(v2));
            }
            for(int v3 = 0; true; ++v3) {
                ServiceDescriptor[] arr_descriptors$ServiceDescriptor = this.services;
                if(v3 >= arr_descriptors$ServiceDescriptor.length) {
                    break;
                }
                ServiceDescriptor.access$1200(arr_descriptors$ServiceDescriptor[v3], descriptorProtos$FileDescriptorProto0.getService(v3));
            }
            for(int v = 0; true; ++v) {
                FieldDescriptor[] arr_descriptors$FieldDescriptor = this.extensions;
                if(v >= arr_descriptors$FieldDescriptor.length) {
                    return;
                }
                arr_descriptors$FieldDescriptor[v].setProto(descriptorProtos$FileDescriptorProto0.getExtension(v));
            }
        }

        boolean supportsUnknownEnumValue() {
        }

        public FileDescriptorProto toProto() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }
    }

    public static abstract class GenericDescriptor {
        public abstract FileDescriptor getFile();

        public abstract String getFullName();

        public abstract String getName();

        public abstract Message toProto();
    }

    public static final class MethodDescriptor extends GenericDescriptor {
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private Descriptor inputType;
        private Descriptor outputType;
        private MethodDescriptorProto proto;
        private final ServiceDescriptor service;

        private MethodDescriptor(MethodDescriptorProto descriptorProtos$MethodDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, ServiceDescriptor descriptors$ServiceDescriptor0, int v) throws DescriptorValidationException {
        }

        MethodDescriptor(MethodDescriptorProto descriptorProtos$MethodDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, ServiceDescriptor descriptors$ServiceDescriptor0, int v, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
        }

        static void access$2900(MethodDescriptor descriptors$MethodDescriptor0) throws DescriptorValidationException {
        }

        static void access$3000(MethodDescriptor descriptors$MethodDescriptor0, MethodDescriptorProto descriptorProtos$MethodDescriptorProto0) {
        }

        private void crossLink() throws DescriptorValidationException {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public int getIndex() {
        }

        public Descriptor getInputType() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
        }

        public MethodOptions getOptions() {
            return this.proto.getOptions();
        }

        public Descriptor getOutputType() {
        }

        public ServiceDescriptor getService() {
        }

        private void setProto(MethodDescriptorProto descriptorProtos$MethodDescriptorProto0) {
            this.proto = descriptorProtos$MethodDescriptorProto0;
        }

        public MethodDescriptorProto toProto() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }
    }

    public static final class OneofDescriptor {
        private Descriptor containingType;
        private int fieldCount;
        private FieldDescriptor[] fields;
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private OneofDescriptorProto proto;

        private OneofDescriptor(OneofDescriptorProto descriptorProtos$OneofDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v) throws DescriptorValidationException {
        }

        OneofDescriptor(OneofDescriptorProto descriptorProtos$OneofDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, int v, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
        }

        static FieldDescriptor[] access$1800(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        static FieldDescriptor[] access$1802(OneofDescriptor descriptors$OneofDescriptor0, FieldDescriptor[] arr_descriptors$FieldDescriptor) {
        }

        static int access$1902(OneofDescriptor descriptors$OneofDescriptor0, int v) {
        }

        static int access$1908(OneofDescriptor descriptors$OneofDescriptor0) {
        }

        static void access$2000(OneofDescriptor descriptors$OneofDescriptor0, OneofDescriptorProto descriptorProtos$OneofDescriptorProto0) {
            descriptors$OneofDescriptor0.setProto(descriptorProtos$OneofDescriptorProto0);
        }

        public Descriptor getContainingType() {
        }

        public FieldDescriptor getField(int v) {
        }

        public int getFieldCount() {
        }

        public List getFields() {
            return Collections.unmodifiableList(Arrays.asList(this.fields));
        }

        public FileDescriptor getFile() {
            return this.file;
        }

        public String getFullName() {
        }

        public int getIndex() {
        }

        public String getName() {
            return this.proto.getName();
        }

        public OneofOptions getOptions() {
        }

        private void setProto(OneofDescriptorProto descriptorProtos$OneofDescriptorProto0) {
        }
    }

    public static final class ServiceDescriptor extends GenericDescriptor {
        private final FileDescriptor file;
        private final String fullName;
        private final int index;
        private MethodDescriptor[] methods;
        private ServiceDescriptorProto proto;

        private ServiceDescriptor(ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, int v) throws DescriptorValidationException {
        }

        ServiceDescriptor(ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto0, FileDescriptor descriptors$FileDescriptor0, int v, com.google.protobuf.Descriptors.1 descriptors$10) throws DescriptorValidationException {
        }

        static void access$1200(ServiceDescriptor descriptors$ServiceDescriptor0, ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto0) {
        }

        static void access$800(ServiceDescriptor descriptors$ServiceDescriptor0) throws DescriptorValidationException {
        }

        private void crossLink() throws DescriptorValidationException {
        }

        public MethodDescriptor findMethodByName(String s) {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public FileDescriptor getFile() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getFullName() {
        }

        public int getIndex() {
        }

        public List getMethods() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public String getName() {
            return this.proto.getName();
        }

        public ServiceOptions getOptions() {
        }

        private void setProto(ServiceDescriptorProto descriptorProtos$ServiceDescriptorProto0) {
        }

        public ServiceDescriptorProto toProto() {
        }

        @Override  // com.google.protobuf.Descriptors$GenericDescriptor
        public Message toProto() {
        }
    }

    private static final Logger logger;

    static {
    }

    static Logger access$100() {
    }

    static String access$1600(FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, String s) {
    }

    private static String computeFullName(FileDescriptor descriptors$FileDescriptor0, Descriptor descriptors$Descriptor0, String s) {
    }

    class com.google.protobuf.Descriptors.1 {
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType;
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
        }
    }

}

