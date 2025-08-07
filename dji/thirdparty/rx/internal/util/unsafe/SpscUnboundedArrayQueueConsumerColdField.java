package dji.thirdparty.rx.internal.util.unsafe;

abstract class SpscUnboundedArrayQueueConsumerColdField extends SpscUnboundedArrayQueueL2Pad {
    protected Object[] consumerBuffer;
    protected long consumerMask;

}

