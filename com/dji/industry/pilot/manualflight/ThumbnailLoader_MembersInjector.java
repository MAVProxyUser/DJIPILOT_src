package com.dji.industry.pilot.manualflight;

import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ThumbnailLoader_MembersInjector implements MembersInjector {
    private final Provider dFo;
    private final Provider dJs;
    private final Provider eUO;

    public ThumbnailLoader_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader thumbnailLoader0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new ThumbnailLoader_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader thumbnailLoader0, AircraftRepository aircraftRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader thumbnailLoader0, CameraRepository cameraRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThumbnailLoader thumbnailLoader0, MediaRepository mediaRepository0) {
    }
}

