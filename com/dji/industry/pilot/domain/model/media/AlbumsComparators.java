package com.dji.industry.pilot.domain.model.media;

import java.util.Comparator;

public class AlbumsComparators {
    private static Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SortingOrder sortingOrder0) {

        final class com.dji.industry.pilot.domain.model.media.AlbumsComparators.3 implements Comparator {
            final SortingOrder dpA;

            com.dji.industry.pilot.domain.model.media.AlbumsComparators.3(SortingOrder sortingOrder0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Album album1) {
                if(com.dji.industry.pilot.domain.model.media.AlbumsComparators.4.dpC[this.dpA.ordinal()] != 1) {
                    if(album0.isPinned() == album1.isPinned()) {
                        return album1.getCount() - album0.getCount();
                    }
                    return album1.isPinned() ? 1 : -1;
                }
                if(album0.isPinned() == album1.isPinned()) {
                    return album0.getCount() - album1.getCount();
                }
                return album0.isPinned() ? -1 : 1;
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    private static Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SortingOrder sortingOrder0) {

        final class com.dji.industry.pilot.domain.model.media.AlbumsComparators.2 implements Comparator {
            final SortingOrder dpA;

            com.dji.industry.pilot.domain.model.media.AlbumsComparators.2(SortingOrder sortingOrder0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Album album1) {
                if(com.dji.industry.pilot.domain.model.media.AlbumsComparators.4.dpC[this.dpA.ordinal()] != 1) {
                    if(album0.isPinned() == album1.isPinned()) {
                        return album1.getName().toLowerCase().compareTo(album0.getName().toLowerCase());
                    }
                    return album1.isPinned() ? 1 : -1;
                }
                if(album0.isPinned() == album1.isPinned()) {
                    return album0.getName().toLowerCase().compareTo(album1.getName().toLowerCase());
                }
                return album0.isPinned() ? -1 : 1;
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    public static Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SortingMode sortingMode0, SortingOrder sortingOrder0) {
    }

    private static Comparator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SortingOrder sortingOrder0) {
        return new Comparator(sortingOrder0) {
            final SortingOrder dpA;

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0, Album album1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        };
    }

    class com.dji.industry.pilot.domain.model.media.AlbumsComparators.4 {
        static final int[] dpB;
        static final int[] dpC;

        static {
        }
    }

}

