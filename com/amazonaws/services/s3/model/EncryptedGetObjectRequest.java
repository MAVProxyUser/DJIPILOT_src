package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Map;

public class EncryptedGetObjectRequest extends GetObjectRequest implements Serializable {
    private String instructionFileSuffix;
    private boolean keyWrapExpected;
    private ExtraMaterialsDescription supplemental;

    public EncryptedGetObjectRequest(S3ObjectId s3ObjectId0) {
    }

    public EncryptedGetObjectRequest(String s, String s1) {
    }

    public EncryptedGetObjectRequest(String s, String s1, String s2) {
    }

    public EncryptedGetObjectRequest(String s, String s1, boolean z) {
    }

    public ExtraMaterialsDescription getExtraMaterialDescription() {
    }

    public String getInstructionFileSuffix() {
    }

    public boolean isKeyWrapExpected() {
    }

    public void setExtraMaterialDescription(ExtraMaterialsDescription extraMaterialsDescription0) {
    }

    public void setInstructionFileSuffix(String s) {
        this.instructionFileSuffix = s;
    }

    public void setKeyWrapExpected(boolean z) {
    }

    public EncryptedGetObjectRequest withExtraMaterialsDescription(ExtraMaterialsDescription extraMaterialsDescription0) {
    }

    public EncryptedGetObjectRequest withExtraMaterialsDescription(Map map0) {
    }

    public EncryptedGetObjectRequest withInstructionFileSuffix(String s) {
    }

    public EncryptedGetObjectRequest withKeyWrapExpected(boolean z) {
    }
}

