package com.amazonaws.services.securitytoken;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.services.securitytoken.model.AssumeRoleRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleResult;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLResult;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityResult;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageRequest;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageResult;
import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoRequest;
import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoResult;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityRequest;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityResult;
import com.amazonaws.services.securitytoken.model.GetFederationTokenRequest;
import com.amazonaws.services.securitytoken.model.GetFederationTokenResult;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;
import com.amazonaws.services.securitytoken.model.GetSessionTokenResult;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleWithWebIdentityRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleWithWebIdentityResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.DecodeAuthorizationMessageRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.DecodeAuthorizationMessageResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetAccessKeyInfoRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetAccessKeyInfoResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetFederationTokenRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetFederationTokenResultStaxUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.AWSRequestMetrics.Field;
import com.amazonaws.util.AWSRequestMetrics;
import java.util.ArrayList;
import java.util.List;

public class AWSSecurityTokenServiceClient extends AmazonWebServiceClient implements AWSSecurityTokenService {
    private AWSCredentialsProvider awsCredentialsProvider;
    protected final List exceptionUnmarshallers;

    public AWSSecurityTokenServiceClient() {
    }

    public AWSSecurityTokenServiceClient(ClientConfiguration clientConfiguration0) {
    }

    public AWSSecurityTokenServiceClient(AWSCredentials aWSCredentials0) {
    }

    public AWSSecurityTokenServiceClient(AWSCredentials aWSCredentials0, ClientConfiguration clientConfiguration0) {
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider0) {
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0) {
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
        super(AWSSecurityTokenServiceClient.adjustClientConfiguration(clientConfiguration0), httpClient0);
        this.exceptionUnmarshallers = new ArrayList();
        this.awsCredentialsProvider = aWSCredentialsProvider0;
        this.init();
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    private static ClientConfiguration adjustClientConfiguration(ClientConfiguration clientConfiguration0) {
        return clientConfiguration0;
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public AssumeRoleResult assumeRole(AssumeRoleRequest assumeRoleRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public AssumeRoleWithSAMLResult assumeRoleWithSAML(AssumeRoleWithSAMLRequest assumeRoleWithSAMLRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public AssumeRoleWithWebIdentityResult assumeRoleWithWebIdentity(AssumeRoleWithWebIdentityRequest assumeRoleWithWebIdentityRequest0) throws AmazonServiceException, AmazonClientException {
        AssumeRoleWithWebIdentityResult assumeRoleWithWebIdentityResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(assumeRoleWithWebIdentityRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            request0 = new AssumeRoleWithWebIdentityRequestMarshaller().marshall(assumeRoleWithWebIdentityRequest0);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            response0 = this.invoke(request0, new AssumeRoleWithWebIdentityResultStaxUnmarshaller(), executionContext0);
            assumeRoleWithWebIdentityResult0 = (AssumeRoleWithWebIdentityResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0);
        return assumeRoleWithWebIdentityResult0;
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public DecodeAuthorizationMessageResult decodeAuthorizationMessage(DecodeAuthorizationMessageRequest decodeAuthorizationMessageRequest0) throws AmazonServiceException, AmazonClientException {
        DecodeAuthorizationMessageResult decodeAuthorizationMessageResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(decodeAuthorizationMessageRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            request0 = new DecodeAuthorizationMessageRequestMarshaller().marshall(decodeAuthorizationMessageRequest0);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            response0 = this.invoke(request0, new DecodeAuthorizationMessageResultStaxUnmarshaller(), executionContext0);
            decodeAuthorizationMessageResult0 = (DecodeAuthorizationMessageResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0);
        return decodeAuthorizationMessageResult0;
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public GetAccessKeyInfoResult getAccessKeyInfo(GetAccessKeyInfoRequest getAccessKeyInfoRequest0) throws AmazonServiceException, AmazonClientException {
        GetAccessKeyInfoResult getAccessKeyInfoResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(getAccessKeyInfoRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            request0 = new GetAccessKeyInfoRequestMarshaller().marshall(getAccessKeyInfoRequest0);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            response0 = this.invoke(request0, new GetAccessKeyInfoResultStaxUnmarshaller(), executionContext0);
            getAccessKeyInfoResult0 = (GetAccessKeyInfoResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0);
        return getAccessKeyInfoResult0;
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    @Deprecated
    public ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest0) {
        return null;
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public GetCallerIdentityResult getCallerIdentity() throws AmazonServiceException, AmazonClientException {
        return this.getCallerIdentity(new GetCallerIdentityRequest());
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public GetCallerIdentityResult getCallerIdentity(GetCallerIdentityRequest getCallerIdentityRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public GetFederationTokenResult getFederationToken(GetFederationTokenRequest getFederationTokenRequest0) throws AmazonServiceException, AmazonClientException {
        GetFederationTokenResult getFederationTokenResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(getFederationTokenRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            request0 = new GetFederationTokenRequestMarshaller().marshall(getFederationTokenRequest0);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            response0 = this.invoke(request0, new GetFederationTokenResultStaxUnmarshaller(), executionContext0);
            getFederationTokenResult0 = (GetFederationTokenResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0);
        return getFederationTokenResult0;
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public GetSessionTokenResult getSessionToken() throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    public GetSessionTokenResult getSessionToken(GetSessionTokenRequest getSessionTokenRequest0) throws AmazonServiceException, AmazonClientException {
    }

    private void init() {
    }

    private Response invoke(Request request0, Unmarshaller unmarshaller0, ExecutionContext executionContext0) {
    }
}

