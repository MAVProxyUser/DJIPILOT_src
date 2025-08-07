package org.parboiled;

import org.parboiled.common.Preconditions;
import org.parboiled.common.Utils;
import org.parboiled.transform.ParserTransformer;

public class Parboiled {
    public static BaseParser createParser(Class class0, Object[] arr_object) {
        Preconditions.checkArgNotNull(class0, "parserClass");
        try {
            return (BaseParser)Utils.findConstructor(ParserTransformer.transformParser(class0), arr_object).newInstance(arr_object);
        }
        catch(Exception exception0) {
            throw new RuntimeException("Error creating extended parser class: " + exception0.getMessage(), exception0);
        }
    }
}

