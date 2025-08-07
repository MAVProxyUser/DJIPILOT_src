package com.dji.industry.pilot.domain.model.media;

import java.io.File;
import java.io.FilenameFilter;
import java.util.HashSet;

public class ImageFileFilter implements FilenameFilter {
    private HashSet dpE;
    private static String[] dpF;
    private static String[] dpG;
    private static String[] dpH;

    static {
    }

    private ImageFileFilter(FilterMode filterMode0) {
    }

    public ImageFileFilter(boolean z) {
    }

    @Override
    public boolean accept(File file0, String s) {
    }

    class com.dji.industry.pilot.domain.model.media.ImageFileFilter.1 {
        static final int[] dpz;

        static {
            com.dji.industry.pilot.domain.model.media.ImageFileFilter.1.dpz = new int[FilterMode.values().length];
            try {
                com.dji.industry.pilot.domain.model.media.ImageFileFilter.1.dpz[FilterMode.IMAGES.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.domain.model.media.ImageFileFilter.1.dpz[FilterMode.VIDEO.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.domain.model.media.ImageFileFilter.1.dpz[FilterMode.GIF.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.domain.model.media.ImageFileFilter.1.dpz[FilterMode.NO_VIDEO.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.domain.model.media.ImageFileFilter.1.dpz[FilterMode.ALL.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

