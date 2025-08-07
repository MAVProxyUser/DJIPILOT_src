package org.parboiled.transform;

import java.util.List;
import org.parboiled.common.ImmutableList;
import org.parboiled.common.Preconditions;

public class ParserTransformer {
    static List createRuleMethodProcessors() {
        return ImmutableList.of(new RuleMethodProcessor[]{new UnusedLabelsRemover(), new ReturnInstructionUnifier(), new InstructionGraphCreator(), new ImplicitActionsConverter(), new InstructionGroupCreator(), new InstructionGroupPreparer(), new ActionClassGenerator(false), new VarInitClassGenerator(false), new RuleMethodRewriter(), new SuperCallRewriter(), new BodyWithSuperCallReplacer(), new VarFramingGenerator(), new LabellingGenerator(), new FlagMarkingGenerator(), new CachingGenerator()});
    }

    private static void defineExtendedParserClass(ParserClassNode parserClassNode0) {
    }

    static ParserClassNode extendParserClass(Class class0) throws Exception {
    }

    private static void runMethodTransformers(ParserClassNode parserClassNode0) throws Exception {
    }

    public static Class transformParser(Class class0) throws Exception {
        Class class2;
        Class class1 = ParserTransformer.class;
        synchronized(class1) {
            Preconditions.checkArgNotNull(class0, "parserClass");
            class2 = AsmUtils.findLoadedClass(AsmUtils.getExtendedParserClassName(class0.getName()), class0.getClassLoader());
            if(class2 == null) {
                class2 = ParserTransformer.extendParserClass(class0).getExtendedClass();
            }
        }
        return class2;
    }
}

