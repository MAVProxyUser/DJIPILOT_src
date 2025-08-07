package org.parboiled.parserunners;

import java.util.List;
import org.parboiled.buffers.InputBuffer;
import org.parboiled.support.ParsingResult;
import org.parboiled.support.ValueStack;

public interface ParseRunner {
    ParsingResult run(String arg1);

    ParsingResult run(InputBuffer arg1);

    ParsingResult run(char[] arg1);

    ParseRunner withParseErrors(List arg1);

    ParseRunner withValueStack(ValueStack arg1);
}

