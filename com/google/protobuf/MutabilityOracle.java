package com.google.protobuf;

interface MutabilityOracle {
    public static final MutabilityOracle IMMUTABLE;

    static {
    }

    void ensureMutable();

    final class com.google.protobuf.MutabilityOracle.1 implements MutabilityOracle {
        com.google.protobuf.MutabilityOracle.1() {
            super();
        }

        @Override  // com.google.protobuf.MutabilityOracle
        public void ensureMutable() {
        }
    }

}

