package com.google.android.datatransport.cct.a;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.IOException;

public final class zzb implements Configurator {
    static final class zza implements ObjectEncoder {
        static final zza zza;

        static {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class com.google.android.datatransport.cct.a.zzb.zzb implements ObjectEncoder {
        static final com.google.android.datatransport.cct.a.zzb.zzb zza;

        static {
            com.google.android.datatransport.cct.a.zzb.zzb.zza = new com.google.android.datatransport.cct.a.zzb.zzb();
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class zzc implements ObjectEncoder {
        static final zzc zza;

        static {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class zzd implements ObjectEncoder {
        static final zzd zza;

        static {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class zze implements ObjectEncoder {
        static final zze zza;

        static {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    static final class zzf implements ObjectEncoder {
        static final zzf zza;

        static {
        }

        @Override  // com.google.firebase.encoders.Encoder
        public void encode(Object object0, Object object1) throws IOException {
        }
    }

    public static final Configurator zza;

    static {
    }

    @Override  // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig0) {
        encoderConfig0.registerEncoder(zzo.class, com.google.android.datatransport.cct.a.zzb.zzb.zza);
        encoderConfig0.registerEncoder(com.google.android.datatransport.cct.a.zze.class, com.google.android.datatransport.cct.a.zzb.zzb.zza);
        encoderConfig0.registerEncoder(zzr.class, zze.zza);
        encoderConfig0.registerEncoder(zzk.class, zze.zza);
        encoderConfig0.registerEncoder(zzp.class, zzc.zza);
        encoderConfig0.registerEncoder(zzg.class, zzc.zza);
        encoderConfig0.registerEncoder(com.google.android.datatransport.cct.a.zza.class, zza.zza);
        encoderConfig0.registerEncoder(com.google.android.datatransport.cct.a.zzd.class, zza.zza);
        encoderConfig0.registerEncoder(zzq.class, zzd.zza);
        encoderConfig0.registerEncoder(zzi.class, zzd.zza);
        encoderConfig0.registerEncoder(zzt.class, zzf.zza);
        encoderConfig0.registerEncoder(zzn.class, zzf.zza);
    }
}

