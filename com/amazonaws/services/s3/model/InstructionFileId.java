package com.amazonaws.services.s3.model;

public final class InstructionFileId extends S3ObjectId {
    public static final String DEFAULT_INSTRUCTION_FILE_SUFFIX;
    public static final String DEFAULT_INSTURCTION_FILE_SUFFIX;
    public static final String DOT;

    InstructionFileId(String s, String s1, String s2) {
    }

    @Override  // com.amazonaws.services.s3.model.S3ObjectId
    public InstructionFileId instructionFileId() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.amazonaws.services.s3.model.S3ObjectId
    public InstructionFileId instructionFileId(String s) {
        throw new UnsupportedOperationException();
    }
}

