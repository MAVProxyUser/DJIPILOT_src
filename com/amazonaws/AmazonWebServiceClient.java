package com.amazonaws;

import com.amazonaws.auth.Signer;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.handlers.RequestHandler;
import com.amazonaws.http.AmazonHttpClient;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics;
import java.net.URI;
import java.util.List;

public abstract class AmazonWebServiceClient {
    private static final String AMAZON;
    private static final String AWS;
    private static final Log LOG;
    public static final boolean LOGGING_AWS_REQUEST_METRIC;
    protected AmazonHttpClient client;
    protected ClientConfiguration clientConfiguration;
    protected volatile URI endpoint;
    protected volatile String endpointPrefix;
    private volatile Region region;
    protected final List requestHandler2s;
    private volatile String serviceName;
    private volatile Signer signer;
    private volatile String signerRegionOverride;
    protected int timeOffset;

    static {
        AmazonWebServiceClient.LOG = LogFactory.getLog(AmazonWebServiceClient.class);
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration0) {
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration0, HttpClient httpClient0, RequestMetricCollector requestMetricCollector0) {
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    public void addRequestHandler(RequestHandler2 requestHandler20) {
    }

    public void addRequestHandler(RequestHandler requestHandler0) {
    }

    private String computeServiceName() {
    }

    private Signer computeSignerByServiceRegion(String s, String s1, String s2, boolean z) {
    }

    private Signer computeSignerByURI(URI uRI0, String s, boolean z) {
    }

    @Deprecated
    protected void configSigner(String s, String s1) {
    }

    @Deprecated
    protected void configSigner(URI uRI0) {
    }

    protected final ExecutionContext createExecutionContext() {
    }

    protected ExecutionContext createExecutionContext(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    protected final ExecutionContext createExecutionContext(Request request0) {
    }

    protected final void endClientExecution(AWSRequestMetrics aWSRequestMetrics0, Request request0, Response response0) {
    }

    protected final void endClientExecution(AWSRequestMetrics aWSRequestMetrics0, Request request0, Response response0, boolean z) {
    }

    protected final RequestMetricCollector findRequestMetricCollector(Request request0) {
    }

    public String getEndpoint() {
    }

    public String getEndpointPrefix() {
    }

    public Regions getRegions() {
        synchronized(this) {
            return Regions.fromName(this.region.getName());
        }
    }

    public RequestMetricCollector getRequestMetricsCollector() {
    }

    protected String getServiceAbbreviation() {
    }

    public String getServiceName() {
    }

    protected String getServiceNameIntern() {
    }

    protected Signer getSigner() {
    }

    public Signer getSignerByURI(URI uRI0) {
    }

    public final String getSignerRegionOverride() {
    }

    public int getTimeOffset() {
    }

    protected static boolean isProfilingEnabled() {
    }

    private boolean isRMCEnabledAtClientOrSdkLevel() {
    }

    protected final boolean isRequestMetricsEnabled(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    public void removeRequestHandler(RequestHandler2 requestHandler20) {
    }

    public void removeRequestHandler(RequestHandler requestHandler0) {
    }

    protected RequestMetricCollector requestMetricCollector() {
    }

    public void setConfiguration(ClientConfiguration clientConfiguration0) {
    }

    public void setEndpoint(String s) {
    }

    public void setEndpoint(String s, String s1, String s2) {
    }

    public void setRegion(Region region0) {
    }

    public final void setServiceNameIntern(String s) {
    }

    public final void setSignerRegionOverride(String s) {
    }

    public void setTimeOffset(int v) {
    }

    public void shutdown() {
    }

    private URI toURI(String s) {
    }

    public AmazonWebServiceClient withTimeOffset(int v) {
    }
}

