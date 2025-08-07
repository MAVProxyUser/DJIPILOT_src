package org.apache.commons.net.telnet;

import java.io.IOException;
import java.io.OutputStream;

final class TelnetOutputStream extends OutputStream {
    private final TelnetClient __client;
    private final boolean __convertCRtoCRLF;
    private boolean __lastWasCR;

    TelnetOutputStream(TelnetClient telnetClient0) {
    }

    @Override
    public void close() throws IOException {
        this.__client._closeOutputStream();
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void write(int v) throws IOException {
        TelnetClient telnetClient0 = this.__client;
        synchronized(telnetClient0) {
            if(!this.__client._requestedWont(0)) {
                goto label_25;
            }
            if(this.__lastWasCR) {
                this.__client._sendByte(10);
                if((v & 0xFF) != 10) {
                    goto label_9;
                }
                this.__lastWasCR = false;
                return;
            }
        label_9:
            switch(v & 0xFF) {
                case 10: {
                    if(!this.__lastWasCR) {
                        this.__client._sendByte(13);
                    }
                    this.__client._sendByte(v & 0xFF);
                    this.__lastWasCR = false;
                    return;
                }
                case 13: {
                    this.__client._sendByte(13);
                    this.__lastWasCR = true;
                    return;
                }
                case 0xFF: {
                    this.__client._sendByte(0xFF);
                    this.__client._sendByte(0xFF);
                    this.__lastWasCR = false;
                    return;
                label_25:
                    if((v & 0xFF) == 0xFF) {
                        this.__client._sendByte(v & 0xFF);
                        this.__client._sendByte(0xFF);
                    }
                    else {
                        this.__client._sendByte(v & 0xFF);
                    }
                    return;
                }
                default: {
                    this.__client._sendByte(v & 0xFF);
                    this.__lastWasCR = false;
                }
            }
            return;
        }
    }

    @Override
    public void write(byte[] arr_b) throws IOException {
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) throws IOException {
        TelnetClient telnetClient0 = this.__client;
        __monitor_enter(telnetClient0);
        while(true) {
        label_2:
            if(v1 <= 0) {
                goto label_7;
            }
            try {
                this.write(((int)arr_b[v]));
                ++v;
                --v1;
                goto label_2;
            label_7:
                __monitor_exit(telnetClient0);
                return;
            label_10:
                __monitor_exit(telnetClient0);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_10;
            }
        }
        throw throwable0;
    }
}

