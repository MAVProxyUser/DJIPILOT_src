package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.json.annotation.JsonValue;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class NodeType extends Enum {
    private static final NodeType[] $VALUES;
    public static final enum NodeType COMMENT_NODE;
    public static final enum NodeType DOCUMENT_FRAGMENT_NODE;
    public static final enum NodeType DOCUMENT_NODE;
    public static final enum NodeType DOCUMENT_TYPE_NODE;
    public static final enum NodeType ELEMENT_NODE;
    public static final enum NodeType PROCESSING_INSTRUCTION_NODE;
    public static final enum NodeType TEXT_NODE;
    private final int mValue;

    static {
    }

    private NodeType(String s, int v, int v1) {
    }

    @JsonValue
    public int getProtocolValue() {
        return this.mValue;
    }

    public static NodeType valueOf(String s) {
    }

    public static NodeType[] values() {
    }
}

