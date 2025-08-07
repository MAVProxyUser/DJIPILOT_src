package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;

public final class JsonParser {
    @Deprecated
    public JsonElement parse(JsonReader jsonReader0) throws JsonIOException, JsonSyntaxException {
        return JsonParser.parseReader(jsonReader0);
    }

    public JsonElement parse(Reader reader0) throws JsonIOException, JsonSyntaxException {
    }

    public JsonElement parse(String s) throws JsonSyntaxException {
    }

    public static JsonElement parseReader(JsonReader jsonReader0) throws JsonIOException, JsonSyntaxException {
    }

    public static JsonElement parseReader(Reader reader0) throws JsonIOException, JsonSyntaxException {
        JsonElement jsonElement0;
        try {
            JsonReader jsonReader0 = new JsonReader(reader0);
            jsonElement0 = JsonParser.parseReader(jsonReader0);
            if(!jsonElement0.isJsonNull() && jsonReader0.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
        }
        catch(MalformedJsonException malformedJsonException0) {
            throw new JsonSyntaxException(malformedJsonException0);
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
        catch(NumberFormatException numberFormatException0) {
            throw new JsonSyntaxException(numberFormatException0);
        }
        return jsonElement0;
    }

    public static JsonElement parseString(String s) throws JsonSyntaxException {
    }
}

