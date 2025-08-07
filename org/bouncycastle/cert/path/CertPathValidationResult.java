package org.bouncycastle.cert.path;

import java.util.Set;

public class CertPathValidationResult {
    private final CertPathValidationException cause;
    private int[] certIndexes;
    private final boolean isValid;
    private final Set unhandledCriticalExtensionOIDs;

    public CertPathValidationResult(CertPathValidationContext certPathValidationContext0) {
    }

    public CertPathValidationResult(CertPathValidationContext certPathValidationContext0, int v, int v1, CertPathValidationException certPathValidationException0) {
    }

    public CertPathValidationResult(CertPathValidationContext certPathValidationContext0, int[] arr_v, int[] arr_v1, CertPathValidationException[] arr_certPathValidationException) {
    }

    public Exception getCause() {
    }

    public Set getUnhandledCriticalExtensionOIDs() {
    }

    public boolean isDetailed() {
    }

    public boolean isValid() {
    }
}

