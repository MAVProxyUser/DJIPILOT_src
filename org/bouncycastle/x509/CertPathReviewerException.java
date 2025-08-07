package org.bouncycastle.x509;

import java.security.cert.CertPath;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.LocalizedException;

public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath;
    private int index;

    public CertPathReviewerException(ErrorBundle errorBundle0) {
    }

    public CertPathReviewerException(ErrorBundle errorBundle0, Throwable throwable0) {
    }

    public CertPathReviewerException(ErrorBundle errorBundle0, Throwable throwable0, CertPath certPath0, int v) {
    }

    public CertPathReviewerException(ErrorBundle errorBundle0, CertPath certPath0, int v) {
    }

    public CertPath getCertPath() {
    }

    public int getIndex() {
    }
}

