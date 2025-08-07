package com.google.protobuf;

final class ManifestSchemaFactory implements SchemaFactory {
    static class CompositeMessageInfoFactory implements MessageInfoFactory {
        private MessageInfoFactory[] factories;

        CompositeMessageInfoFactory(MessageInfoFactory[] arr_messageInfoFactory) {
        }

        @Override  // com.google.protobuf.MessageInfoFactory
        public boolean isSupported(Class class0) {
            MessageInfoFactory[] arr_messageInfoFactory = this.factories;
            for(int v = 0; v < arr_messageInfoFactory.length; ++v) {
                if(arr_messageInfoFactory[v].isSupported(class0)) {
                    return true;
                }
            }
            return false;
        }

        @Override  // com.google.protobuf.MessageInfoFactory
        public MessageInfo messageInfoFor(Class class0) {
        }
    }

    private static final MessageInfoFactory EMPTY_FACTORY;
    private final MessageInfoFactory messageInfoFactory;

    static {
    }

    public ManifestSchemaFactory() {
    }

    private ManifestSchemaFactory(MessageInfoFactory messageInfoFactory0) {
    }

    @Override  // com.google.protobuf.SchemaFactory
    public Schema createSchema(Class class0) {
    }

    private static MessageInfoFactory getDefaultMessageInfoFactory() {
    }

    private static MessageInfoFactory getDescriptorMessageInfoFactory() {
        return DescriptorMessageInfoFactory.getInstance();
    }

    private static boolean isProto2(MessageInfo messageInfo0) {
        return messageInfo0.getSyntax() == ProtoSyntax.PROTO2;
    }

    private static Schema newSchema(Class class0, MessageInfo messageInfo0) {
    }

    final class com.google.protobuf.ManifestSchemaFactory.1 implements MessageInfoFactory {
        @Override  // com.google.protobuf.MessageInfoFactory
        public boolean isSupported(Class class0) {
        }

        @Override  // com.google.protobuf.MessageInfoFactory
        public MessageInfo messageInfoFor(Class class0) {
        }
    }

}

