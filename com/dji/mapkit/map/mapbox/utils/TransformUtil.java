package com.dji.mapkit.map.mapbox.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.dji.mapkit.core.camera.DJICameraUpdate;
import com.dji.mapkit.core.camera.DJICameraUpdateFactory.CameraBoundsUpdate;
import com.dji.mapkit.core.camera.DJICameraUpdateFactory.CameraPositionUpdate;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.DJILatLngBounds;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.camera.CameraUpdate;
import com.mapbox.mapboxsdk.camera.CameraUpdateFactory;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.geometry.LatLngBounds.Builder;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class TransformUtil {
    public static final float hdZ;
    private static final float hea;

    public static final LatLng Illlllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    public static final DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    public static final Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DJIBitmapDescriptor dJIBitmapDescriptor0) {
    }

    public static final DJICameraPosition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPosition cameraPosition0) {
    }

    public static final CameraUpdate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate dJICameraUpdate0, CameraPosition cameraPosition0) {
        LatLng latLng0;
        CameraUpdate cameraUpdate0;
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(dJICameraUpdate0, "cameraUpdate");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(cameraPosition0, "cameraPosition");
        if((dJICameraUpdate0 instanceof CameraBoundsUpdate)) {
            DJILatLngBounds dJILatLngBounds0 = ((CameraBoundsUpdate)dJICameraUpdate0).bSk();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLngBounds0, "cameraUpdate.bounds");
            DJILatLng dJILatLng0 = dJILatLngBounds0.bSu();
            DJILatLngBounds dJILatLngBounds1 = ((CameraBoundsUpdate)dJICameraUpdate0).bSk();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLngBounds1, "cameraUpdate.bounds");
            DJILatLng dJILatLng1 = dJILatLngBounds1.bSv();
            if(Intrinsics.areEqual(dJILatLng0, dJILatLng1)) {
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, "northeast");
                cameraUpdate0 = CameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwww(TransformUtil.Illlllllllllllllllllll(dJILatLng0));
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(cameraUpdate0, "CameraUpdateFactory.newL…fromDJILatLng(northeast))");
                return cameraUpdate0;
            }
            Builder latLngBounds$Builder0 = new Builder();
            LatLng[] arr_latLng = new LatLng[2];
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, "northeast");
            arr_latLng[0] = TransformUtil.Illlllllllllllllllllll(dJILatLng0);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng1, "southwest");
            arr_latLng[1] = TransformUtil.Illlllllllllllllllllll(dJILatLng1);
            cameraUpdate0 = CameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(latLngBounds$Builder0.dK(CollectionsKt.listOf(arr_latLng)).cqn(), ((CameraBoundsUpdate)dJICameraUpdate0).getPaddingLeft() + ((CameraBoundsUpdate)dJICameraUpdate0).getPadding(), ((CameraBoundsUpdate)dJICameraUpdate0).getPaddingTop() + ((CameraBoundsUpdate)dJICameraUpdate0).getPadding(), ((CameraBoundsUpdate)dJICameraUpdate0).getPaddingRight() + ((CameraBoundsUpdate)dJICameraUpdate0).getPadding(), ((CameraBoundsUpdate)dJICameraUpdate0).getPaddingBottom() + ((CameraBoundsUpdate)dJICameraUpdate0).getPadding());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(cameraUpdate0, "CameraUpdateFactory.newL…ate.padding\n            )");
            return cameraUpdate0;
        }
        if((dJICameraUpdate0 instanceof CameraPositionUpdate)) {
            DJILatLng dJILatLng2 = ((CameraPositionUpdate)dJICameraUpdate0).bSi();
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng2, "cameraUpdate.target");
            if(dJILatLng2.isAvailable()) {
                DJILatLng dJILatLng3 = ((CameraPositionUpdate)dJICameraUpdate0).bSi();
                Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng3, "cameraUpdate.target");
                latLng0 = TransformUtil.Illlllllllllllllllllll(dJILatLng3);
            }
            else {
                latLng0 = cameraPosition0.target;
            }
            double f = Float.isNaN(((CameraPositionUpdate)dJICameraUpdate0).getBearing()) ? cameraPosition0.bearing : ((double)((CameraPositionUpdate)dJICameraUpdate0).getBearing());
            double f1 = Float.isNaN(((CameraPositionUpdate)dJICameraUpdate0).bSj()) ? cameraPosition0.tilt : ((double)((CameraPositionUpdate)dJICameraUpdate0).bSj());
            double f2 = Float.isNaN(((CameraPositionUpdate)dJICameraUpdate0).getZoom()) ? cameraPosition0.zoom : ((double)((CameraPositionUpdate)dJICameraUpdate0).getZoom());
            CameraUpdate cameraUpdate1 = CameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new com.mapbox.mapboxsdk.camera.CameraPosition.Builder().Wwwwwwwwwwwwwwwwwwwwww(latLng0).Kkkkkkkkkkkkkkkkkk(f).Kkkkkkkkkkkkkkkkk(f1).Kkkkkkkkkkkkkkkk(f2).cpO());
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(cameraUpdate1, "CameraUpdateFactory.newC…tilt).zoom(zoom).build())");
            return cameraUpdate1;
        }
        CameraUpdate cameraUpdate2 = CameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwww(new LatLng(0.0, 0.0));
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(cameraUpdate2, "CameraUpdateFactory.newLatLng(LatLng(0.0, 0.0))");
        return cameraUpdate2;
    }
}

