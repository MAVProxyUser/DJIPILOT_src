package com.amazonaws.services.cognitoidentity;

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
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.http.JsonErrorResponseHandler;
import com.amazonaws.http.JsonResponseHandler;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolResult;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesRequest;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesResult;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityPoolResult;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityResult;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityResult;
import com.amazonaws.services.cognitoidentity.model.GetIdRequest;
import com.amazonaws.services.cognitoidentity.model.GetIdResult;
import com.amazonaws.services.cognitoidentity.model.GetIdentityPoolRolesRequest;
import com.amazonaws.services.cognitoidentity.model.GetIdentityPoolRolesResult;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenForDeveloperIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenForDeveloperIdentityResult;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenRequest;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenResult;
import com.amazonaws.services.cognitoidentity.model.ListIdentitiesRequest;
import com.amazonaws.services.cognitoidentity.model.ListIdentitiesResult;
import com.amazonaws.services.cognitoidentity.model.ListIdentityPoolsRequest;
import com.amazonaws.services.cognitoidentity.model.ListIdentityPoolsResult;
import com.amazonaws.services.cognitoidentity.model.ListTagsForResourceRequest;
import com.amazonaws.services.cognitoidentity.model.ListTagsForResourceResult;
import com.amazonaws.services.cognitoidentity.model.LookupDeveloperIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.LookupDeveloperIdentityResult;
import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesRequest;
import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesResult;
import com.amazonaws.services.cognitoidentity.model.SetIdentityPoolRolesRequest;
import com.amazonaws.services.cognitoidentity.model.TagResourceRequest;
import com.amazonaws.services.cognitoidentity.model.TagResourceResult;
import com.amazonaws.services.cognitoidentity.model.UnlinkDeveloperIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.UnlinkIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.UntagResourceRequest;
import com.amazonaws.services.cognitoidentity.model.UntagResourceResult;
import com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolResult;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdentityPoolRolesRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdentityPoolRolesResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.LookupDeveloperIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.LookupDeveloperIdentityResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UntagResourceRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UntagResourceResultJsonUnmarshaller;
import com.amazonaws.util.AWSRequestMetrics.Field;
import com.amazonaws.util.AWSRequestMetrics;
import java.util.List;

public class AmazonCognitoIdentityClient extends AmazonWebServiceClient implements AmazonCognitoIdentity {
    private AWSCredentialsProvider awsCredentialsProvider;
    protected List jsonErrorUnmarshallers;

    @Deprecated
    public AmazonCognitoIdentityClient() {
        this(new DefaultAWSCredentialsProviderChain(), new ClientConfiguration());
    }

    public AmazonCognitoIdentityClient(ClientConfiguration clientConfiguration0) {
    }

    public AmazonCognitoIdentityClient(AWSCredentials aWSCredentials0) {
    }

    public AmazonCognitoIdentityClient(AWSCredentials aWSCredentials0, ClientConfiguration clientConfiguration0) {
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider0) {
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0) {
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    @Deprecated
    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, RequestMetricCollector requestMetricCollector0) {
        super(AmazonCognitoIdentityClient.adjustClientConfiguration(clientConfiguration0), requestMetricCollector0);
        this.awsCredentialsProvider = aWSCredentialsProvider0;
        this.init();
    }

    private static ClientConfiguration adjustClientConfiguration(ClientConfiguration clientConfiguration0) {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public CreateIdentityPoolResult createIdentityPool(CreateIdentityPoolRequest createIdentityPoolRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public DeleteIdentitiesResult deleteIdentities(DeleteIdentitiesRequest deleteIdentitiesRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public void deleteIdentityPool(DeleteIdentityPoolRequest deleteIdentityPoolRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public DescribeIdentityResult describeIdentity(DescribeIdentityRequest describeIdentityRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public DescribeIdentityPoolResult describeIdentityPool(DescribeIdentityPoolRequest describeIdentityPoolRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    @Deprecated
    public ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest0) {
        return null;
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public GetCredentialsForIdentityResult getCredentialsForIdentity(GetCredentialsForIdentityRequest getCredentialsForIdentityRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public GetIdResult getId(GetIdRequest getIdRequest0) throws AmazonServiceException, AmazonClientException {
        GetIdResult getIdResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(getIdRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            aWSRequestMetrics0.startEvent(Field.RequestMarshallTime);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        try {
            request0 = new GetIdRequestMarshaller().marshall(getIdRequest0);
        }
        catch(Throwable throwable1) {
            request0 = null;
            goto label_18;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_18:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            throw throwable1;
        label_20:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            response0 = this.invoke(request0, new JsonResponseHandler(new GetIdResultJsonUnmarshaller()), executionContext0);
            getIdResult0 = (GetIdResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return getIdResult0;
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public GetIdentityPoolRolesResult getIdentityPoolRoles(GetIdentityPoolRolesRequest getIdentityPoolRolesRequest0) throws AmazonServiceException, AmazonClientException {
        GetIdentityPoolRolesResult getIdentityPoolRolesResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(getIdentityPoolRolesRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            aWSRequestMetrics0.startEvent(Field.RequestMarshallTime);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        try {
            request0 = new GetIdentityPoolRolesRequestMarshaller().marshall(getIdentityPoolRolesRequest0);
        }
        catch(Throwable throwable1) {
            request0 = null;
            goto label_18;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_18:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            throw throwable1;
        label_20:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            response0 = this.invoke(request0, new JsonResponseHandler(new GetIdentityPoolRolesResultJsonUnmarshaller()), executionContext0);
            getIdentityPoolRolesResult0 = (GetIdentityPoolRolesResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return getIdentityPoolRolesResult0;
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public GetOpenIdTokenResult getOpenIdToken(GetOpenIdTokenRequest getOpenIdTokenRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public GetOpenIdTokenForDeveloperIdentityResult getOpenIdTokenForDeveloperIdentity(GetOpenIdTokenForDeveloperIdentityRequest getOpenIdTokenForDeveloperIdentityRequest0) throws AmazonServiceException, AmazonClientException {
    }

    private void init() {
    }

    private Response invoke(Request request0, HttpResponseHandler httpResponseHandler0, ExecutionContext executionContext0) {
        AWSCredentials aWSCredentials0;
        request0.setEndpoint(this.endpoint);
        request0.setTimeOffset(this.timeOffset);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.CredentialsRequestTime);
        try {
            aWSCredentials0 = this.awsCredentialsProvider.getCredentials();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.CredentialsRequestTime);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.CredentialsRequestTime);
        AmazonWebServiceRequest amazonWebServiceRequest0 = request0.getOriginalRequest();
        if(amazonWebServiceRequest0 != null && amazonWebServiceRequest0.getRequestCredentials() != null) {
            aWSCredentials0 = amazonWebServiceRequest0.getRequestCredentials();
        }
        executionContext0.setCredentials(aWSCredentials0);
        JsonErrorResponseHandler jsonErrorResponseHandler0 = new JsonErrorResponseHandler(this.jsonErrorUnmarshallers);
        return this.client.execute(request0, httpResponseHandler0, jsonErrorResponseHandler0, executionContext0);
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public ListIdentitiesResult listIdentities(ListIdentitiesRequest listIdentitiesRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public ListIdentityPoolsResult listIdentityPools(ListIdentityPoolsRequest listIdentityPoolsRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public ListTagsForResourceResult listTagsForResource(ListTagsForResourceRequest listTagsForResourceRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public LookupDeveloperIdentityResult lookupDeveloperIdentity(LookupDeveloperIdentityRequest lookupDeveloperIdentityRequest0) throws AmazonServiceException, AmazonClientException {
        LookupDeveloperIdentityResult lookupDeveloperIdentityResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(lookupDeveloperIdentityRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            aWSRequestMetrics0.startEvent(Field.RequestMarshallTime);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        try {
            request0 = new LookupDeveloperIdentityRequestMarshaller().marshall(lookupDeveloperIdentityRequest0);
        }
        catch(Throwable throwable1) {
            request0 = null;
            goto label_18;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_18:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            throw throwable1;
        label_20:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            response0 = this.invoke(request0, new JsonResponseHandler(new LookupDeveloperIdentityResultJsonUnmarshaller()), executionContext0);
            lookupDeveloperIdentityResult0 = (LookupDeveloperIdentityResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return lookupDeveloperIdentityResult0;
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public MergeDeveloperIdentitiesResult mergeDeveloperIdentities(MergeDeveloperIdentitiesRequest mergeDeveloperIdentitiesRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public void setIdentityPoolRoles(SetIdentityPoolRolesRequest setIdentityPoolRolesRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public TagResourceResult tagResource(TagResourceRequest tagResourceRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public void unlinkDeveloperIdentity(UnlinkDeveloperIdentityRequest unlinkDeveloperIdentityRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public void unlinkIdentity(UnlinkIdentityRequest unlinkIdentityRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public UntagResourceResult untagResource(UntagResourceRequest untagResourceRequest0) throws AmazonServiceException, AmazonClientException {
        UntagResourceResult untagResourceResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(untagResourceRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        Response response0 = null;
        try {
            aWSRequestMetrics0.startEvent(Field.RequestMarshallTime);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        try {
            request0 = new UntagResourceRequestMarshaller().marshall(untagResourceRequest0);
        }
        catch(Throwable throwable1) {
            request0 = null;
            goto label_18;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_18:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            throw throwable1;
        label_20:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            response0 = this.invoke(request0, new JsonResponseHandler(new UntagResourceResultJsonUnmarshaller()), executionContext0);
            untagResourceResult0 = (UntagResourceResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return untagResourceResult0;
    }

    @Override  // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    public UpdateIdentityPoolResult updateIdentityPool(UpdateIdentityPoolRequest updateIdentityPoolRequest0) throws AmazonServiceException, AmazonClientException {
    }
}

