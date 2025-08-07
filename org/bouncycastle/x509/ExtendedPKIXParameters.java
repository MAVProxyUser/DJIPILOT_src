package org.bouncycastle.x509;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertSelector;
import java.security.cert.PKIXParameters;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

public class ExtendedPKIXParameters extends PKIXParameters {
    public static final int CHAIN_VALIDITY_MODEL;
    public static final int PKIX_VALIDITY_MODEL;
    private boolean additionalLocationsEnabled;
    private List additionalStores;
    private Set attrCertCheckers;
    private Set necessaryACAttributes;
    private Set prohibitedACAttributes;
    private Selector selector;
    private List stores;
    private Set trustedACIssuers;
    private boolean useDeltas;
    private int validityModel;

    public ExtendedPKIXParameters(Set set0) throws InvalidAlgorithmParameterException {
    }

    public void addAddionalStore(Store store0) {
    }

    public void addAdditionalStore(Store store0) {
    }

    public void addStore(Store store0) {
    }

    @Override
    public Object clone() {
    }

    public List getAdditionalStores() {
        return Collections.unmodifiableList(this.additionalStores);
    }

    public Set getAttrCertCheckers() {
        return Collections.unmodifiableSet(this.attrCertCheckers);
    }

    public static ExtendedPKIXParameters getInstance(PKIXParameters pKIXParameters0) {
    }

    public Set getNecessaryACAttributes() {
    }

    public Set getProhibitedACAttributes() {
        return Collections.unmodifiableSet(this.prohibitedACAttributes);
    }

    public List getStores() {
    }

    public Selector getTargetConstraints() {
        return this.selector == null ? null : ((Selector)this.selector.clone());
    }

    public Set getTrustedACIssuers() {
    }

    public int getValidityModel() {
    }

    public boolean isAdditionalLocationsEnabled() {
    }

    public boolean isUseDeltasEnabled() {
    }

    public void setAdditionalLocationsEnabled(boolean z) {
    }

    public void setAttrCertCheckers(Set set0) {
    }

    @Override
    public void setCertStores(List list0) {
    }

    public void setNecessaryACAttributes(Set set0) {
    }

    protected void setParams(PKIXParameters pKIXParameters0) {
    }

    public void setProhibitedACAttributes(Set set0) {
    }

    public void setStores(List list0) {
    }

    @Override
    public void setTargetCertConstraints(CertSelector certSelector0) {
    }

    public void setTargetConstraints(Selector selector0) {
    }

    public void setTrustedACIssuers(Set set0) {
    }

    public void setUseDeltasEnabled(boolean z) {
    }

    public void setValidityModel(int v) {
    }
}

