package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.logging.Log;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.TimingInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class AmazonHttpClient {
    private static final String HEADER_SDK_RETRY_INFO;
    private static final String HEADER_SDK_TRANSACTION_ID;
    private static final String HEADER_USER_AGENT;
    private static final int HTTP_STATUS_MULTIPLE_CHOICES;
    private static final int HTTP_STATUS_OK;
    private static final int HTTP_STATUS_REQ_TOO_LONG;
    private static final int HTTP_STATUS_SERVICE_UNAVAILABLE;
    private static final int HTTP_STATUS_TEMP_REDIRECT;
    private static final Log REQUEST_LOG;
    private static final int TIME_MILLISEC;
    final ClientConfiguration config;
    final HttpClient httpClient;
    static final Log log;
    private final HttpRequestFactory requestFactory;
    private final RequestMetricCollector requestMetricCollector;

    static {
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration0) {
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration0, HttpClient httpClient0) {
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration0, HttpClient httpClient0, RequestMetricCollector requestMetricCollector0) {
        this.requestFactory = new HttpRequestFactory();
        this.config = clientConfiguration0;
        this.httpClient = httpClient0;
        this.requestMetricCollector = requestMetricCollector0;
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration0, RequestMetricCollector requestMetricCollector0) {
    }

    void afterError(Request request0, Response response0, List list0, AmazonClientException amazonClientException0) {
    }

    void afterResponse(Request request0, List list0, Response response0, TimingInfo timingInfo0) {
        for(Object object0: list0) {
            ((RequestHandler2)object0).afterResponse(request0, response0);
        }
    }

    static String createUserAgentString(String s, String s1) {
    }

    public Response execute(Request request0, HttpResponseHandler httpResponseHandler0, HttpResponseHandler httpResponseHandler1, ExecutionContext executionContext0) {
    }

    Response executeHelper(Request request0, HttpResponseHandler httpResponseHandler0, HttpResponseHandler httpResponseHandler1, ExecutionContext executionContext0) {
    }

    @Override
    protected void finalize() throws Throwable {
    }

    public RequestMetricCollector getRequestMetricCollector() {
    }

    public ResponseMetadata getResponseMetadataForRequest(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    private String getServerDateFromException(String s) {
    }

    AmazonServiceException handleErrorResponse(Request request0, HttpResponseHandler httpResponseHandler0, HttpResponse httpResponse0) throws IOException {
    }

    Object handleResponse(Request request0, HttpResponseHandler httpResponseHandler0, HttpResponse httpResponse0, ExecutionContext executionContext0) throws IOException {
    }

    private Throwable handleUnexpectedFailure(Throwable throwable0, AWSRequestMetrics aWSRequestMetrics0) {
    }

    private boolean isRequestSuccessful(HttpResponse httpResponse0) {
    }

    private static boolean isTemporaryRedirect(HttpResponse httpResponse0) {
    }

    int parseClockSkewOffset(HttpResponse httpResponse0, AmazonServiceException amazonServiceException0) {
    }

    private long pauseBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest0, AmazonClientException amazonClientException0, int v, RetryPolicy retryPolicy0) {
    }

    List requestHandler2s(Request request0, ExecutionContext executionContext0) {
    }

    void resetRequestAfterError(Request request0, Exception exception0) {
        if(request0.getContent() == null) {
            return;
        }
        if(request0.getContent().markSupported()) {
            try {
                request0.getContent().reset();
                return;
            }
            catch(IOException unused_ex) {
                throw new AmazonClientException("Encountered an exception and couldn\'t reset the stream to retry", exception0);
            }
        }
        throw new AmazonClientException("Encountered an exception and stream is not resettable", exception0);
    }

    void setUserAgent(Request request0) {
    }

    private boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest0, InputStream inputStream0, AmazonClientException amazonClientException0, int v, RetryPolicy retryPolicy0) {
    }

    public void shutdown() {
    }
}

