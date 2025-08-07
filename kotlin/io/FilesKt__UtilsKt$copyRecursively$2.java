package kotlin.io;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

final class FilesKt__UtilsKt.copyRecursively.2 extends Lambda implements Function2 {
    final Function2 $onError;

    FilesKt__UtilsKt.copyRecursively.2(Function2 function20) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, IOException iOException0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "f");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(iOException0, "e");
        if(((OnErrorAction)this.$onError.invoke(file0, iOException0)) != OnErrorAction.TERMINATE) {
            return;
        }
        throw new TerminateException(file0);
    }

    @Override  // kotlin.jvm.functions.Function2
    public Object invoke(Object object0, Object object1) {
    }
}

