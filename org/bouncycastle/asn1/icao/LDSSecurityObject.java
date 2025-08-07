package org.bouncycastle.asn1.icao;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class LDSSecurityObject extends ASN1Object implements ICAOObjectIdentifiers {
    private DataGroupHash[] datagroupHash;
    private AlgorithmIdentifier digestAlgorithmIdentifier;
    public static final int ub_DataGroups;
    private ASN1Integer version;
    private LDSVersionInfo versionInfo;

    private LDSSecurityObject(ASN1Sequence aSN1Sequence0) {
    }

    public LDSSecurityObject(AlgorithmIdentifier algorithmIdentifier0, DataGroupHash[] arr_dataGroupHash) {
    }

    public LDSSecurityObject(AlgorithmIdentifier algorithmIdentifier0, DataGroupHash[] arr_dataGroupHash, LDSVersionInfo lDSVersionInfo0) {
    }

    private void checkDatagroupHashSeqSize(int v) {
    }

    public DataGroupHash[] getDatagroupHash() {
    }

    public AlgorithmIdentifier getDigestAlgorithmIdentifier() {
    }

    public static LDSSecurityObject getInstance(Object object0) {
    }

    public int getVersion() {
    }

    public LDSVersionInfo getVersionInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

