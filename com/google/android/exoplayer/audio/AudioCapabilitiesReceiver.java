package com.google.android.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public final class AudioCapabilitiesReceiver {
    final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
        private HdmiAudioPlugBroadcastReceiver(AudioCapabilitiesReceiver audioCapabilitiesReceiver0) {
        }

        HdmiAudioPlugBroadcastReceiver(AudioCapabilitiesReceiver audioCapabilitiesReceiver0, com.google.android.exoplayer.audio.AudioCapabilitiesReceiver.1 audioCapabilitiesReceiver$10) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

    public interface Listener {
        void onAudioCapabilitiesChanged(AudioCapabilities arg1);
    }

    AudioCapabilities audioCapabilities;
    private final Context context;
    private final Listener listener;
    private final BroadcastReceiver receiver;

    public AudioCapabilitiesReceiver(Context context0, Listener audioCapabilitiesReceiver$Listener0) {
    }

    static Listener access$100(AudioCapabilitiesReceiver audioCapabilitiesReceiver0) {
    }

    public AudioCapabilities register() {
        Intent intent0;
        BroadcastReceiver broadcastReceiver0 = this.receiver;
        if(broadcastReceiver0 == null) {
            intent0 = null;
        }
        else {
            IntentFilter intentFilter0 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
            intent0 = this.context.registerReceiver(broadcastReceiver0, intentFilter0);
        }
        this.audioCapabilities = AudioCapabilities.getCapabilities(intent0);
        return this.audioCapabilities;
    }

    public void unregister() {
    }

    class com.google.android.exoplayer.audio.AudioCapabilitiesReceiver.1 {
    }

}

