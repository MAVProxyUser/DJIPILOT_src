package com.amazonaws.util.json;

import java.io.Reader;
import java.io.Writer;

public interface AwsJsonFactory {
    AwsJsonReader getJsonReader(Reader arg1);

    AwsJsonWriter getJsonWriter(Writer arg1);
}

