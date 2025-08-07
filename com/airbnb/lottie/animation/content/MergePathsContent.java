package com.airbnb.lottie.animation.content;

import android.graphics.Path.Op;
import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.List;
import java.util.ListIterator;

public class MergePathsContent implements GreedyContent, PathContent {
    private final List beR;
    private final Path bfj;
    private final Path bfk;
    private final MergePaths bfl;
    private final String name;
    private final Path path;

    public MergePathsContent(MergePaths mergePaths0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path.Op path$Op0) {
    }

    @Override  // com.airbnb.lottie.animation.content.GreedyContent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListIterator listIterator0) {
    }

    @Override  // com.airbnb.lottie.animation.content.Content
    public String getName() {
    }

    @Override  // com.airbnb.lottie.animation.content.PathContent
    public Path getPath() {
    }

    private void uA() {
        for(int v = 0; v < this.beR.size(); ++v) {
            Path path0 = ((PathContent)this.beR.get(v)).getPath();
            this.path.addPath(path0);
        }
    }

    class com.airbnb.lottie.animation.content.MergePathsContent.1 {
        static final int[] bfm;

        static {
        }
    }

}

