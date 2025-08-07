package org.apache.commons.net.telnet;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

final class TelnetInputStream extends BufferedInputStream implements Runnable {
    private static final int EOF;
    private static final int WOULD_BLOCK;
    static final int _STATE_CR;
    static final int _STATE_DATA;
    static final int _STATE_DO;
    static final int _STATE_DONT;
    static final int _STATE_IAC;
    static final int _STATE_IAC_SB;
    static final int _STATE_SB;
    static final int _STATE_SE;
    static final int _STATE_WILL;
    static final int _STATE_WONT;
    private int __bytesAvailable;
    private final TelnetClient __client;
    private boolean __hasReachedEOF;
    private IOException __ioException;
    private volatile boolean __isClosed;
    private final int[] __queue;
    private int __queueHead;
    private int __queueTail;
    private boolean __readIsWaiting;
    private int __receiveState;
    private final int[] __suboption;
    private int __suboption_count;
    private final Thread __thread;
    private volatile boolean __threaded;

    TelnetInputStream(InputStream inputStream0, TelnetClient telnetClient0) {
    }

    TelnetInputStream(InputStream inputStream0, TelnetClient telnetClient0, boolean z) {
    }

    private boolean __processChar(int v) throws InterruptedException {
    }

    private int __read(boolean z) throws IOException {
        while(true) {
        label_0:
            if(!z && super.available() == 0) {
                return -2;
            }
            int v = super.read();
            if(v < 0) {
                return -1;
            }
            TelnetClient telnetClient0 = this.__client;
            synchronized(telnetClient0) {
                this.__client._processAYTResponse();
            }
            this.__client._spyRead(v & 0xFF);
            switch(this.__receiveState) {
                case 0: {
                    goto label_95;
                }
                case 1: {
                    goto label_16;
                }
                case 2: {
                    goto label_36;
                }
                case 3: {
                    goto label_48;
                }
                case 4: {
                    goto label_60;
                }
                case 5: {
                    goto label_72;
                }
                case 6: {
                    goto label_84;
                }
                case 8: {
                    goto label_94;
                }
                case 9: {
                    goto label_114;
                }
            }
            return v & 0xFF;
        label_16:
            if((v & 0xFF) != 0xF0) {
                switch(v & 0xFF) {
                    case 0xFA: {
                        this.__suboption_count = 0;
                        this.__receiveState = 6;
                        goto label_0;
                    }
                    case 0xFB: {
                        this.__receiveState = 2;
                        goto label_0;
                    }
                    case 0xFC: {
                        this.__receiveState = 3;
                        goto label_0;
                    }
                    case 0xFD: {
                        this.__receiveState = 4;
                        goto label_0;
                    }
                    case 0xFE: {
                        this.__receiveState = 5;
                        goto label_0;
                    }
                    case 0xFF: {
                        this.__receiveState = 0;
                        return v & 0xFF;
                    }
                }
                this.__receiveState = 0;
                this.__client._processCommand(v & 0xFF);
                goto label_0;
            }
            this.__receiveState = 0;
            goto label_0;
        label_36:
            TelnetClient telnetClient1 = this.__client;
            __monitor_enter(telnetClient1);
            try {
                this.__client._processWill(v & 0xFF);
                this.__client._flushOutputStream();
                __monitor_exit(telnetClient1);
                this.__receiveState = 0;
                goto label_0;
            label_44:
                __monitor_exit(telnetClient1);
            }
            catch(Throwable throwable1) {
                goto label_44;
            }
            throw throwable1;
        label_48:
            TelnetClient telnetClient2 = this.__client;
            __monitor_enter(telnetClient2);
            try {
                this.__client._processWont(v & 0xFF);
                this.__client._flushOutputStream();
                __monitor_exit(telnetClient2);
                this.__receiveState = 0;
                goto label_0;
            label_56:
                __monitor_exit(telnetClient2);
            }
            catch(Throwable throwable2) {
                goto label_56;
            }
            throw throwable2;
        label_60:
            TelnetClient telnetClient3 = this.__client;
            __monitor_enter(telnetClient3);
            try {
                this.__client._processDo(v & 0xFF);
                this.__client._flushOutputStream();
                __monitor_exit(telnetClient3);
                this.__receiveState = 0;
                goto label_0;
            label_68:
                __monitor_exit(telnetClient3);
            }
            catch(Throwable throwable3) {
                goto label_68;
            }
            throw throwable3;
        label_72:
            TelnetClient telnetClient4 = this.__client;
            __monitor_enter(telnetClient4);
            try {
                this.__client._processDont(v & 0xFF);
                this.__client._flushOutputStream();
                __monitor_exit(telnetClient4);
                this.__receiveState = 0;
                goto label_0;
            label_80:
                __monitor_exit(telnetClient4);
            }
            catch(Throwable throwable4) {
                goto label_80;
            }
            throw throwable4;
        label_84:
            if((v & 0xFF) != 0xFF) {
                int v1 = this.__suboption_count;
                int[] arr_v = this.__suboption;
                if(v1 < arr_v.length) {
                    this.__suboption_count = v1 + 1;
                    arr_v[v1] = v & 0xFF;
                }
                this.__receiveState = 6;
                goto label_0;
            }
            this.__receiveState = 9;
            goto label_0;
        label_94:
            if((v & 0xFF) == 0) {
                goto label_0;
            }
        label_95:
            switch(v & 0xFF) {
                case 13: {
                    goto label_101;
                }
                case 0xFF: {
                    this.__receiveState = 1;
                    goto label_0;
                }
            }
            this.__receiveState = 0;
            return v & 0xFF;
        label_101:
            TelnetClient telnetClient5 = this.__client;
            synchronized(telnetClient5) {
                this.__receiveState = this.__client._requestedDont(0) ? 8 : 0;
                return v & 0xFF;
            }
        label_114:
            switch(v & 0xFF) {
                case 0xF0: {
                    goto label_116;
                }
                case 0xFF: {
                    goto label_128;
                }
            }
            goto label_133;
        label_116:
            TelnetClient telnetClient6 = this.__client;
            __monitor_enter(telnetClient6);
            try {
                this.__client._processSuboption(this.__suboption, this.__suboption_count);
                this.__client._flushOutputStream();
                __monitor_exit(telnetClient6);
                this.__receiveState = 0;
                goto label_0;
            label_124:
                __monitor_exit(telnetClient6);
            }
            catch(Throwable throwable6) {
                goto label_124;
            }
            throw throwable6;
        label_128:
            int v2 = this.__suboption_count;
            int[] arr_v1 = this.__suboption;
            if(v2 < arr_v1.length) {
                this.__suboption_count = v2 + 1;
                arr_v1[v2] = v & 0xFF;
            }
        label_133:
            this.__receiveState = 6;
        }
    }

    void _start() {
    }

    @Override
    public int available() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void run() {
    }
}

