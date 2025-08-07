package dji.midware.usb.P3;

import com.lmax.disruptor.EventFactory;
import com.lmax.disruptor.EventTranslatorOneArg;
import com.lmax.disruptor.RingBuffer;
import dji.midware.data.packages.P3.RecvPack;

public class PackMsgEvent {
    public static class PackMsgEventFactory implements EventFactory {
        public PackMsgEvent dIl() {
        }

        @Override  // com.lmax.disruptor.EventFactory
        public Object newInstance() {
        }
    }

    public static class PackMsgEventProducerWithTranslator {
        private static final EventTranslatorOneArg loj;
        private final RingBuffer ringBuffer;

        static {
        }

        public PackMsgEventProducerWithTranslator(RingBuffer ringBuffer0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecvPack recvPack0) {
        }

        final class dji.midware.usb.P3.PackMsgEvent.PackMsgEventProducerWithTranslator.1 implements EventTranslatorOneArg {
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackMsgEvent packMsgEvent0, long v, RecvPack recvPack0) {
                packMsgEvent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recvPack0);
            }

            @Override  // com.lmax.disruptor.EventTranslatorOneArg
            public void translateTo(Object object0, long v, Object object1) {
            }
        }

    }

    RecvPack loi;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecvPack recvPack0) {
    }

    public RecvPack dIk() {
    }
}

