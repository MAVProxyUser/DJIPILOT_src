package com.amazonaws.util.json;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Date;

public interface AwsJsonWriter {
    AwsJsonWriter beginArray() throws IOException;

    AwsJsonWriter beginObject() throws IOException;

    void close() throws IOException;

    AwsJsonWriter endArray() throws IOException;

    AwsJsonWriter endObject() throws IOException;

    void flush() throws IOException;

    AwsJsonWriter name(String arg1) throws IOException;

    AwsJsonWriter value() throws IOException;

    AwsJsonWriter value(double arg1) throws IOException;

    AwsJsonWriter value(long arg1) throws IOException;

    AwsJsonWriter value(Number arg1) throws IOException;

    AwsJsonWriter value(String arg1) throws IOException;

    AwsJsonWriter value(ByteBuffer arg1) throws IOException;

    AwsJsonWriter value(Date arg1) throws IOException;

    AwsJsonWriter value(boolean arg1) throws IOException;
}

