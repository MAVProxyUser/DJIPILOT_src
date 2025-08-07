package dji.midware.data.manager.P3;

import dji.midware.data.packages.P3.RecvPack;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.data.queue.P3.QueueBase.Msg;

public class BlockUtils {
    private static RecvPack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Msg queueBase$Msg0, SendPack sendPack0, int v) {
    }

    public static void asynSendCmd(SendPack sendPack0) {
        ServiceManager.getInstance().sendmessage(sendPack0);
    }

    public static RecvPack synSendCmd(SendPack sendPack0) {
    }
}

