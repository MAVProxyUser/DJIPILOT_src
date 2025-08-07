package com.amazonaws.services.kms;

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
import com.amazonaws.http.JsonResponseHandler;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.services.kms.model.CancelKeyDeletionRequest;
import com.amazonaws.services.kms.model.CancelKeyDeletionResult;
import com.amazonaws.services.kms.model.ConnectCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.ConnectCustomKeyStoreResult;
import com.amazonaws.services.kms.model.CreateAliasRequest;
import com.amazonaws.services.kms.model.CreateCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.CreateCustomKeyStoreResult;
import com.amazonaws.services.kms.model.CreateGrantRequest;
import com.amazonaws.services.kms.model.CreateGrantResult;
import com.amazonaws.services.kms.model.CreateKeyRequest;
import com.amazonaws.services.kms.model.CreateKeyResult;
import com.amazonaws.services.kms.model.DecryptRequest;
import com.amazonaws.services.kms.model.DecryptResult;
import com.amazonaws.services.kms.model.DeleteAliasRequest;
import com.amazonaws.services.kms.model.DeleteCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.DeleteCustomKeyStoreResult;
import com.amazonaws.services.kms.model.DeleteImportedKeyMaterialRequest;
import com.amazonaws.services.kms.model.DescribeCustomKeyStoresRequest;
import com.amazonaws.services.kms.model.DescribeCustomKeyStoresResult;
import com.amazonaws.services.kms.model.DescribeKeyRequest;
import com.amazonaws.services.kms.model.DescribeKeyResult;
import com.amazonaws.services.kms.model.DisableKeyRequest;
import com.amazonaws.services.kms.model.DisableKeyRotationRequest;
import com.amazonaws.services.kms.model.DisconnectCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.DisconnectCustomKeyStoreResult;
import com.amazonaws.services.kms.model.EnableKeyRequest;
import com.amazonaws.services.kms.model.EnableKeyRotationRequest;
import com.amazonaws.services.kms.model.EncryptRequest;
import com.amazonaws.services.kms.model.EncryptResult;
import com.amazonaws.services.kms.model.GenerateDataKeyPairRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyPairResult;
import com.amazonaws.services.kms.model.GenerateDataKeyPairWithoutPlaintextRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyPairWithoutPlaintextResult;
import com.amazonaws.services.kms.model.GenerateDataKeyRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyResult;
import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextResult;
import com.amazonaws.services.kms.model.GenerateRandomRequest;
import com.amazonaws.services.kms.model.GenerateRandomResult;
import com.amazonaws.services.kms.model.GetKeyPolicyRequest;
import com.amazonaws.services.kms.model.GetKeyPolicyResult;
import com.amazonaws.services.kms.model.GetKeyRotationStatusRequest;
import com.amazonaws.services.kms.model.GetKeyRotationStatusResult;
import com.amazonaws.services.kms.model.GetParametersForImportRequest;
import com.amazonaws.services.kms.model.GetParametersForImportResult;
import com.amazonaws.services.kms.model.GetPublicKeyRequest;
import com.amazonaws.services.kms.model.GetPublicKeyResult;
import com.amazonaws.services.kms.model.ImportKeyMaterialRequest;
import com.amazonaws.services.kms.model.ImportKeyMaterialResult;
import com.amazonaws.services.kms.model.ListAliasesRequest;
import com.amazonaws.services.kms.model.ListAliasesResult;
import com.amazonaws.services.kms.model.ListGrantsRequest;
import com.amazonaws.services.kms.model.ListGrantsResult;
import com.amazonaws.services.kms.model.ListKeyPoliciesRequest;
import com.amazonaws.services.kms.model.ListKeyPoliciesResult;
import com.amazonaws.services.kms.model.ListKeysRequest;
import com.amazonaws.services.kms.model.ListKeysResult;
import com.amazonaws.services.kms.model.ListResourceTagsRequest;
import com.amazonaws.services.kms.model.ListResourceTagsResult;
import com.amazonaws.services.kms.model.ListRetirableGrantsRequest;
import com.amazonaws.services.kms.model.ListRetirableGrantsResult;
import com.amazonaws.services.kms.model.PutKeyPolicyRequest;
import com.amazonaws.services.kms.model.ReEncryptRequest;
import com.amazonaws.services.kms.model.ReEncryptResult;
import com.amazonaws.services.kms.model.RetireGrantRequest;
import com.amazonaws.services.kms.model.RevokeGrantRequest;
import com.amazonaws.services.kms.model.ScheduleKeyDeletionRequest;
import com.amazonaws.services.kms.model.ScheduleKeyDeletionResult;
import com.amazonaws.services.kms.model.SignRequest;
import com.amazonaws.services.kms.model.SignResult;
import com.amazonaws.services.kms.model.TagResourceRequest;
import com.amazonaws.services.kms.model.UntagResourceRequest;
import com.amazonaws.services.kms.model.UpdateAliasRequest;
import com.amazonaws.services.kms.model.UpdateCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.UpdateCustomKeyStoreResult;
import com.amazonaws.services.kms.model.UpdateKeyDescriptionRequest;
import com.amazonaws.services.kms.model.VerifyRequest;
import com.amazonaws.services.kms.model.VerifyResult;
import com.amazonaws.services.kms.model.transform.DeleteImportedKeyMaterialRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyPairRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyPairResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListRetirableGrantsRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListRetirableGrantsResultJsonUnmarshaller;
import com.amazonaws.util.AWSRequestMetrics.Field;
import com.amazonaws.util.AWSRequestMetrics;
import java.util.List;

public class AWSKMSClient extends AmazonWebServiceClient implements AWSKMS {
    private AWSCredentialsProvider awsCredentialsProvider;
    protected List jsonErrorUnmarshallers;

    public AWSKMSClient() {
    }

    @Deprecated
    public AWSKMSClient(ClientConfiguration clientConfiguration0) {
        this(new DefaultAWSCredentialsProviderChain(), clientConfiguration0);
    }

    public AWSKMSClient(AWSCredentials aWSCredentials0) {
        this(aWSCredentials0, new ClientConfiguration());
    }

    public AWSKMSClient(AWSCredentials aWSCredentials0, ClientConfiguration clientConfiguration0) {
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider0) {
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0) {
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider0, ClientConfiguration clientConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    private static ClientConfiguration adjustClientConfiguration(ClientConfiguration clientConfiguration0) {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public CancelKeyDeletionResult cancelKeyDeletion(CancelKeyDeletionRequest cancelKeyDeletionRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ConnectCustomKeyStoreResult connectCustomKeyStore(ConnectCustomKeyStoreRequest connectCustomKeyStoreRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void createAlias(CreateAliasRequest createAliasRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public CreateCustomKeyStoreResult createCustomKeyStore(CreateCustomKeyStoreRequest createCustomKeyStoreRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public CreateGrantResult createGrant(CreateGrantRequest createGrantRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public CreateKeyResult createKey() throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public CreateKeyResult createKey(CreateKeyRequest createKeyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public DecryptResult decrypt(DecryptRequest decryptRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void deleteAlias(DeleteAliasRequest deleteAliasRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public DeleteCustomKeyStoreResult deleteCustomKeyStore(DeleteCustomKeyStoreRequest deleteCustomKeyStoreRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void deleteImportedKeyMaterial(DeleteImportedKeyMaterialRequest deleteImportedKeyMaterialRequest0) throws AmazonServiceException, AmazonClientException {
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(deleteImportedKeyMaterialRequest0);
        AWSRequestMetrics aWSRequestMetrics0 = executionContext0.getAwsRequestMetrics();
        aWSRequestMetrics0.startEvent(Field.ClientExecuteTime);
        try {
            aWSRequestMetrics0.startEvent(Field.RequestMarshallTime);
        }
        catch(Throwable throwable0) {
            request0 = null;
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, null, true);
            throw throwable0;
        }
        try {
            request0 = new DeleteImportedKeyMaterialRequestMarshaller().marshall(deleteImportedKeyMaterialRequest0);
        }
        catch(Throwable throwable1) {
            request0 = null;
            goto label_17;
        }
        try {
            request0.setAWSRequestMetrics(aWSRequestMetrics0);
            goto label_19;
        }
        catch(Throwable throwable1) {
        }
        try {
        label_17:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            throw throwable1;
        label_19:
            aWSRequestMetrics0.endEvent(Field.RequestMarshallTime);
            this.invoke(request0, new JsonResponseHandler(null), executionContext0);
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, null, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, null, true);
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public DescribeCustomKeyStoresResult describeCustomKeyStores(DescribeCustomKeyStoresRequest describeCustomKeyStoresRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public DescribeKeyResult describeKey(DescribeKeyRequest describeKeyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void disableKey(DisableKeyRequest disableKeyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void disableKeyRotation(DisableKeyRotationRequest disableKeyRotationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public DisconnectCustomKeyStoreResult disconnectCustomKeyStore(DisconnectCustomKeyStoreRequest disconnectCustomKeyStoreRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void enableKey(EnableKeyRequest enableKeyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void enableKeyRotation(EnableKeyRotationRequest enableKeyRotationRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public EncryptResult encrypt(EncryptRequest encryptRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GenerateDataKeyResult generateDataKey(GenerateDataKeyRequest generateDataKeyRequest0) throws AmazonServiceException, AmazonClientException {
        GenerateDataKeyResult generateDataKeyResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(generateDataKeyRequest0);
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
            request0 = new GenerateDataKeyRequestMarshaller().marshall(generateDataKeyRequest0);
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
            response0 = this.invoke(request0, new JsonResponseHandler(new GenerateDataKeyResultJsonUnmarshaller()), executionContext0);
            generateDataKeyResult0 = (GenerateDataKeyResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return generateDataKeyResult0;
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GenerateDataKeyPairResult generateDataKeyPair(GenerateDataKeyPairRequest generateDataKeyPairRequest0) throws AmazonServiceException, AmazonClientException {
        GenerateDataKeyPairResult generateDataKeyPairResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(generateDataKeyPairRequest0);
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
            request0 = new GenerateDataKeyPairRequestMarshaller().marshall(generateDataKeyPairRequest0);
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
            response0 = this.invoke(request0, new JsonResponseHandler(new GenerateDataKeyPairResultJsonUnmarshaller()), executionContext0);
            generateDataKeyPairResult0 = (GenerateDataKeyPairResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return generateDataKeyPairResult0;
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GenerateDataKeyPairWithoutPlaintextResult generateDataKeyPairWithoutPlaintext(GenerateDataKeyPairWithoutPlaintextRequest generateDataKeyPairWithoutPlaintextRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GenerateDataKeyWithoutPlaintextResult generateDataKeyWithoutPlaintext(GenerateDataKeyWithoutPlaintextRequest generateDataKeyWithoutPlaintextRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GenerateRandomResult generateRandom() throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GenerateRandomResult generateRandom(GenerateRandomRequest generateRandomRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GetKeyPolicyResult getKeyPolicy(GetKeyPolicyRequest getKeyPolicyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GetKeyRotationStatusResult getKeyRotationStatus(GetKeyRotationStatusRequest getKeyRotationStatusRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GetParametersForImportResult getParametersForImport(GetParametersForImportRequest getParametersForImportRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public GetPublicKeyResult getPublicKey(GetPublicKeyRequest getPublicKeyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ImportKeyMaterialResult importKeyMaterial(ImportKeyMaterialRequest importKeyMaterialRequest0) throws AmazonServiceException, AmazonClientException {
    }

    private void init() {
    }

    private Response invoke(Request request0, HttpResponseHandler httpResponseHandler0, ExecutionContext executionContext0) {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListAliasesResult listAliases() throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListAliasesResult listAliases(ListAliasesRequest listAliasesRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListGrantsResult listGrants(ListGrantsRequest listGrantsRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListKeyPoliciesResult listKeyPolicies(ListKeyPoliciesRequest listKeyPoliciesRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListKeysResult listKeys() throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListKeysResult listKeys(ListKeysRequest listKeysRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListResourceTagsResult listResourceTags(ListResourceTagsRequest listResourceTagsRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ListRetirableGrantsResult listRetirableGrants(ListRetirableGrantsRequest listRetirableGrantsRequest0) throws AmazonServiceException, AmazonClientException {
        ListRetirableGrantsResult listRetirableGrantsResult0;
        Request request0;
        ExecutionContext executionContext0 = this.createExecutionContext(listRetirableGrantsRequest0);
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
            request0 = new ListRetirableGrantsRequestMarshaller().marshall(listRetirableGrantsRequest0);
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
            response0 = this.invoke(request0, new JsonResponseHandler(new ListRetirableGrantsResultJsonUnmarshaller()), executionContext0);
            listRetirableGrantsResult0 = (ListRetirableGrantsResult)response0.getAwsResponse();
        }
        catch(Throwable throwable0) {
            aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
            this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
            throw throwable0;
        }
        aWSRequestMetrics0.endEvent(Field.ClientExecuteTime);
        this.endClientExecution(aWSRequestMetrics0, request0, response0, true);
        return listRetirableGrantsResult0;
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void putKeyPolicy(PutKeyPolicyRequest putKeyPolicyRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ReEncryptResult reEncrypt(ReEncryptRequest reEncryptRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void retireGrant() throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void retireGrant(RetireGrantRequest retireGrantRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void revokeGrant(RevokeGrantRequest revokeGrantRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public ScheduleKeyDeletionResult scheduleKeyDeletion(ScheduleKeyDeletionRequest scheduleKeyDeletionRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public SignResult sign(SignRequest signRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void tagResource(TagResourceRequest tagResourceRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void untagResource(UntagResourceRequest untagResourceRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void updateAlias(UpdateAliasRequest updateAliasRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public UpdateCustomKeyStoreResult updateCustomKeyStore(UpdateCustomKeyStoreRequest updateCustomKeyStoreRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public void updateKeyDescription(UpdateKeyDescriptionRequest updateKeyDescriptionRequest0) throws AmazonServiceException, AmazonClientException {
    }

    @Override  // com.amazonaws.services.kms.AWSKMS
    public VerifyResult verify(VerifyRequest verifyRequest0) throws AmazonServiceException, AmazonClientException {
    }
}

