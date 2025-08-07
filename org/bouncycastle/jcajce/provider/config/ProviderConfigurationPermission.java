package org.bouncycastle.jcajce.provider.config;

import java.security.BasicPermission;
import java.security.Permission;

public class ProviderConfigurationPermission extends BasicPermission {
    private static final int ACCEPTABLE_EC_CURVES;
    private static final String ACCEPTABLE_EC_CURVES_STR;
    private static final int ADDITIONAL_EC_PARAMETERS;
    private static final String ADDITIONAL_EC_PARAMETERS_STR;
    private static final int ALL;
    private static final String ALL_STR;
    private static final int DH_DEFAULT_PARAMS;
    private static final String DH_DEFAULT_PARAMS_STR;
    private static final int EC_IMPLICITLY_CA;
    private static final String EC_IMPLICITLY_CA_STR;
    private static final int THREAD_LOCAL_DH_DEFAULT_PARAMS;
    private static final String THREAD_LOCAL_DH_DEFAULT_PARAMS_STR;
    private static final int THREAD_LOCAL_EC_IMPLICITLY_CA;
    private static final String THREAD_LOCAL_EC_IMPLICITLY_CA_STR;
    private final String actions;
    private final int permissionMask;

    public ProviderConfigurationPermission(String s) {
    }

    public ProviderConfigurationPermission(String s, String s1) {
    }

    private int calculateMask(String s) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof ProviderConfigurationPermission) ? this.permissionMask == ((ProviderConfigurationPermission)object0).permissionMask && (this.getName().equals(((ProviderConfigurationPermission)object0).getName())) : false;
    }

    @Override
    public String getActions() {
        return this.actions;
    }

    @Override
    public int hashCode() {
        return this.getName().hashCode() + this.permissionMask;
    }

    @Override
    public boolean implies(Permission permission0) {
    }
}

