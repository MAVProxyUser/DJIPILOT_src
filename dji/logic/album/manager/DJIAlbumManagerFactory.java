package dji.logic.album.manager;

import android.content.Context;
import dji.midware.data.config.P3.ProductType;

public class DJIAlbumManagerFactory {
    public static DJIAlbumManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ProductType productType0, String s) {
        DJIAlbumCacheManager.getInstance(context0).xi(s);
        switch(dji.logic.album.manager.DJIAlbumManagerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[productType0.ordinal()]) {
            case 1: 
            case 2: {
                return new DJIAlbumManagerGD610();
            }
            default: {
                return new DJIAlbumManagerDefault();
            }
        }
    }

    class dji.logic.album.manager.DJIAlbumManagerFactory.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;

        static {
            dji.logic.album.manager.DJIAlbumManagerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType = new int[ProductType.values().length];
            try {
                dji.logic.album.manager.DJIAlbumManagerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.GD610_DUAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.logic.album.manager.DJIAlbumManagerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.GD610_TRIPLE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

