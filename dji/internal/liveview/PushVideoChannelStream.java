package dji.internal.liveview;

import dji.midware.liveview.VideoChannelStream.Action;
import dji.midware.liveview.VideoChannelStream.SourceMode;
import dji.midware.liveview.VideoChannelStream;
import dji.midware.liveview.VideoSubscriber.Role;
import java.util.List;

public class PushVideoChannelStream extends VideoChannelStream {
    private List jzo;

    public PushVideoChannelStream(Action videoChannelStream$Action0, SourceMode videoChannelStream$SourceMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Role videoSubscriber$Role0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Role videoSubscriber$Role0) {
        return this.jzo != null && (this.jzo.contains(videoSubscriber$Role0));
    }
}

