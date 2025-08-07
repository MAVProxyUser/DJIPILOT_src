package dji.midware.data.packages.P3;

import java.util.ArrayList;
import java.util.Iterator;

public class PackBufferObject {
    private byte[] buffer;
    private boolean isRepeat;
    private volatile boolean kIl;
    private static ArrayList list;

    static {
        PackBufferObject.list = new ArrayList();
    }

    private PackBufferObject(int v) {
    }

    static PackBufferObject QG(int v) {
        PackBufferObject packBufferObject1;
        PackBufferObject packBufferObject0;
        Class class0 = PackBufferObject.class;
        synchronized(class0) {
            Iterator iterator0 = PackBufferObject.list.iterator();
            while(true) {
            label_3:
                if(!iterator0.hasNext()) {
                    goto label_10;
                }
                Object object0 = iterator0.next();
                packBufferObject0 = (PackBufferObject)object0;
                if((packBufferObject0.kIl) || packBufferObject0.getBuffer().length < v) {
                    goto label_3;
                }
                packBufferObject0.kIl = true;
                break;
            }
        }
        return packBufferObject0;
        try {
        label_10:
            packBufferObject1 = new PackBufferObject(v);
            PackBufferObject.list.add(packBufferObject1);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return packBufferObject1;
    }

    public void dym() {
    }

    public byte[] getBuffer() {
    }

    public void ut(boolean z) {
        this.isRepeat = z;
    }
}

