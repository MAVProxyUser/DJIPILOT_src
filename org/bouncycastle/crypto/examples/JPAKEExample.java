package org.bouncycastle.crypto.examples;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.agreement.jpake.JPAKEPrimeOrderGroups;
import org.bouncycastle.crypto.agreement.jpake.JPAKERound1Payload;
import org.bouncycastle.crypto.agreement.jpake.JPAKERound2Payload;
import org.bouncycastle.crypto.agreement.jpake.JPAKERound3Payload;
import org.bouncycastle.crypto.digests.SHA256Digest;

public class JPAKEExample {
    private static BigInteger deriveSessionKey(BigInteger bigInteger0) {
    }

    public static void main(String[] arr_s) throws CryptoException {
        BigInteger bigInteger0 = JPAKEPrimeOrderGroups.NIST_3072.getP();
        BigInteger bigInteger1 = JPAKEPrimeOrderGroups.NIST_3072.getQ();
        BigInteger bigInteger2 = JPAKEPrimeOrderGroups.NIST_3072.getG();
        System.out.println("********* Initialization **********");
        System.out.println("Public parameters for the cyclic group:");
        System.out.println("p (" + bigInteger0.bitLength() + " bits): " + bigInteger0.toString(16));
        System.out.println("q (" + bigInteger1.bitLength() + " bits): " + bigInteger1.toString(16));
        System.out.println("g (" + bigInteger0.bitLength() + " bits): " + bigInteger2.toString(16));
        System.out.println("p mod q = " + bigInteger0.mod(bigInteger1).toString(16));
        System.out.println("g^{q} mod p = " + bigInteger2.modPow(bigInteger1, bigInteger0).toString(16));
        System.out.println("");
        System.out.println("(Secret passwords used by Alice and Bob: \"password\" and \"password\")\n");
        SHA256Digest sHA256Digest0 = new SHA256Digest();
        SecureRandom secureRandom0 = new SecureRandom();
        JPAKEParticipant jPAKEParticipant0 = new JPAKEParticipant("alice", "password".toCharArray(), JPAKEPrimeOrderGroups.NIST_3072, sHA256Digest0, secureRandom0);
        JPAKEParticipant jPAKEParticipant1 = new JPAKEParticipant("bob", "password".toCharArray(), JPAKEPrimeOrderGroups.NIST_3072, sHA256Digest0, secureRandom0);
        JPAKERound1Payload jPAKERound1Payload0 = jPAKEParticipant0.createRound1PayloadToSend();
        JPAKERound1Payload jPAKERound1Payload1 = jPAKEParticipant1.createRound1PayloadToSend();
        System.out.println("************ Round 1 **************");
        System.out.println("Alice sends to Bob: ");
        System.out.println("g^{x1}=" + jPAKERound1Payload0.getGx1().toString(16));
        System.out.println("g^{x2}=" + jPAKERound1Payload0.getGx2().toString(16));
        System.out.println("KP{x1}={" + jPAKERound1Payload0.getKnowledgeProofForX1()[0].toString(16) + "};{" + jPAKERound1Payload0.getKnowledgeProofForX1()[1].toString(16) + "}");
        System.out.println("KP{x2}={" + jPAKERound1Payload0.getKnowledgeProofForX2()[0].toString(16) + "};{" + jPAKERound1Payload0.getKnowledgeProofForX2()[1].toString(16) + "}");
        System.out.println("");
        System.out.println("Bob sends to Alice: ");
        System.out.println("g^{x3}=" + jPAKERound1Payload1.getGx1().toString(16));
        System.out.println("g^{x4}=" + jPAKERound1Payload1.getGx2().toString(16));
        System.out.println("KP{x3}={" + jPAKERound1Payload1.getKnowledgeProofForX1()[0].toString(16) + "};{" + jPAKERound1Payload1.getKnowledgeProofForX1()[1].toString(16) + "}");
        System.out.println("KP{x4}={" + jPAKERound1Payload1.getKnowledgeProofForX2()[0].toString(16) + "};{" + jPAKERound1Payload1.getKnowledgeProofForX2()[1].toString(16) + "}");
        System.out.println("");
        jPAKEParticipant0.validateRound1PayloadReceived(jPAKERound1Payload1);
        System.out.println("Alice checks g^{x4}!=1: OK");
        System.out.println("Alice checks KP{x3}: OK");
        System.out.println("Alice checks KP{x4}: OK");
        System.out.println("");
        jPAKEParticipant1.validateRound1PayloadReceived(jPAKERound1Payload0);
        System.out.println("Bob checks g^{x2}!=1: OK");
        System.out.println("Bob checks KP{x1},: OK");
        System.out.println("Bob checks KP{x2},: OK");
        System.out.println("");
        JPAKERound2Payload jPAKERound2Payload0 = jPAKEParticipant0.createRound2PayloadToSend();
        JPAKERound2Payload jPAKERound2Payload1 = jPAKEParticipant1.createRound2PayloadToSend();
        System.out.println("************ Round 2 **************");
        System.out.println("Alice sends to Bob: ");
        System.out.println("A=" + jPAKERound2Payload0.getA().toString(16));
        System.out.println("KP{x2*s}={" + jPAKERound2Payload0.getKnowledgeProofForX2s()[0].toString(16) + "},{" + jPAKERound2Payload0.getKnowledgeProofForX2s()[1].toString(16) + "}");
        System.out.println("");
        System.out.println("Bob sends to Alice");
        System.out.println("B=" + jPAKERound2Payload1.getA().toString(16));
        System.out.println("KP{x4*s}={" + jPAKERound2Payload1.getKnowledgeProofForX2s()[0].toString(16) + "},{" + jPAKERound2Payload1.getKnowledgeProofForX2s()[1].toString(16) + "}");
        System.out.println("");
        jPAKEParticipant0.validateRound2PayloadReceived(jPAKERound2Payload1);
        System.out.println("Alice checks KP{x4*s}: OK\n");
        jPAKEParticipant1.validateRound2PayloadReceived(jPAKERound2Payload0);
        System.out.println("Bob checks KP{x2*s}: OK\n");
        BigInteger bigInteger3 = jPAKEParticipant0.calculateKeyingMaterial();
        BigInteger bigInteger4 = jPAKEParticipant1.calculateKeyingMaterial();
        System.out.println("********* After round 2 ***********");
        System.out.println("Alice computes key material \t K=" + bigInteger3.toString(16));
        System.out.println("Bob computes key material \t K=" + bigInteger4.toString(16));
        System.out.println();
        JPAKEExample.deriveSessionKey(bigInteger3);
        JPAKEExample.deriveSessionKey(bigInteger4);
        JPAKERound3Payload jPAKERound3Payload0 = jPAKEParticipant0.createRound3PayloadToSend(bigInteger3);
        JPAKERound3Payload jPAKERound3Payload1 = jPAKEParticipant1.createRound3PayloadToSend(bigInteger4);
        System.out.println("************ Round 3 **************");
        System.out.println("Alice sends to Bob: ");
        System.out.println("MacTag=" + jPAKERound3Payload0.getMacTag().toString(16));
        System.out.println("");
        System.out.println("Bob sends to Alice: ");
        System.out.println("MacTag=" + jPAKERound3Payload1.getMacTag().toString(16));
        System.out.println("");
        jPAKEParticipant0.validateRound3PayloadReceived(jPAKERound3Payload1, bigInteger3);
        System.out.println("Alice checks MacTag: OK\n");
        jPAKEParticipant1.validateRound3PayloadReceived(jPAKERound3Payload0, bigInteger4);
        System.out.println("Bob checks MacTag: OK\n");
        System.out.println();
        System.out.println("MacTags validated, therefore the keying material matches.");
    }
}

