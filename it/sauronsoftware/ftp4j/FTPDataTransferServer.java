package it.sauronsoftware.ftp4j;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

class FTPDataTransferServer implements FTPDataTransferConnectionProvider, Runnable {
    private IOException bBT;
    private Thread dBO;
    private ServerSocket ljh;
    private Socket socket;

    @Override  // it.sauronsoftware.ftp4j.FTPDataTransferConnectionProvider
    public void dispose() {
    }

    @Override  // it.sauronsoftware.ftp4j.FTPDataTransferConnectionProvider
    public Socket enD() throws FTPDataTransferException {
    }

    public int getPort() {
        return this.ljh.getLocalPort();
    }

    @Override
    public void run() {
    }
}

