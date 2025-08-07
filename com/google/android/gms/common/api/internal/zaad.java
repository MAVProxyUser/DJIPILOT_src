package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zaad implements OnCompleteListener {
    private final zaab zafn;
    private final TaskCompletionSource zafo;

    zaad(zaab zaab0, TaskCompletionSource taskCompletionSource0) {
    }

    @Override  // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task0) {
        this.zafn.zafl.remove(this.zafo);
    }
}

