package kotlin.io;

import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin._Assertions;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

public final class FileTreeWalk implements Sequence {
    static abstract class DirectoryState extends WalkState {
        public DirectoryState(File file0) {
        }
    }

    final class FileTreeWalkIterator extends AbstractIterator {
        final class BottomUpDirectoryState extends DirectoryState {
            private File[] bED;
            private boolean failed;
            private int fileIndex;
            private boolean nyH;
            final FileTreeWalkIterator nyI;

            public BottomUpDirectoryState(FileTreeWalkIterator fileTreeWalk$FileTreeWalkIterator0, File file0) {
            }

            @Override  // kotlin.io.FileTreeWalk$WalkState
            public File eqi() {
            }
        }

        final class SingleFileState extends WalkState {
            final FileTreeWalkIterator nyI;
            private boolean visited;

            public SingleFileState(File file0) {
                Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "rootFile");
                this.nyI = fileTreeWalk$FileTreeWalkIterator0;
                super(file0);
                if(_Assertions.nwb) {
                    boolean z = file0.isFile();
                    if((_Assertions.nwb) && !z) {
                        throw new AssertionError("rootFile must be verified to be file beforehand.");
                    }
                }
            }

            @Override  // kotlin.io.FileTreeWalk$WalkState
            public File eqi() {
            }
        }

        final class TopDownDirectoryState extends DirectoryState {
            private File[] bED;
            private int fileIndex;
            private boolean nyH;
            final FileTreeWalkIterator nyI;

            public TopDownDirectoryState(FileTreeWalkIterator fileTreeWalk$FileTreeWalkIterator0, File file0) {
            }

            @Override  // kotlin.io.FileTreeWalk$WalkState
            public File eqi() {
            }
        }

        private final ArrayDeque nyF;
        final FileTreeWalk nyG;

        public FileTreeWalkIterator(FileTreeWalk fileTreeWalk0) {
        }

        private final DirectoryState Illllllllll(File file0) {
        }

        @Override  // kotlin.collections.AbstractIterator
        public void eoD() {
            File file0 = this.eqh();
            if(file0 != null) {
                this.gr(file0);
                return;
            }
            this.done();
        }

        private final File eqh() {
        }
    }

    static abstract class WalkState {
        private final File root;

        public WalkState(File file0) {
        }

        public abstract File eqi();

        public final File getRoot() {
        }
    }

    private final FileWalkDirection nyA;
    private final Function1 nyB;
    private final Function1 nyC;
    private final Function2 nyD;
    private final int nyE;
    private final File nyz;

    public FileTreeWalk(File file0, FileWalkDirection fileWalkDirection0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(file0, "start");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(fileWalkDirection0, "direction");
        this(file0, fileWalkDirection0, null, null, null, 0, 0x20, null);
    }

    public FileTreeWalk(File file0, FileWalkDirection fileWalkDirection0, int v, DefaultConstructorMarker defaultConstructorMarker0) {
        if((v & 2) != 0) {
            fileWalkDirection0 = FileWalkDirection.TOP_DOWN;
        }
        this(file0, fileWalkDirection0);
    }

    private FileTreeWalk(File file0, FileWalkDirection fileWalkDirection0, Function1 function10, Function1 function11, Function2 function20, int v) {
        this.nyz = file0;
        this.nyA = fileWalkDirection0;
        this.nyB = function10;
        this.nyC = function11;
        this.nyD = function20;
        this.nyE = v;
    }

    FileTreeWalk(File file0, FileWalkDirection fileWalkDirection0, Function1 function10, Function1 function11, Function2 function20, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
        if((v1 & 2) != 0) {
            fileWalkDirection0 = FileWalkDirection.TOP_DOWN;
        }
        this(file0, fileWalkDirection0, function10, function11, function20, ((v1 & 0x20) == 0 ? v : 0x7FFFFFFF));
    }

    public final FileTreeWalk Wwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    public final FileTreeWalk Wwwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    public static final File Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTreeWalk fileTreeWalk0) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTreeWalk fileTreeWalk0) {
    }

    public static final FileWalkDirection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTreeWalk fileTreeWalk0) {
    }

    public static final Function1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTreeWalk fileTreeWalk0) {
        return fileTreeWalk0.nyC;
    }

    public static final Function2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTreeWalk fileTreeWalk0) {
    }

    public final FileTreeWalk Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function2 function20) {
    }

    public static final Function1 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTreeWalk fileTreeWalk0) {
    }

    public final FileTreeWalk Yu(int v) {
    }

    @Override  // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new FileTreeWalkIterator(this);
    }
}

