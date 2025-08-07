package com.dji.industry.pilot.data.repository.object;

import com.dji.industry.pilot.domain.model.media.Album;
import com.dji.industry.pilot.domain.model.media.Media;
import java.util.ArrayList;

public class AircraftAlbum extends Album {
    public AircraftAlbum(ArrayList arrayList0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Album
    public boolean deleteCurrentMedia() {
        return false;
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Album
    public boolean deleteSelectedMedia() {
    }

    @Override  // com.dji.industry.pilot.domain.model.media.Album
    public boolean equals(Object object0) {
        return (object0 instanceof AircraftAlbum) ? this.id == ((AircraftAlbum)object0).id : super.equals(object0);
    }
}

