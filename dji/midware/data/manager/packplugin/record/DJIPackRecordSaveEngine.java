package dji.midware.data.manager.packplugin.record;

import com.lmax.disruptor.EventFactory;
import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.dsl.Disruptor;
import java.io.FileOutputStream;
import java.util.concurrent.ThreadFactory;

public class DJIPackRecordSaveEngine implements EventHandler {
    final class PackRecordEventFactory implements EventFactory {
        final DJIPackRecordSaveEngine khM;

        private PackRecordEventFactory(DJIPackRecordSaveEngine dJIPackRecordSaveEngine0) {
        }

        PackRecordEventFactory(DJIPackRecordSaveEngine dJIPackRecordSaveEngine0, dji.midware.data.manager.packplugin.record.DJIPackRecordSaveEngine.1 dJIPackRecordSaveEngine$10) {
        }

        public PluginPackRecordEvent dql() {
        }

        @Override  // com.lmax.disruptor.EventFactory
        public Object newInstance() {
        }
    }

    private Disruptor khJ;
    private FileOutputStream khK;
    ThreadFactory khL;

    DJIPackRecordSaveEngine(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIV1Pack4Save cmdPackPlugin$DJIV1Pack4Save0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PluginPackRecordEvent pluginPackRecordEvent0, long v, boolean z) throws Exception {
    }

    public void onDestroy() {
    }

    @Override  // com.lmax.disruptor.EventHandler
    public void onEvent(Object object0, long v, boolean z) throws Exception {
    }

    class dji.midware.data.manager.packplugin.record.DJIPackRecordSaveEngine.1 implements ThreadFactory {
        final DJIPackRecordSaveEngine khM;

        dji.midware.data.manager.packplugin.record.DJIPackRecordSaveEngine.1(DJIPackRecordSaveEngine dJIPackRecordSaveEngine0) {
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

}

