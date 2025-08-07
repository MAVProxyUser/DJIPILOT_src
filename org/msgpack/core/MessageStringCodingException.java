package org.msgpack.core;

import java.nio.charset.CharacterCodingException;

public class MessageStringCodingException extends MessagePackException {
    public MessageStringCodingException(String s, CharacterCodingException characterCodingException0) {
    }

    public MessageStringCodingException(CharacterCodingException characterCodingException0) {
        super(characterCodingException0);
    }

    @Override
    public Throwable getCause() {
    }

    public CharacterCodingException getCause() {
    }
}

