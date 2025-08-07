package org.apache.commons.net.smtp;

import java.io.IOException;
import java.io.Writer;

public class SMTPClient extends SMTP {
    public SMTPClient() {
    }

    public SMTPClient(String s) {
    }

    public boolean addRecipient(String s) throws IOException {
        return SMTPReply.isPositiveCompletion(this.rcpt("<" + s + ">"));
    }

    public boolean addRecipient(RelayPath relayPath0) throws IOException {
    }

    public boolean completePendingCommand() throws IOException {
    }

    public String listHelp() throws IOException {
        return SMTPReply.isPositiveCompletion(this.help()) ? this.getReplyString() : null;
    }

    public String listHelp(String s) throws IOException {
    }

    public boolean login() throws IOException {
    }

    public boolean login(String s) throws IOException {
    }

    public boolean logout() throws IOException {
    }

    public boolean reset() throws IOException {
    }

    public Writer sendMessageData() throws IOException {
    }

    public boolean sendNoOp() throws IOException {
    }

    public boolean sendShortMessageData(String s) throws IOException {
    }

    public boolean sendSimpleMessage(String s, String s1, String s2) throws IOException {
    }

    public boolean sendSimpleMessage(String s, String[] arr_s, String s1) throws IOException {
    }

    public boolean setSender(String s) throws IOException {
    }

    public boolean setSender(RelayPath relayPath0) throws IOException {
    }

    public boolean verify(String s) throws IOException {
    }
}

