package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class NewSessionTicket {
    protected byte[] ticket;
    protected long ticketLifetimeHint;

    public NewSessionTicket(long v, byte[] arr_b) {
        this.ticketLifetimeHint = v;
        this.ticket = arr_b;
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public byte[] getTicket() {
    }

    public long getTicketLifetimeHint() {
    }

    public static NewSessionTicket parse(InputStream inputStream0) throws IOException {
        return new NewSessionTicket(TlsUtils.readUint32(inputStream0), TlsUtils.readOpaque16(inputStream0));
    }
}

