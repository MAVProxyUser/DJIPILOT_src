package org.bouncycastle.dvcs;

import java.util.Date;
import java.util.List;
import org.bouncycastle.asn1.dvcs.CertEtcToken;
import org.bouncycastle.asn1.dvcs.Data;
import org.bouncycastle.asn1.dvcs.TargetEtcChain;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.cert.X509CertificateHolder;

public class VPKCRequestBuilder extends DVCSRequestBuilder {
    private List chains;

    public void addTargetChain(Extension extension0) {
        this.chains.add(new TargetEtcChain(new CertEtcToken(extension0)));
    }

    public void addTargetChain(X509CertificateHolder x509CertificateHolder0) {
    }

    public void addTargetChain(TargetChain targetChain0) {
    }

    public DVCSRequest build() throws DVCSException {
        return this.createDVCRequest(new Data(((TargetEtcChain[])this.chains.toArray(new TargetEtcChain[this.chains.size()]))));
    }

    public void setRequestTime(Date date0) {
    }
}

