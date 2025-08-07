package dji.thirdparty.afinal.http;

import dji.thirdparty.afinal.core.AsyncTask;
import dji.thirdparty.afinal.http.entityhandler.EntityCallBack;
import dji.thirdparty.afinal.http.entityhandler.FileEntityHandler;
import dji.thirdparty.afinal.http.entityhandler.StringEntityHandler;
import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.protocol.HttpContext;

public class HttpHandler extends AsyncTask implements EntityCallBack {
    private static final int UPDATE_FAILURE;
    private static final int UPDATE_LOADING;
    private static final int UPDATE_START;
    private static final int UPDATE_SUCCESS;
    private final AjaxCallBack callback;
    private String charset;
    private boolean checkContentLength;
    private final AbstractHttpClient client;
    private final HttpContext context;
    private int executionCount;
    private boolean isResume;
    private final FileEntityHandler mFileEntityHandler;
    private final StringEntityHandler mStrEntityHandler;
    private String targetUrl;
    private long time;

    public HttpHandler(AbstractHttpClient abstractHttpClient0, HttpContext httpContext0, AjaxCallBack ajaxCallBack0, String s) {
        this.mStrEntityHandler = new StringEntityHandler();
        this.mFileEntityHandler = new FileEntityHandler();
        this.executionCount = 0;
        this.targetUrl = null;
        this.isResume = false;
        this.checkContentLength = false;
        this.client = abstractHttpClient0;
        this.context = httpContext0;
        this.callback = ajaxCallBack0;
        this.charset = s;
    }

    @Override  // dji.thirdparty.afinal.http.entityhandler.EntityCallBack
    public void callBack(long v, long v1, boolean z) {
    }

    @Override  // dji.thirdparty.afinal.core.AsyncTask
    public Object doInBackground(Object[] arr_object) {
    }

    private void handleResponse(HttpResponse httpResponse0) {
    }

    public boolean isStop() {
    }

    private void makeRequestWithRetries(HttpUriRequest httpUriRequest0) throws IOException {
    }

    @Override  // dji.thirdparty.afinal.core.AsyncTask
    public void onProgressUpdate(Object[] arr_object) {
    }

    public void stop() {
        this.mFileEntityHandler.setStop(true);
    }
}

