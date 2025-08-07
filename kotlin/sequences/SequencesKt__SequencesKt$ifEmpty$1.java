package kotlin.sequences;

import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

final class SequencesKt__SequencesKt.ifEmpty.1 extends RestrictedSuspendLambda implements Function2 {
    final Function0 $defaultValue;
    final Sequence $this_ifEmpty;
    Object L$0;
    Object L$1;
    int label;
    private SequenceScope p$;

    SequencesKt__SequencesKt.ifEmpty.1(Sequence sequence0, Function0 function00, Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object object0, Continuation continuation0) {
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object gA(Object object0) {
        Object object1 = IntrinsicsKt.epT();
        switch(this.label) {
            case 0: {
                ResultKt.go(object0);
                SequenceScope sequenceScope0 = this.p$;
                Iterator iterator0 = this.$this_ifEmpty.iterator();
                if(iterator0.hasNext()) {
                    this.L$0 = sequenceScope0;
                    this.L$1 = iterator0;
                    this.label = 1;
                    return sequenceScope0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iterator0, this) != object1 ? Unit.nwa : object1;
                }
                Sequence sequence0 = (Sequence)this.$defaultValue.invoke();
                this.L$0 = sequenceScope0;
                this.L$1 = iterator0;
                this.label = 2;
                return sequenceScope0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sequence0, this) == object1 ? object1 : Unit.nwa;
            }
            case 1: 
            case 2: {
                Iterator iterator1 = (Iterator)this.L$1;
                SequenceScope sequenceScope1 = (SequenceScope)this.L$0;
                ResultKt.go(object0);
                return Unit.nwa;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // kotlin.jvm.functions.Function2
    public final Object invoke(Object object0, Object object1) {
    }
}

