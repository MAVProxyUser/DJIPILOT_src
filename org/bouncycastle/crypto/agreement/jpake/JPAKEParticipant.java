package org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;

public class JPAKEParticipant {
    public static final int STATE_INITIALIZED;
    public static final int STATE_KEY_CALCULATED;
    public static final int STATE_ROUND_1_CREATED;
    public static final int STATE_ROUND_1_VALIDATED;
    public static final int STATE_ROUND_2_CREATED;
    public static final int STATE_ROUND_2_VALIDATED;
    public static final int STATE_ROUND_3_CREATED;
    public static final int STATE_ROUND_3_VALIDATED;
    private BigInteger b;
    private final Digest digest;
    private final BigInteger g;
    private BigInteger gx1;
    private BigInteger gx2;
    private BigInteger gx3;
    private BigInteger gx4;
    private final BigInteger p;
    private final String participantId;
    private String partnerParticipantId;
    private char[] password;
    private final BigInteger q;
    private final SecureRandom random;
    private int state;
    private BigInteger x1;
    private BigInteger x2;

    public JPAKEParticipant(String s, char[] arr_c) {
    }

    public JPAKEParticipant(String s, char[] arr_c, JPAKEPrimeOrderGroup jPAKEPrimeOrderGroup0) {
    }

    public JPAKEParticipant(String s, char[] arr_c, JPAKEPrimeOrderGroup jPAKEPrimeOrderGroup0, Digest digest0, SecureRandom secureRandom0) {
    }

    public BigInteger calculateKeyingMaterial() {
    }

    public JPAKERound1Payload createRound1PayloadToSend() {
    }

    public JPAKERound2Payload createRound2PayloadToSend() {
    }

    public JPAKERound3Payload createRound3PayloadToSend(BigInteger bigInteger0) {
    }

    public int getState() {
        return this.state;
    }

    public void validateRound1PayloadReceived(JPAKERound1Payload jPAKERound1Payload0) throws CryptoException {
    }

    public void validateRound2PayloadReceived(JPAKERound2Payload jPAKERound2Payload0) throws CryptoException {
    }

    public void validateRound3PayloadReceived(JPAKERound3Payload jPAKERound3Payload0, BigInteger bigInteger0) throws CryptoException {
    }
}

