package com.dji.mapkit.core.models.annotations;

import java.util.List;

public interface DJIPolygon {
    boolean isVisible();

    void remove();

    void setPoints(List arg1);

    void setVisible(boolean arg1);
}

