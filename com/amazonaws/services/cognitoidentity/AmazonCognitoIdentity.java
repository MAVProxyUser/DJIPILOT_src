package com.amazonaws.services.cognitoidentity;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.regions.Region;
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

public interface AmazonCognitoIdentity {
    CreateIdentityPoolResult createIdentityPool(CreateIdentityPoolRequest arg1) throws AmazonClientException, AmazonServiceException;

    DeleteIdentitiesResult deleteIdentities(DeleteIdentitiesRequest arg1) throws AmazonClientException, AmazonServiceException;

    void deleteIdentityPool(DeleteIdentityPoolRequest arg1) throws AmazonClientException, AmazonServiceException;

    DescribeIdentityResult describeIdentity(DescribeIdentityRequest arg1) throws AmazonClientException, AmazonServiceException;

    DescribeIdentityPoolResult describeIdentityPool(DescribeIdentityPoolRequest arg1) throws AmazonClientException, AmazonServiceException;

    ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest arg1);

    GetCredentialsForIdentityResult getCredentialsForIdentity(GetCredentialsForIdentityRequest arg1) throws AmazonClientException, AmazonServiceException;

    GetIdResult getId(GetIdRequest arg1) throws AmazonClientException, AmazonServiceException;

    GetIdentityPoolRolesResult getIdentityPoolRoles(GetIdentityPoolRolesRequest arg1) throws AmazonClientException, AmazonServiceException;

    GetOpenIdTokenResult getOpenIdToken(GetOpenIdTokenRequest arg1) throws AmazonClientException, AmazonServiceException;

    GetOpenIdTokenForDeveloperIdentityResult getOpenIdTokenForDeveloperIdentity(GetOpenIdTokenForDeveloperIdentityRequest arg1) throws AmazonClientException, AmazonServiceException;

    ListIdentitiesResult listIdentities(ListIdentitiesRequest arg1) throws AmazonClientException, AmazonServiceException;

    ListIdentityPoolsResult listIdentityPools(ListIdentityPoolsRequest arg1) throws AmazonClientException, AmazonServiceException;

    ListTagsForResourceResult listTagsForResource(ListTagsForResourceRequest arg1) throws AmazonClientException, AmazonServiceException;

    LookupDeveloperIdentityResult lookupDeveloperIdentity(LookupDeveloperIdentityRequest arg1) throws AmazonClientException, AmazonServiceException;

    MergeDeveloperIdentitiesResult mergeDeveloperIdentities(MergeDeveloperIdentitiesRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setEndpoint(String arg1) throws IllegalArgumentException;

    void setIdentityPoolRoles(SetIdentityPoolRolesRequest arg1) throws AmazonClientException, AmazonServiceException;

    void setRegion(Region arg1) throws IllegalArgumentException;

    void shutdown();

    TagResourceResult tagResource(TagResourceRequest arg1) throws AmazonClientException, AmazonServiceException;

    void unlinkDeveloperIdentity(UnlinkDeveloperIdentityRequest arg1) throws AmazonClientException, AmazonServiceException;

    void unlinkIdentity(UnlinkIdentityRequest arg1) throws AmazonClientException, AmazonServiceException;

    UntagResourceResult untagResource(UntagResourceRequest arg1) throws AmazonClientException, AmazonServiceException;

    UpdateIdentityPoolResult updateIdentityPool(UpdateIdentityPoolRequest arg1) throws AmazonClientException, AmazonServiceException;
}

