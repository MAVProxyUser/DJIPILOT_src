package com.google.protobuf;

public final class RpcUtil {
    public static final class AlreadyCalledException extends RuntimeException {
        private static final long serialVersionUID;

        public AlreadyCalledException() {
            super("This RpcCallback was already called and cannot be called multiple times.");
        }
    }

    static Message access$000(Message message0, Message message1) {
    }

    private static Message copyAsType(Message message0, Message message1) {
    }

    public static RpcCallback generalizeCallback(RpcCallback rpcCallback0, Class class0, Message message0) {

        final class com.google.protobuf.RpcUtil.1 implements RpcCallback {
            final Message val$defaultInstance;
            final RpcCallback val$originalCallback;
            final Class val$originalClass;

            com.google.protobuf.RpcUtil.1(Class class0, Message message0, RpcCallback rpcCallback0) {
                this.val$originalClass = class0;
                this.val$defaultInstance = message0;
                this.val$originalCallback = rpcCallback0;
                super();
            }

            public void run(Message message0) {
            }

            @Override  // com.google.protobuf.RpcCallback
            public void run(Object object0) {
            }
        }

    }

    public static RpcCallback newOneTimeCallback(RpcCallback rpcCallback0) {

        final class com.google.protobuf.RpcUtil.2 implements RpcCallback {
            private boolean alreadyCalled;
            final RpcCallback val$originalCallback;

            com.google.protobuf.RpcUtil.2(RpcCallback rpcCallback0) {
                this.val$originalCallback = rpcCallback0;
                super();
                this.alreadyCalled = false;
            }

            @Override  // com.google.protobuf.RpcCallback
            public void run(Object object0) {
            }
        }

    }

    public static RpcCallback specializeCallback(RpcCallback rpcCallback0) {
    }
}

