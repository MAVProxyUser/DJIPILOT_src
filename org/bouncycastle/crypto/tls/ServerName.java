package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class ServerName {
    protected Object name;
    protected short nameType;

    public ServerName(short v, Object object0) {
        if(ServerName.isCorrectType(v, object0)) {
            this.nameType = v;
            this.name = object0;
            return;
        }
        throw new IllegalArgumentException("\'name\' is not an instance of the correct type");
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public String getHostName() {
    }

    public Object getName() {
        return this.name;
    }

    public short getNameType() {
        return this.nameType;
    }

    protected static boolean isCorrectType(short v, Object object0) {
    }

    public static ServerName parse(InputStream inputStream0) throws IOException {
    }
}

