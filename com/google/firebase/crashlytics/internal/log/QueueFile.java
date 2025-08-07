package com.google.firebase.crashlytics.internal.log;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.logging.Logger;

class QueueFile implements Closeable {
    static class Element {
        static final int HEADER_LENGTH;
        static final Element NULL;
        final int length;
        final int position;

        static {
            Element.NULL = new Element(0, 0);
        }

        Element(int v, int v1) {
        }

        @Override
        public String toString() {
            return this.getClass().getSimpleName() + "[position = " + this.position + ", length = " + this.length + "]";
        }
    }

    final class ElementInputStream extends InputStream {
        private int position;
        private int remaining;

        private ElementInputStream(Element queueFile$Element0) {
            this.position = queueFile0.wrapPosition(queueFile$Element0.position + 4);
            this.remaining = queueFile$Element0.length;
        }

        ElementInputStream(QueueFile queueFile0, Element queueFile$Element0, com.google.firebase.crashlytics.internal.log.QueueFile.1 queueFile$10) {
        }

        @Override
        public int read() throws IOException {
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    public interface ElementReader {
        void read(InputStream arg1, int arg2) throws IOException;
    }

    static final int HEADER_LENGTH;
    private static final int INITIAL_LENGTH;
    private static final Logger LOGGER;
    private final byte[] buffer;
    private int elementCount;
    int fileLength;
    private Element first;
    private Element last;
    private final RandomAccessFile raf;

    static {
    }

    public QueueFile(File file0) throws IOException {
    }

    QueueFile(RandomAccessFile randomAccessFile0) throws IOException {
    }

    static Object access$200(Object object0, String s) {
    }

    static void access$300(QueueFile queueFile0, int v, byte[] arr_b, int v1, int v2) throws IOException {
    }

    static RandomAccessFile access$400(QueueFile queueFile0) {
    }

    public void add(byte[] arr_b) throws IOException {
    }

    public void add(byte[] arr_b, int v, int v1) throws IOException {
    }

    public void clear() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    private void expandIfNecessary(int v) throws IOException {
    }

    public void forEach(ElementReader queueFile$ElementReader0) throws IOException {
    }

    public boolean hasSpaceFor(int v, int v1) {
    }

    private static void initialize(File file0) throws IOException {
    }

    public boolean isEmpty() {
    }

    private static Object nonNull(Object object0, String s) {
    }

    private static RandomAccessFile open(File file0) throws FileNotFoundException {
    }

    public void peek(ElementReader queueFile$ElementReader0) throws IOException {
    }

    public byte[] peek() throws IOException {
    }

    private Element readElement(int v) throws IOException {
    }

    private void readHeader() throws IOException {
    }

    private static int readInt(byte[] arr_b, int v) {
    }

    private int remainingBytes() {
    }

    public void remove() throws IOException {
    }

    private void ringRead(int v, byte[] arr_b, int v1, int v2) throws IOException {
    }

    private void ringWrite(int v, byte[] arr_b, int v1, int v2) throws IOException {
    }

    private void setLength(int v) throws IOException {
    }

    public int size() {
    }

    @Override
    public String toString() {

        class com.google.firebase.crashlytics.internal.log.QueueFile.1 implements ElementReader {
            boolean first;
            final StringBuilder val$builder;

            com.google.firebase.crashlytics.internal.log.QueueFile.1(QueueFile queueFile0, StringBuilder stringBuilder0) {
            }

            @Override  // com.google.firebase.crashlytics.internal.log.QueueFile$ElementReader
            public void read(InputStream inputStream0, int v) throws IOException {
            }
        }

    }

    public int usedBytes() {
    }

    private int wrapPosition(int v) {
    }

    private void writeHeader(int v, int v1, int v2, int v3) throws IOException {
    }

    private static void writeInt(byte[] arr_b, int v, int v1) {
    }

    private static void writeInts(byte[] arr_b, int[] arr_v) {
    }
}

