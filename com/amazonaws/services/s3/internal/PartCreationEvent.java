package com.amazonaws.services.s3.internal;

import com.amazonaws.services.s3.OnFileDelete;
import java.io.File;

public class PartCreationEvent {
    private final OnFileDelete fileDeleteObserver;
    private final boolean isLastPart;
    private final File part;
    private final int partNumber;

    PartCreationEvent(File file0, int v, boolean z, OnFileDelete onFileDelete0) {
    }

    public OnFileDelete getFileDeleteObserver() {
    }

    public File getPart() {
        return this.part;
    }

    public int getPartNumber() {
    }

    public boolean isLastPart() {
    }
}

