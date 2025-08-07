package org.bouncycastle.jce.provider;

import java.security.Permission;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.spec.ECParameterSpec;

class BouncyCastleProviderConfiguration implements ProviderConfiguration {
    private static Permission BC_ADDITIONAL_EC_CURVE_PERMISSION;
    private static Permission BC_DH_LOCAL_PERMISSION;
    private static Permission BC_DH_PERMISSION;
    private static Permission BC_EC_CURVE_PERMISSION;
    private static Permission BC_EC_LOCAL_PERMISSION;
    private static Permission BC_EC_PERMISSION;
    private volatile Set acceptableNamedCurves;
    private volatile Map additionalECParameters;
    private volatile Object dhDefaultParams;
    private ThreadLocal dhThreadSpec;
    private volatile ECParameterSpec ecImplicitCaParams;
    private ThreadLocal ecThreadSpec;

    static {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public Set getAcceptableNamedCurves() {
        return Collections.unmodifiableSet(this.acceptableNamedCurves);
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public Map getAdditionalECParameters() {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public DHParameterSpec getDHDefaultParameters(int v) {
    }

    @Override  // org.bouncycastle.jcajce.provider.config.ProviderConfiguration
    public ECParameterSpec getEcImplicitlyCa() {
    }

    void setParameter(String s, Object object0) {
        ThreadLocal threadLocal0;
        SecurityManager securityManager0 = System.getSecurityManager();
        if(s.equals("threadLocalEcImplicitlyCa")) {
            if(securityManager0 != null) {
                securityManager0.checkPermission(BouncyCastleProviderConfiguration.BC_EC_LOCAL_PERMISSION);
            }
            ECParameterSpec eCParameterSpec0 = ((object0 instanceof ECParameterSpec)) || object0 == null ? ((ECParameterSpec)object0) : EC5Util.convertSpec(((java.security.spec.ECParameterSpec)object0), false);
            if(eCParameterSpec0 == null) {
                threadLocal0 = this.ecThreadSpec;
                threadLocal0.remove();
                return;
            }
            this.ecThreadSpec.set(eCParameterSpec0);
            return;
        }
        if(s.equals("ecImplicitlyCa")) {
            if(securityManager0 != null) {
                securityManager0.checkPermission(BouncyCastleProviderConfiguration.BC_EC_PERMISSION);
            }
            if(!(object0 instanceof ECParameterSpec) && object0 != null) {
                this.ecImplicitCaParams = EC5Util.convertSpec(((java.security.spec.ECParameterSpec)object0), false);
                return;
            }
            this.ecImplicitCaParams = (ECParameterSpec)object0;
            return;
        }
        if(s.equals("threadLocalDhDefaultParams")) {
            if(securityManager0 != null) {
                securityManager0.checkPermission(BouncyCastleProviderConfiguration.BC_DH_LOCAL_PERMISSION);
            }
            if(!(object0 instanceof DHParameterSpec) && !(object0 instanceof DHParameterSpec[]) && object0 != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
            threadLocal0 = this.dhThreadSpec;
            if(object0 != null) {
                threadLocal0.set(object0);
                return;
            }
            threadLocal0.remove();
            return;
        }
        if(s.equals("DhDefaultParams")) {
            if(securityManager0 != null) {
                securityManager0.checkPermission(BouncyCastleProviderConfiguration.BC_DH_PERMISSION);
            }
            if(!(object0 instanceof DHParameterSpec) && !(object0 instanceof DHParameterSpec[]) && object0 != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
            }
            this.dhDefaultParams = object0;
            return;
        }
        if(s.equals("acceptableEcCurves")) {
            if(securityManager0 != null) {
                securityManager0.checkPermission(BouncyCastleProviderConfiguration.BC_EC_CURVE_PERMISSION);
            }
            this.acceptableNamedCurves = (Set)object0;
            return;
        }
        if(s.equals("additionalEcParameters")) {
            if(securityManager0 != null) {
                securityManager0.checkPermission(BouncyCastleProviderConfiguration.BC_ADDITIONAL_EC_CURVE_PERMISSION);
            }
            this.additionalECParameters = (Map)object0;
        }
    }
}

