package org.apache.commons.net.pop3;

import java.io.IOException;
import java.io.Reader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ListIterator;
import java.util.StringTokenizer;
import org.apache.commons.net.io.DotTerminatedMessageReader;

public class POP3Client extends POP3 {
    private static POP3MessageInfo __parseStatus(String s) {
    }

    private static POP3MessageInfo __parseUID(String s) {
        StringTokenizer stringTokenizer0 = new StringTokenizer(s);
        if(!stringTokenizer0.hasMoreElements()) {
            return null;
        }
        try {
            int v = Integer.parseInt(stringTokenizer0.nextToken());
            return stringTokenizer0.hasMoreElements() ? new POP3MessageInfo(v, stringTokenizer0.nextToken()) : null;
        }
        catch(NumberFormatException unused_ex) {
            return null;
        }
    }

    public boolean capa() throws IOException {
    }

    public boolean deleteMessage(int v) throws IOException {
    }

    public POP3MessageInfo listMessage(int v) throws IOException {
        if(this.getState() != 1) {
            return null;
        }
        return this.sendCommand(4, Integer.toString(v)) == 0 ? POP3Client.__parseStatus(this._lastReplyLine.substring(3)) : null;
    }

    public POP3MessageInfo[] listMessages() throws IOException {
    }

    public POP3MessageInfo listUniqueIdentifier(int v) throws IOException {
    }

    public POP3MessageInfo[] listUniqueIdentifiers() throws IOException {
        if(this.getState() != 1) {
            return null;
        }
        if(this.sendCommand(11) != 0) {
            return null;
        }
        this.getAdditionalReply();
        POP3MessageInfo[] arr_pOP3MessageInfo = new POP3MessageInfo[this._replyLines.size() - 2];
        ListIterator listIterator0 = this._replyLines.listIterator(1);
        for(int v = 0; v < arr_pOP3MessageInfo.length; ++v) {
            arr_pOP3MessageInfo[v] = POP3Client.__parseUID(((String)listIterator0.next()));
        }
        return arr_pOP3MessageInfo;
    }

    public boolean login(String s, String s1) throws IOException {
    }

    public boolean login(String s, String s1, String s2) throws IOException, NoSuchAlgorithmException {
        if(this.getState() != 0) {
            return false;
        }
        byte[] arr_b = MessageDigest.getInstance("MD5").digest((s1 + s2).getBytes(this.getCharset()));
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        for(int v = 0; v < arr_b.length; ++v) {
            int v1 = arr_b[v] & 0xFF;
            if(v1 <= 15) {
                stringBuilder0.append("0");
            }
            stringBuilder0.append(Integer.toHexString(v1));
        }
        if(this.sendCommand(9, s + ' ' + stringBuilder0.toString()) != 0) {
            return false;
        }
        this.setState(1);
        return true;
    }

    public boolean logout() throws IOException {
        if(this.getState() == 1) {
            this.setState(2);
        }
        this.sendCommand(2);
        return this._replyCode == 0;
    }

    public boolean noop() throws IOException {
    }

    public boolean reset() throws IOException {
    }

    public Reader retrieveMessage(int v) throws IOException {
        if(this.getState() != 1) {
            return null;
        }
        return this.sendCommand(5, Integer.toString(v)) != 0 ? null : new DotTerminatedMessageReader(this._reader);
    }

    public Reader retrieveMessageTop(int v, int v1) throws IOException {
        if(v1 >= 0 && this.getState() == 1) {
            return this.sendCommand(10, Integer.toString(v) + " " + Integer.toString(v1)) != 0 ? null : new DotTerminatedMessageReader(this._reader);
        }
        return null;
    }

    public POP3MessageInfo status() throws IOException {
    }
}

