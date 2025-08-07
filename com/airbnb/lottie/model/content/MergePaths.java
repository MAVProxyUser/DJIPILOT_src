package com.airbnb.lottie.model.content;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.MergePathsContent;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.Logger;

public class MergePaths implements ContentModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MergePathsMode extends Enum {
        public static final enum MergePathsMode ADD;
        public static final enum MergePathsMode EXCLUDE_INTERSECTIONS;
        public static final enum MergePathsMode INTERSECT;
        public static final enum MergePathsMode MERGE;
        public static final enum MergePathsMode SUBTRACT;
        private static final MergePathsMode[] bhJ;

        static {
        }

        private MergePathsMode(String s, int v) {
        }

        public static MergePathsMode forId(int v) {
        }

        public static MergePathsMode valueOf(String s) {
        }

        public static MergePathsMode[] values() {
        }
    }

    private final MergePathsMode bhI;
    private final boolean hidden;
    private final String name;

    public MergePaths(String s, MergePathsMode mergePaths$MergePathsMode0, boolean z) {
    }

    @Override  // com.airbnb.lottie.model.content.ContentModel
    public Content Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieDrawable lottieDrawable0, BaseLayer baseLayer0) {
        if(!lottieDrawable0.uf()) {
            Logger.warning("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new MergePathsContent(this);
    }

    public String getName() {
    }

    public boolean isHidden() {
    }

    @Override
    public String toString() {
    }

    public MergePathsMode vK() {
    }
}

