package dji.upgrade.internal.csdk.commonadapter;

import android.content.Context;
import dji.upgrade.internal.csdk.commonadapter.data.DataProviderAdapter;
import dji.upgrade.internal.csdk.commonadapter.event.SystemEventAdapter;
import dji.upgrade.internal.csdk.commonadapter.log.LogAdapter;
import dji.upgrade.internal.csdk.commonadapter.network.NetworkAdapter;
import dji.upgrade.internal.csdk.commonadapter.pack.PackManagerAdapter;
import java.util.ArrayList;

public class CommonAdapterManager {
    static class SingletonHolder {
        private static final CommonAdapterManager neA;

        static {
        }

        static CommonAdapterManager efk() {
        }
    }

    private ArrayList jdA;
    private Context mContext;
    private long nez;

    public CommonAdapterManager() {
        this.nez = 0L;
        this.jdA = new ArrayList();
    }

    public void destroy() {
    }

    private void efh() {
        ArrayList arrayList0 = this.jdA;
        if(arrayList0 != null) {
            arrayList0.add(new DataProviderAdapter(this.mContext));
            this.jdA.add(new SystemEventAdapter(this.mContext));
            this.jdA.add(new LogAdapter(this.mContext));
            this.jdA.add(new NetworkAdapter(this.mContext));
            this.jdA.add(new PackManagerAdapter(this.mContext));
            for(Object object0: this.jdA) {
                ((BaseAdapter)object0).register();
            }
        }
    }

    private void efi() {
    }

    public long efj() {
    }

    public static CommonAdapterManager getInstance() {
        return SingletonHolder.efk();
    }

    public void init(Context context0) {
    }
}

