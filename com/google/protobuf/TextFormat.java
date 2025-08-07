package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TextFormat {
    public static class InvalidEscapeSequenceException extends IOException {
        private static final long serialVersionUID;

        InvalidEscapeSequenceException(String s) {
        }
    }

    public static class ParseException extends IOException {
        private final int column;
        private final int line;
        private static final long serialVersionUID;

        public ParseException(int v, int v1, String s) {
        }

        public ParseException(String s) {
        }

        public int getColumn() {
        }

        public int getLine() {
        }
    }

    public static class Parser {
        public static class Builder {
            private boolean allowUnknownEnumValues;
            private boolean allowUnknownExtensions;
            private boolean allowUnknownFields;
            private com.google.protobuf.TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
            private SingularOverwritePolicy singularOverwritePolicy;

            public Parser build() {
                return new Parser(this.allowUnknownFields, this.allowUnknownEnumValues, this.allowUnknownExtensions, this.singularOverwritePolicy, this.parseInfoTreeBuilder, null);
            }

            public Builder setAllowUnknownExtensions(boolean z) {
            }

            public Builder setAllowUnknownFields(boolean z) {
            }

            public Builder setParseInfoTreeBuilder(com.google.protobuf.TextFormatParseInfoTree.Builder textFormatParseInfoTree$Builder0) {
            }

            public Builder setSingularOverwritePolicy(SingularOverwritePolicy textFormat$Parser$SingularOverwritePolicy0) {
                this.singularOverwritePolicy = textFormat$Parser$SingularOverwritePolicy0;
                return this;
            }
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        public static final class SingularOverwritePolicy extends Enum {
            private static final SingularOverwritePolicy[] $VALUES;
            public static final enum SingularOverwritePolicy ALLOW_SINGULAR_OVERWRITES;
            public static final enum SingularOverwritePolicy FORBID_SINGULAR_OVERWRITES;

            static {
            }

            private SingularOverwritePolicy(String s, int v) {
                super(s, v);
            }

            public static SingularOverwritePolicy valueOf(String s) {
            }

            public static SingularOverwritePolicy[] values() {
                return (SingularOverwritePolicy[])SingularOverwritePolicy.$VALUES.clone();
            }
        }

        static final class UnknownField {
            // PARTIAL FAILURE: ENUM SUGARING
            // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
            static final class Type extends Enum {
                private static final Type[] $VALUES;
                public static final enum Type EXTENSION;
                public static final enum Type FIELD;

                static {
                    Type.FIELD = new Type("FIELD", 0);
                    Type.EXTENSION = new Type("EXTENSION", 1);
                    Type.$VALUES = new Type[]{Type.FIELD, Type.EXTENSION};
                }

                private Type(String s, int v) {
                }

                public static Type valueOf(String s) {
                    return (Type)Enum.valueOf(Type.class, s);
                }

                public static Type[] values() {
                }
            }

            final String message;
            final Type type;

            UnknownField(String s, Type textFormat$Parser$UnknownField$Type0) {
            }
        }

        private static final int BUFFER_SIZE;
        private final boolean allowUnknownEnumValues;
        private final boolean allowUnknownExtensions;
        private final boolean allowUnknownFields;
        private com.google.protobuf.TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
        private final SingularOverwritePolicy singularOverwritePolicy;

        private Parser(boolean z, boolean z1, boolean z2, SingularOverwritePolicy textFormat$Parser$SingularOverwritePolicy0, com.google.protobuf.TextFormatParseInfoTree.Builder textFormatParseInfoTree$Builder0) {
            this.allowUnknownFields = z;
            this.allowUnknownEnumValues = z1;
            this.allowUnknownExtensions = z2;
            this.singularOverwritePolicy = textFormat$Parser$SingularOverwritePolicy0;
            this.parseInfoTreeBuilder = textFormatParseInfoTree$Builder0;
        }

        Parser(boolean z, boolean z1, boolean z2, SingularOverwritePolicy textFormat$Parser$SingularOverwritePolicy0, com.google.protobuf.TextFormatParseInfoTree.Builder textFormatParseInfoTree$Builder0, com.google.protobuf.TextFormat.1 textFormat$10) {
            this(z, z1, z2, textFormat$Parser$SingularOverwritePolicy0, textFormatParseInfoTree$Builder0);
        }

        private void checkUnknownFields(List list0) throws ParseException {
        }

        private void consumeFieldValue(Tokenizer textFormat$Tokenizer0, ExtensionRegistry extensionRegistry0, MergeTarget messageReflection$MergeTarget0, FieldDescriptor descriptors$FieldDescriptor0, ExtensionInfo extensionRegistry$ExtensionInfo0, com.google.protobuf.TextFormatParseInfoTree.Builder textFormatParseInfoTree$Builder0, List list0) throws ParseException {
        }

        private void consumeFieldValues(Tokenizer textFormat$Tokenizer0, ExtensionRegistry extensionRegistry0, MergeTarget messageReflection$MergeTarget0, FieldDescriptor descriptors$FieldDescriptor0, ExtensionInfo extensionRegistry$ExtensionInfo0, com.google.protobuf.TextFormatParseInfoTree.Builder textFormatParseInfoTree$Builder0, List list0) throws ParseException {
        }

        public void merge(CharSequence charSequence0, ExtensionRegistry extensionRegistry0, com.google.protobuf.Message.Builder message$Builder0) throws ParseException {
        }

        public void merge(CharSequence charSequence0, com.google.protobuf.Message.Builder message$Builder0) throws ParseException {
            this.merge(charSequence0, ExtensionRegistry.getEmptyRegistry(), message$Builder0);
        }

        public void merge(Readable readable0, ExtensionRegistry extensionRegistry0, com.google.protobuf.Message.Builder message$Builder0) throws IOException {
        }

        public void merge(Readable readable0, com.google.protobuf.Message.Builder message$Builder0) throws IOException {
        }

        private void mergeField(Tokenizer textFormat$Tokenizer0, ExtensionRegistry extensionRegistry0, MergeTarget messageReflection$MergeTarget0, com.google.protobuf.TextFormatParseInfoTree.Builder textFormatParseInfoTree$Builder0, List list0) throws ParseException {
        }

        private void mergeField(Tokenizer textFormat$Tokenizer0, ExtensionRegistry extensionRegistry0, MergeTarget messageReflection$MergeTarget0, List list0) throws ParseException {
        }

        public static Builder newBuilder() {
        }

        private void skipField(Tokenizer textFormat$Tokenizer0) throws ParseException {
        }

        private void skipFieldMessage(Tokenizer textFormat$Tokenizer0) throws ParseException {
        }

        private void skipFieldValue(Tokenizer textFormat$Tokenizer0) throws ParseException {
            if(textFormat$Tokenizer0.tryConsumeString()) {
                while(textFormat$Tokenizer0.tryConsumeString()) {
                }
                return;
            }
            if(!textFormat$Tokenizer0.tryConsumeIdentifier() && !textFormat$Tokenizer0.tryConsumeInt64() && !textFormat$Tokenizer0.tryConsumeUInt64() && !textFormat$Tokenizer0.tryConsumeDouble() && !textFormat$Tokenizer0.tryConsumeFloat()) {
                throw textFormat$Tokenizer0.parseException("Invalid field value: " + Tokenizer.access$900(textFormat$Tokenizer0));
            }
        }

        private static StringBuilder toStringBuilder(Readable readable0) throws IOException {
        }
    }

    static final class Printer {
        static final Printer DEFAULT;
        static final Printer UNICODE;
        private final boolean escapeNonAscii;

        static {
        }

        private Printer(boolean z) {
            this.escapeNonAscii = z;
        }

        static void access$000(Printer textFormat$Printer0, MessageOrBuilder messageOrBuilder0, TextGenerator textFormat$TextGenerator0) throws IOException {
            textFormat$Printer0.print(messageOrBuilder0, textFormat$TextGenerator0);
        }

        static void access$100(Printer textFormat$Printer0, UnknownFieldSet unknownFieldSet0, TextGenerator textFormat$TextGenerator0) throws IOException {
            textFormat$Printer0.printUnknownFields(unknownFieldSet0, textFormat$TextGenerator0);
        }

        static void access$300(Printer textFormat$Printer0, FieldDescriptor descriptors$FieldDescriptor0, Object object0, TextGenerator textFormat$TextGenerator0) throws IOException {
        }

        private void print(MessageOrBuilder messageOrBuilder0, TextGenerator textFormat$TextGenerator0) throws IOException {
        }

        private void printField(FieldDescriptor descriptors$FieldDescriptor0, Object object0, TextGenerator textFormat$TextGenerator0) throws IOException {
            if(descriptors$FieldDescriptor0.isRepeated()) {
                for(Object object1: ((List)object0)) {
                    this.printSingleField(descriptors$FieldDescriptor0, object1, textFormat$TextGenerator0);
                }
            }
            else {
                this.printSingleField(descriptors$FieldDescriptor0, object0, textFormat$TextGenerator0);
            }
        }

        private void printFieldValue(FieldDescriptor descriptors$FieldDescriptor0, Object object0, TextGenerator textFormat$TextGenerator0) throws IOException {
        }

        private void printSingleField(FieldDescriptor descriptors$FieldDescriptor0, Object object0, TextGenerator textFormat$TextGenerator0) throws IOException {
        }

        private void printUnknownField(int v, int v1, List list0, TextGenerator textFormat$TextGenerator0) throws IOException {
        }

        private void printUnknownFields(UnknownFieldSet unknownFieldSet0, TextGenerator textFormat$TextGenerator0) throws IOException {
        }
    }

    static final class TextGenerator {
        private boolean atStartOfLine;
        private final StringBuilder indent;
        private final Appendable output;
        private final boolean singleLineMode;

        private TextGenerator(Appendable appendable0, boolean z) {
        }

        TextGenerator(Appendable appendable0, boolean z, com.google.protobuf.TextFormat.1 textFormat$10) {
        }

        public void eol() throws IOException {
        }

        public void indent() {
        }

        public void outdent() {
        }

        public void print(CharSequence charSequence0) throws IOException {
        }
    }

    static final class Tokenizer {
        private static final Pattern DOUBLE_INFINITY;
        private static final Pattern FLOAT_INFINITY;
        private static final Pattern FLOAT_NAN;
        private static final Pattern TOKEN;
        private static final Pattern WHITESPACE;
        private int column;
        private String currentToken;
        private int line;
        private final Matcher matcher;
        private int pos;
        private int previousColumn;
        private int previousLine;
        private final CharSequence text;

        static {
        }

        private Tokenizer(CharSequence charSequence0) {
        }

        Tokenizer(CharSequence charSequence0, com.google.protobuf.TextFormat.1 textFormat$10) {
        }

        static String access$900(Tokenizer textFormat$Tokenizer0) {
        }

        public boolean atEnd() {
        }

        public void consume(String s) throws ParseException {
        }

        public boolean consumeBoolean() throws ParseException {
        }

        private void consumeByteString(List list0) throws ParseException {
        }

        public ByteString consumeByteString() throws ParseException {
        }

        public double consumeDouble() throws ParseException {
        }

        public float consumeFloat() throws ParseException {
        }

        public String consumeIdentifier() throws ParseException {
            for(int v = 0; v < this.currentToken.length(); ++v) {
                int v1 = this.currentToken.charAt(v);
                if((97 > v1 || v1 > 0x7A) && (65 > v1 || v1 > 90) && (0x30 > v1 || v1 > 57)) {
                    switch(v1) {
                        case 46: 
                        case 0x5F: {
                            break;
                        }
                        default: {
                            throw this.parseException("Expected identifier. Found \'" + this.currentToken + "\'");
                        }
                    }
                }
            }
            String s = this.currentToken;
            this.nextToken();
            return s;
        }

        public int consumeInt32() throws ParseException {
        }

        public long consumeInt64() throws ParseException {
        }

        public String consumeString() throws ParseException {
            return this.consumeByteString().toStringUtf8();
        }

        public int consumeUInt32() throws ParseException {
        }

        public long consumeUInt64() throws ParseException {
            try {
                long v = TextFormat.parseUInt64(this.currentToken);
                this.nextToken();
                return v;
            }
            catch(NumberFormatException numberFormatException0) {
                throw this.integerParseException(numberFormatException0);
            }
        }

        private ParseException floatParseException(NumberFormatException numberFormatException0) {
        }

        int getColumn() {
        }

        int getLine() {
        }

        int getPreviousColumn() {
        }

        int getPreviousLine() {
            return this.previousLine;
        }

        private ParseException integerParseException(NumberFormatException numberFormatException0) {
        }

        public boolean lookingAt(String s) {
        }

        public boolean lookingAtInteger() {
            if(this.currentToken.length() == 0) {
                return false;
            }
            int v = this.currentToken.charAt(0);
            if(0x30 > v || v > 57) {
                switch(v) {
                    case 43: 
                    case 45: {
                        return true;
                    }
                    default: {
                        return false;
                    }
                }
            }
            return true;
        }

        public void nextToken() {
        }

        public ParseException parseException(String s) {
        }

        public ParseException parseExceptionPreviousToken(String s) {
        }

        private void skipWhitespace() {
        }

        public boolean tryConsume(String s) {
        }

        public boolean tryConsumeDouble() {
        }

        public boolean tryConsumeFloat() {
        }

        public boolean tryConsumeIdentifier() {
        }

        public boolean tryConsumeInt64() {
        }

        public boolean tryConsumeString() {
            try {
                this.consumeString();
                return true;
            }
            catch(ParseException unused_ex) {
                return false;
            }
        }

        public boolean tryConsumeUInt64() {
        }

        public UnknownFieldParseException unknownFieldParseExceptionPreviousToken(String s, String s1) {
        }
    }

    public static class UnknownFieldParseException extends ParseException {
        private final String unknownField;

        public UnknownFieldParseException(int v, int v1, String s, String s1) {
        }

        public UnknownFieldParseException(String s) {
        }

        public String getUnknownField() {
        }
    }

    private static final Parser PARSER;
    private static final Logger logger;

    static {
        TextFormat.logger = Logger.getLogger(TextFormat.class.getName());
        TextFormat.PARSER = Parser.newBuilder().build();
    }

    static void access$400(int v, Object object0, TextGenerator textFormat$TextGenerator0) throws IOException {
    }

    static Logger access$700() {
    }

    private static int digitValue(byte b) {
    }

    public static String escapeBytes(ByteString byteString0) {
    }

    public static String escapeBytes(byte[] arr_b) {
    }

    public static String escapeDoubleQuotesAndBackslashes(String s) {
        return TextFormatEscaper.escapeDoubleQuotesAndBackslashes(s);
    }

    static String escapeText(String s) {
    }

    public static Parser getParser() {
        return TextFormat.PARSER;
    }

    private static boolean isHex(byte b) {
    }

    private static boolean isOctal(byte b) {
    }

    public static void merge(CharSequence charSequence0, ExtensionRegistry extensionRegistry0, com.google.protobuf.Message.Builder message$Builder0) throws ParseException {
        TextFormat.PARSER.merge(charSequence0, extensionRegistry0, message$Builder0);
    }

    public static void merge(CharSequence charSequence0, com.google.protobuf.Message.Builder message$Builder0) throws ParseException {
    }

    public static void merge(Readable readable0, ExtensionRegistry extensionRegistry0, com.google.protobuf.Message.Builder message$Builder0) throws IOException {
    }

    public static void merge(Readable readable0, com.google.protobuf.Message.Builder message$Builder0) throws IOException {
    }

    private static TextGenerator multiLineOutput(Appendable appendable0) {
    }

    public static Message parse(CharSequence charSequence0, ExtensionRegistry extensionRegistry0, Class class0) throws ParseException {
    }

    public static Message parse(CharSequence charSequence0, Class class0) throws ParseException {
    }

    static int parseInt32(String s) throws NumberFormatException {
    }

    static long parseInt64(String s) throws NumberFormatException {
    }

    private static long parseInteger(String s, boolean z, boolean z1) throws NumberFormatException {
    }

    static int parseUInt32(String s) throws NumberFormatException {
        return (int)TextFormat.parseInteger(s, false, false);
    }

    static long parseUInt64(String s) throws NumberFormatException {
    }

    public static void print(MessageOrBuilder messageOrBuilder0, Appendable appendable0) throws IOException {
    }

    public static void print(UnknownFieldSet unknownFieldSet0, Appendable appendable0) throws IOException {
    }

    public static void printField(FieldDescriptor descriptors$FieldDescriptor0, Object object0, Appendable appendable0) throws IOException {
    }

    public static String printFieldToString(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        try {
            StringBuilder stringBuilder0 = new StringBuilder();
            TextFormat.printField(descriptors$FieldDescriptor0, object0, stringBuilder0);
            return stringBuilder0.toString();
        }
        catch(IOException iOException0) {
            throw new IllegalStateException(iOException0);
        }
    }

    public static void printFieldValue(FieldDescriptor descriptors$FieldDescriptor0, Object object0, Appendable appendable0) throws IOException {
        TextGenerator textFormat$TextGenerator0 = TextFormat.multiLineOutput(appendable0);
        Printer.access$300(Printer.DEFAULT, descriptors$FieldDescriptor0, object0, textFormat$TextGenerator0);
    }

    public static String printToString(MessageOrBuilder messageOrBuilder0) {
    }

    public static String printToString(UnknownFieldSet unknownFieldSet0) {
    }

    public static String printToUnicodeString(MessageOrBuilder messageOrBuilder0) {
    }

    public static String printToUnicodeString(UnknownFieldSet unknownFieldSet0) {
    }

    public static void printUnicode(MessageOrBuilder messageOrBuilder0, Appendable appendable0) throws IOException {
    }

    public static void printUnicode(UnknownFieldSet unknownFieldSet0, Appendable appendable0) throws IOException {
    }

    public static void printUnicodeFieldValue(FieldDescriptor descriptors$FieldDescriptor0, Object object0, Appendable appendable0) throws IOException {
    }

    private static void printUnknownFieldValue(int v, Object object0, TextGenerator textFormat$TextGenerator0) throws IOException {
        switch(v & 7) {
            case 0: {
                textFormat$TextGenerator0.print(TextFormat.unsignedToString(((Long)object0).longValue()));
                return;
            }
            case 1: {
                textFormat$TextGenerator0.print(String.format(((Locale)0), "0x%016x", ((Long)object0)));
                return;
            }
            case 2: {
                try {
                    UnknownFieldSet unknownFieldSet0 = UnknownFieldSet.parseFrom(((ByteString)object0));
                    textFormat$TextGenerator0.print("{");
                    textFormat$TextGenerator0.eol();
                    textFormat$TextGenerator0.indent();
                    Printer.access$100(Printer.DEFAULT, unknownFieldSet0, textFormat$TextGenerator0);
                    textFormat$TextGenerator0.outdent();
                    textFormat$TextGenerator0.print("}");
                }
                catch(InvalidProtocolBufferException unused_ex) {
                    textFormat$TextGenerator0.print("\"");
                    textFormat$TextGenerator0.print(TextFormat.escapeBytes(((ByteString)object0)));
                    textFormat$TextGenerator0.print("\"");
                }
                return;
            }
            case 3: {
                Printer.access$100(Printer.DEFAULT, ((UnknownFieldSet)object0), textFormat$TextGenerator0);
                return;
            }
            case 5: {
                textFormat$TextGenerator0.print(String.format(((Locale)0), "0x%08x", ((Integer)object0)));
                return;
            }
            default: {
                throw new IllegalArgumentException("Bad tag: " + v);
            }
        }
    }

    public static void printUnknownFieldValue(int v, Object object0, Appendable appendable0) throws IOException {
    }

    public static String shortDebugString(FieldDescriptor descriptors$FieldDescriptor0, Object object0) {
        try {
            StringBuilder stringBuilder0 = new StringBuilder();
            TextGenerator textFormat$TextGenerator0 = TextFormat.singleLineOutput(stringBuilder0);
            Printer.DEFAULT.printField(descriptors$FieldDescriptor0, object0, textFormat$TextGenerator0);
            return stringBuilder0.toString();
        }
        catch(IOException iOException0) {
            throw new IllegalStateException(iOException0);
        }
    }

    public static String shortDebugString(MessageOrBuilder messageOrBuilder0) {
    }

    public static String shortDebugString(UnknownFieldSet unknownFieldSet0) {
    }

    private static TextGenerator singleLineOutput(Appendable appendable0) {
        return new TextGenerator(appendable0, true, null);
    }

    public static ByteString unescapeBytes(CharSequence charSequence0) throws InvalidEscapeSequenceException {
    }

    static String unescapeText(String s) throws InvalidEscapeSequenceException {
    }

    public static String unsignedToString(int v) {
        return v < 0 ? Long.toString(((long)v) & 0xFFFFFFFFL) : Integer.toString(v);
    }

    public static String unsignedToString(long v) {
    }

    class com.google.protobuf.TextFormat.1 {
        static final int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
        }
    }

}

