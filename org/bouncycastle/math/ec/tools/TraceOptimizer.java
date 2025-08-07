package org.bouncycastle.math.ec.tools;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Enumeration;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.math.ec.ECAlgorithms;
import org.bouncycastle.math.ec.ECFieldElement;

public class TraceOptimizer {
    private static final BigInteger ONE;
    private static final SecureRandom R;

    static {
    }

    private static int calculateTrace(ECFieldElement eCFieldElement0) {
    }

    private static ArrayList enumToList(Enumeration enumeration0) {
    }

    public static void implPrintNonZeroTraceBits(X9ECParameters x9ECParameters0) {
    }

    public static void main(String[] arr_s) {
    }

    public static void printNonZeroTraceBits(X9ECParameters x9ECParameters0) {
        if(ECAlgorithms.isF2mCurve(x9ECParameters0.getCurve())) {
            TraceOptimizer.implPrintNonZeroTraceBits(x9ECParameters0);
            return;
        }
        throw new IllegalArgumentException("Trace only defined over characteristic-2 fields");
    }
}

