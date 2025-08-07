package com.amazonaws.auth;

import android.content.Context;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.logging.Log;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import java.util.Map;

public class CognitoCachingCredentialsProvider extends CognitoCredentialsProvider {
    private static final String AK_KEY;
    private static final String AWS_KEY_VALUE_STORE_NAMESPACE_IDENTIFIER;
    private static final String EXP_KEY;
    private static final String ID_KEY;
    private static final Log LOG;
    private static final String SK_KEY;
    private static final String ST_KEY;
    private static final String USER_AGENT;
    AWSKeyValueStore awsKeyValueStore;
    private String identityId;
    private boolean isPersistenceEnabled;
    private final IdentityChangedListener listener;
    volatile boolean needIdentityRefresh;

    static {
    }

    public CognitoCachingCredentialsProvider(Context context0, AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, Regions regions0) {
        super(aWSCognitoIdentityProvider0, regions0);
        this.needIdentityRefresh = false;
        this.listener = new IdentityChangedListener() {
            @Override  // com.amazonaws.auth.IdentityChangedListener
            public void identityChanged(String s, String s1) {
            }
        };
        this.isPersistenceEnabled = true;
        if(context0 != null) {
            this.initialize(context0);
            return;
        }
        throw new IllegalArgumentException("context can\'t be null");
    }

    public CognitoCachingCredentialsProvider(Context context0, AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, Regions regions0, ClientConfiguration clientConfiguration0) {
    }

    public CognitoCachingCredentialsProvider(Context context0, AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, String s, String s1) {
    }

    public CognitoCachingCredentialsProvider(Context context0, AWSCognitoIdentityProvider aWSCognitoIdentityProvider0, String s, String s1, AWSSecurityTokenService aWSSecurityTokenService0) {
        super(aWSCognitoIdentityProvider0, s, s1, aWSSecurityTokenService0);
        this.needIdentityRefresh = false;
        this.listener = new IdentityChangedListener() {
            @Override  // com.amazonaws.auth.IdentityChangedListener
            public void identityChanged(String s, String s1) {
            }
        };
        this.isPersistenceEnabled = true;
        if(context0 != null) {
            this.initialize(context0);
            return;
        }
        throw new IllegalArgumentException("context can\'t be null");
    }

    public CognitoCachingCredentialsProvider(Context context0, AWSConfiguration aWSConfiguration0) {
    }

    public CognitoCachingCredentialsProvider(Context context0, String s, Regions regions0) {
        super(s, regions0);
        this.needIdentityRefresh = false;
        this.listener = new IdentityChangedListener() {
            @Override  // com.amazonaws.auth.IdentityChangedListener
            public void identityChanged(String s, String s1) {
            }
        };
        this.isPersistenceEnabled = true;
        if(context0 != null) {
            this.initialize(context0);
            return;
        }
        throw new IllegalArgumentException("context can\'t be null");
    }

    public CognitoCachingCredentialsProvider(Context context0, String s, Regions regions0, ClientConfiguration clientConfiguration0) {
        super(s, regions0, clientConfiguration0);
        this.needIdentityRefresh = false;
        this.listener = new IdentityChangedListener() {
            @Override  // com.amazonaws.auth.IdentityChangedListener
            public void identityChanged(String s, String s1) {
            }
        };
        this.isPersistenceEnabled = true;
        if(context0 != null) {
            this.initialize(context0);
            return;
        }
        throw new IllegalArgumentException("context can\'t be null");
    }

    public CognitoCachingCredentialsProvider(Context context0, String s, String s1, String s2, String s3, Regions regions0) {
    }

    public CognitoCachingCredentialsProvider(Context context0, String s, String s1, String s2, String s3, Regions regions0, ClientConfiguration clientConfiguration0) {
    }

    public CognitoCachingCredentialsProvider(Context context0, String s, String s1, String s2, String s3, AmazonCognitoIdentityClient amazonCognitoIdentityClient0, AWSSecurityTokenService aWSSecurityTokenService0) {
    }

    static Log access$000() {
        return CognitoCachingCredentialsProvider.LOG;
    }

    static void access$100(CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider0, String s) {
    }

    private void checkUpgrade() {
        if(this.awsKeyValueStore.contains("identityId")) {
            CognitoCachingCredentialsProvider.LOG.info("Identity id without namespace is detected. It will be saved under new namespace.");
            String s = this.awsKeyValueStore.get("identityId");
            this.awsKeyValueStore.clear();
            this.awsKeyValueStore.put(this.namespace(CognitoCachingCredentialsProvider.ID_KEY), s);
        }
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public void clear() {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public void clearCredentials() {
    }

    public String getCachedIdentityId() {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public AWSCredentials getCredentials() {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public AWSSessionCredentials getCredentials() {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public String getIdentityId() {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    protected String getUserAgent() {
    }

    private boolean hasCredentials() {
    }

    private void initialize(Context context0) {
    }

    private void loadCachedCredentials() {
    }

    private String namespace(String s) {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public void refresh() {
    }

    private void saveCredentials(AWSSessionCredentials aWSSessionCredentials0, long v) {
    }

    private void saveIdentityId(String s) {
    }

    @Override  // com.amazonaws.auth.CognitoCredentialsProvider
    public void setLogins(Map map0) {
    }

    public void setPersistenceEnabled(boolean z) {
    }
}

