package net.tsz.afinal.http;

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
            return this.fileName == null ? "nofilename" : this.fileName;
        }
    }

    private static String ENCODING;
    protected ConcurrentHashMap fileParams;
    protected ConcurrentHashMap urlParams;

    static {
    }

    public AjaxParams() {
    }

    public AjaxParams(String s, String s1) {
    }

    public AjaxParams(Map map0) {
    }

    public AjaxParams(Object[] arr_object) {
    }

    public HttpEntity getEntity() {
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
        if(s != null && s1 != null) {
            this.urlParams.put(s, s1);
        }
    }

    public void remove(String s) {
        this.urlParams.remove(s);
        this.fileParams.remove(s);
    }

    @Override
    public String toString() {
    }
}

