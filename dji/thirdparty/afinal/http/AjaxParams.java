package dji.thirdparty.afinal.http;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpEntity;

public class AjaxParams {
    static class FileWrapper {
        public String contentType;
        public String fileName;
        public InputStream inputStream;

        public FileWrapper(InputStream inputStream0, String s, String s1) {
        }

        public String getFileName() {
        }
    }

    private static String ENCODING;
    protected ConcurrentHashMap fileParams;
    protected ConcurrentHashMap urlParams;

    static {
    }

    public AjaxParams() {
        this.init();
    }

    public AjaxParams(String s, String s1) {
    }

    public AjaxParams(Map map0) {
    }

    public AjaxParams(Object[] arr_object) {
    }

    public HttpEntity getEntity() {
    }

    public HttpEntity getFormDataEntity() {
    }

    public String getParamString() {
    }

    protected List getParamsList() {
    }

    private void init() {
    }

    public void put(String s, File file0) throws FileNotFoundException {
    }

    public void put(String s, InputStream inputStream0) {
    }

    public void put(String s, InputStream inputStream0, String s1) {
    }

    public void put(String s, InputStream inputStream0, String s1, String s2) {
    }

    public void put(String s, String s1) {
    }

    public void remove(String s) {
    }

    @Override
    public String toString() {
    }
}

