package dji.upgrade.internal.csdk.commonadapter;

import android.content.Context;

public abstract class BaseAdapter {
    protected Context mContext;

    public BaseAdapter(Context context0) {
    }

    public abstract void register();

    public abstract void unRegister();
}

