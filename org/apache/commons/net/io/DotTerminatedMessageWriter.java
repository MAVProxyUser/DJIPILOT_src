package org.apache.commons.net.io;

import java.io.IOException;
import java.io.Writer;

public final class DotTerminatedMessageWriter extends Writer {
    private static final int __LAST_WAS_CR_STATE;
    private static final int __LAST_WAS_NL_STATE;
    private static final int __NOTHING_SPECIAL_STATE;
    private Writer __output;
    private int __state;

    public DotTerminatedMessageWriter(Writer writer0) {
    }

    @Override
    public void close() throws IOException {
        Object object0 = this.lock;
        synchronized(object0) {
            if(this.__output == null) {
                return;
            }
            switch(this.__state) {
                case 1: {
                    this.__output.write(10);
                    break;
                }
                case 2: {
                    break;
                }
                default: {
                    this.__output.write("\r\n");
                }
            }
            this.__output.write(".\r\n");
            this.__output.flush();
            this.__output = null;
            return;
        }
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
    }

    @Override
    public void write(String s) throws IOException {
    }

    @Override
    public void write(String s, int v, int v1) throws IOException {
    }

    @Override
    public void write(char[] arr_c) throws IOException {
        this.write(arr_c, 0, arr_c.length);
    }

    @Override
    public void write(char[] arr_c, int v, int v1) throws IOException {
    }
}

