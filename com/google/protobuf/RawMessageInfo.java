package com.google.protobuf;

final class RawMessageInfo implements MessageInfo {
    private final MessageLite defaultInstance;
    private final int flags;
    private final String info;
    private final Object[] objects;

    RawMessageInfo(MessageLite messageLite0, String s, Object[] arr_object) {
    }

    @Override  // com.google.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
    }

    Object[] getObjects() {
    }

    String getStringInfo() {
        return this.info;
    }

    @Override  // com.google.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
    }

    @Override  // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return (this.flags & 2) == 2;
    }
}

