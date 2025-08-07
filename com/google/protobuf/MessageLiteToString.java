package com.google.protobuf;

import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

final class MessageLiteToString {
    private static final String BUILDER_LIST_SUFFIX;
    private static final String BYTES_SUFFIX;
    private static final String LIST_SUFFIX;
    private static final String MAP_SUFFIX;

    private static final String camelCaseToSnakeCase(String s) {
    }

    private static boolean isDefaultValue(Object object0) {
    }

    static final void printField(StringBuilder stringBuilder0, int v, String s, Object object0) {
        if((object0 instanceof List)) {
            for(Object object1: ((List)object0)) {
                MessageLiteToString.printField(stringBuilder0, v, s, object1);
            }
            return;
        }
        if((object0 instanceof Map)) {
            for(Object object2: ((Map)object0).entrySet()) {
                MessageLiteToString.printField(stringBuilder0, v, s, ((Map.Entry)object2));
            }
            return;
        }
        stringBuilder0.append('\n');
        for(int v2 = 0; v2 < v; ++v2) {
            stringBuilder0.append(' ');
        }
        stringBuilder0.append(s);
        if((object0 instanceof String)) {
            stringBuilder0.append(": \"");
            stringBuilder0.append(TextFormatEscaper.escapeText(((String)object0)));
            stringBuilder0.append('\"');
            return;
        }
        if((object0 instanceof ByteString)) {
            stringBuilder0.append(": \"");
            stringBuilder0.append(TextFormatEscaper.escapeBytes(((ByteString)object0)));
            stringBuilder0.append('\"');
            return;
        }
        if((object0 instanceof GeneratedMessageLite)) {
            stringBuilder0.append(" {");
            MessageLiteToString.reflectivePrintWithIndent(((GeneratedMessageLite)object0), stringBuilder0, v + 2);
            stringBuilder0.append("\n");
            for(int v1 = 0; v1 < v; ++v1) {
                stringBuilder0.append(' ');
            }
            stringBuilder0.append("}");
            return;
        }
        if((object0 instanceof Map.Entry)) {
            stringBuilder0.append(" {");
            MessageLiteToString.printField(stringBuilder0, v + 2, "key", ((Map.Entry)object0).getKey());
            MessageLiteToString.printField(stringBuilder0, v + 2, "value", ((Map.Entry)object0).getValue());
            stringBuilder0.append("\n");
            while(v1 < v) {
                stringBuilder0.append(' ');
                ++v1;
            }
            stringBuilder0.append("}");
            return;
        }
        stringBuilder0.append(": ");
        stringBuilder0.append(object0.toString());
    }

    private static void reflectivePrintWithIndent(MessageLite messageLite0, StringBuilder stringBuilder0, int v) {
    }

    static String toString(MessageLite messageLite0, String s) {
    }
}

