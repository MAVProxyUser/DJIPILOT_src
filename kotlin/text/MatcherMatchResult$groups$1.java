package kotlin.text;

import java.util.Iterator;
import kotlin.collections.AbstractCollection;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

public final class MatcherMatchResult.groups.1 extends AbstractCollection implements MatchNamedGroupCollection {
    final MatcherMatchResult nCs;

    MatcherMatchResult.groups.1(MatcherMatchResult matcherMatchResult0) {
    }

    @Override  // kotlin.text.MatchNamedGroupCollection
    public MatchGroup Dz(String s) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(s, "name");
        return PlatformImplementationsKt.nyt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MatcherMatchResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nCs), s);
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MatchGroup matchGroup0) {
    }

    @Override  // kotlin.text.MatchGroupCollection
    public MatchGroup YZ(int v) {
        IntRange intRange0 = RegexKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MatcherMatchResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nCs), v);
        if(((int)intRange0.esd()) >= 0) {
            String s = MatcherMatchResult.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nCs).group(v);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwww(s, "matchResult.group(index)");
            return new MatchGroup(s, intRange0);
        }
        return null;
    }

    @Override  // kotlin.collections.AbstractCollection
    public final boolean contains(Object object0) {
    }

    @Override  // kotlin.collections.AbstractCollection
    public int getSize() {
    }

    @Override  // kotlin.collections.AbstractCollection
    public boolean isEmpty() {
    }

    @Override  // kotlin.collections.AbstractCollection
    public Iterator iterator() {
    }
}

