package org.bouncycastle.jce.provider;

import org.bouncycastle.asn1.x509.ReasonFlags;

class ReasonsMask {
    private int _reasons;
    static final ReasonsMask allReasons;

    static {
    }

    ReasonsMask() {
    }

    private ReasonsMask(int v) {
    }

    ReasonsMask(ReasonFlags reasonFlags0) {
    }

    void addReasons(ReasonsMask reasonsMask0) {
    }

    int getReasons() {
    }

    boolean hasNewReasons(ReasonsMask reasonsMask0) {
        return (reasonsMask0.getReasons() ^ this._reasons | this._reasons) != 0;
    }

    ReasonsMask intersect(ReasonsMask reasonsMask0) {
    }

    boolean isAllReasons() {
    }
}

