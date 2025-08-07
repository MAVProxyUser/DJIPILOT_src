package com.google.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

public class JsonWriter implements Closeable, Flushable {
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS;
    private static final String[] REPLACEMENT_CHARS;
    private String deferredName;
    private boolean htmlSafe;
    private String indent;
    private boolean lenient;
    private final Writer out;
    private String separator;
    private boolean serializeNulls;
    private int[] stack;
    private int stackSize;

    static {
    }

    public JsonWriter(Writer writer0) {
    }

    private void beforeName() throws IOException {
    }

    private void beforeValue() throws IOException {
    }

    public JsonWriter beginArray() throws IOException {
    }

    public JsonWriter beginObject() throws IOException {
    }

    private JsonWriter close(int v, int v1, char c) throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    public JsonWriter endArray() throws IOException {
    }

    public JsonWriter endObject() throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    public final boolean getSerializeNulls() {
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
    }

    public JsonWriter jsonValue(String s) throws IOException {
    }

    public JsonWriter name(String s) throws IOException {
    }

    private void newline() throws IOException {
    }

    public JsonWriter nullValue() throws IOException {
    }

    private JsonWriter open(int v, char c) throws IOException {
    }

    private int peek() {
        int v = this.stackSize;
        if(v != 0) {
            return this.stack[v - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void push(int v) {
        int v1 = this.stackSize;
        int[] arr_v = this.stack;
        if(v1 == arr_v.length) {
            this.stack = Arrays.copyOf(arr_v, v1 * 2);
        }
        int v2 = this.stackSize;
        this.stackSize = v2 + 1;
        this.stack[v2] = v;
    }

    private void replaceTop(int v) {
    }

    public final void setHtmlSafe(boolean z) {
    }

    public final void setIndent(String s) {
        if(s.length() == 0) {
            this.indent = null;
            this.separator = ":";
            return;
        }
        this.indent = s;
        this.separator = ": ";
    }

    public final void setLenient(boolean z) {
    }

    public final void setSerializeNulls(boolean z) {
        this.serializeNulls = z;
    }

    private void string(String s) throws IOException {
    }

    public JsonWriter value(double f) throws IOException {
    }

    public JsonWriter value(long v) throws IOException {
    }

    public JsonWriter value(Boolean boolean0) throws IOException {
    }

    public JsonWriter value(Number number0) throws IOException {
    }

    public JsonWriter value(String s) throws IOException {
    }

    public JsonWriter value(boolean z) throws IOException {
    }

    private void writeDeferredName() throws IOException {
    }
}

