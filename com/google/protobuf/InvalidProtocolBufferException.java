package com.google.protobuf;

import java.io.IOException;

public class InvalidProtocolBufferException extends IOException {
    public static class InvalidWireTypeException extends InvalidProtocolBufferException {
        private static final long serialVersionUID;

        public InvalidWireTypeException(String s) {
        }
    }

    private static final long serialVersionUID;
    private MessageLite unfinishedMessage;

    public InvalidProtocolBufferException(IOException iOException0) {
    }

    public InvalidProtocolBufferException(String s) {
    }

    public InvalidProtocolBufferException(String s, IOException iOException0) {
        super(s, iOException0);
        this.unfinishedMessage = null;
    }

    public MessageLite getUnfinishedMessage() {
    }

    static InvalidProtocolBufferException invalidEndTag() {
    }

    static InvalidProtocolBufferException invalidTag() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    static InvalidProtocolBufferException invalidUtf8() {
    }

    static InvalidWireTypeException invalidWireType() {
    }

    static InvalidProtocolBufferException malformedVarint() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    static InvalidProtocolBufferException negativeSize() {
    }

    static InvalidProtocolBufferException parseFailure() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    static InvalidProtocolBufferException recursionLimitExceeded() {
    }

    public InvalidProtocolBufferException setUnfinishedMessage(MessageLite messageLite0) {
    }

    static InvalidProtocolBufferException sizeLimitExceeded() {
    }

    static InvalidProtocolBufferException truncatedMessage() {
    }

    public IOException unwrapIOException() {
    }
}

