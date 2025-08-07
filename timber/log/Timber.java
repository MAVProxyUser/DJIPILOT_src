package timber.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public final class Timber {
    public static class DebugTree extends Tree {
        private static final Pattern ANONYMOUS_CLASS;
        private static final int CALL_STACK_INDEX;
        private static final int MAX_LOG_LENGTH;
        private static final int MAX_TAG_LENGTH;

        static {
        }

        protected String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StackTraceElement stackTraceElement0) {
        }

        @Override  // timber.log.Timber$Tree
        final String getTag() {
        }

        @Override  // timber.log.Timber$Tree
        protected void log(int v, String s, String s1, Throwable throwable0) {
        }
    }

    public static abstract class Tree {
        final ThreadLocal nKi;

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0, String s, Object[] arr_object) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object[] arr_object) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, String s, Object[] arr_object) {
        }

        public void aD(Throwable throwable0) {
        }

        public void aE(Throwable throwable0) {
        }

        public void aF(Throwable throwable0) {
        }

        public void aG(Throwable throwable0) {
        }

        public void aH(Throwable throwable0) {
        }

        public void d(String s, Object[] arr_object) {
        }

        public void d(Throwable throwable0, String s, Object[] arr_object) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(3, throwable0, s, arr_object);
        }

        public void e(String s, Object[] arr_object) {
        }

        public void e(Throwable throwable0, String s, Object[] arr_object) {
        }

        protected String formatMessage(String s, Object[] arr_object) {
        }

        private String getStackTraceString(Throwable throwable0) {
        }

        String getTag() {
            String s = (String)this.nKi.get();
            if(s != null) {
                this.nKi.remove();
            }
            return s;
        }

        public void i(String s, Object[] arr_object) {
        }

        public void i(Throwable throwable0, String s, Object[] arr_object) {
        }

        @Deprecated
        protected boolean isLoggable(int v) {
            return true;
        }

        protected boolean isLoggable(String s, int v) {
        }

        protected abstract void log(int arg1, String arg2, String arg3, Throwable arg4);

        public void log(int v, Throwable throwable0, String s, Object[] arr_object) {
        }

        public void v(String s, Object[] arr_object) {
        }

        public void v(Throwable throwable0, String s, Object[] arr_object) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(2, throwable0, s, arr_object);
        }

        public void w(String s, Object[] arr_object) {
        }

        public void w(Throwable throwable0, String s, Object[] arr_object) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(5, throwable0, s, arr_object);
        }

        public void wtf(String s, Object[] arr_object) {
        }

        public void wtf(Throwable throwable0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(7, throwable0, null, new Object[0]);
        }
    }

    private static final Tree[] nKe;
    private static final List nKf;
    static volatile Tree[] nKg;
    private static final Tree nKh;

    static {
        Timber.nKe = new Tree[0];
        Timber.nKf = new ArrayList();
        Timber.nKg = Timber.nKe;
        Timber.nKh = new Tree() {
            {
                super();
            }

            @Override  // timber.log.Timber$Tree
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) {
            }

            @Override  // timber.log.Timber$Tree
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object[] arr_object) {
                Tree[] arr_timber$Tree = Timber.nKg;
                for(int v1 = 0; v1 < arr_timber$Tree.length; ++v1) {
                    arr_timber$Tree[v1].Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, s, arr_object);
                }
            }

            @Override  // timber.log.Timber$Tree
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void aD(Throwable throwable0) {
            }

            @Override  // timber.log.Timber$Tree
            public void aE(Throwable throwable0) {
            }

            @Override  // timber.log.Timber$Tree
            public void aF(Throwable throwable0) {
            }

            @Override  // timber.log.Timber$Tree
            public void aG(Throwable throwable0) {
                Tree[] arr_timber$Tree = Timber.nKg;
                for(int v = 0; v < arr_timber$Tree.length; ++v) {
                    arr_timber$Tree[v].aG(throwable0);
                }
            }

            @Override  // timber.log.Timber$Tree
            public void aH(Throwable throwable0) {
            }

            @Override  // timber.log.Timber$Tree
            public void d(String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void d(Throwable throwable0, String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void e(String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void e(Throwable throwable0, String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void i(String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void i(Throwable throwable0, String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            protected void log(int v, String s, String s1, Throwable throwable0) {
            }

            @Override  // timber.log.Timber$Tree
            public void log(int v, Throwable throwable0, String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void v(String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void v(Throwable throwable0, String s, Object[] arr_object) {
                Tree[] arr_timber$Tree = Timber.nKg;
                for(int v = 0; v < arr_timber$Tree.length; ++v) {
                    arr_timber$Tree[v].v(throwable0, s, arr_object);
                }
            }

            @Override  // timber.log.Timber$Tree
            public void w(String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void w(Throwable throwable0, String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void wtf(String s, Object[] arr_object) {
            }

            @Override  // timber.log.Timber$Tree
            public void wtf(Throwable throwable0) {
            }
        };
    }

    public static Tree EH(String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Throwable throwable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tree timber$Tree0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Object[] arr_object) {
        Timber.nKh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, s, arr_object);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tree timber$Tree0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Tree[] arr_timber$Tree) {
        if(arr_timber$Tree != null) {
            int v = 0;
            while(v < arr_timber$Tree.length) {
                Tree timber$Tree0 = arr_timber$Tree[v];
                if(timber$Tree0 != null) {
                    if(timber$Tree0 != Timber.nKh) {
                        ++v;
                        continue;
                    }
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
                throw new NullPointerException("trees contains null");
            }
            List list0 = Timber.nKf;
            synchronized(list0) {
                Collections.addAll(Timber.nKf, arr_timber$Tree);
                Timber.nKg = (Tree[])Timber.nKf.toArray(new Tree[Timber.nKf.size()]);
                return;
            }
        }
        throw new NullPointerException("trees == null");
    }

    public static void aD(Throwable throwable0) {
    }

    public static void aE(Throwable throwable0) {
    }

    public static void aF(Throwable throwable0) {
    }

    public static void aG(Throwable throwable0) {
    }

    public static void aH(Throwable throwable0) {
        Timber.nKh.aH(throwable0);
    }

    public static void d(String s, Object[] arr_object) {
    }

    public static void d(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void e(String s, Object[] arr_object) {
    }

    public static void e(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static Tree ewL() {
    }

    public static void ewM() {
    }

    public static List ewN() {
    }

    public static int ewO() {
    }

    public static void i(String s, Object[] arr_object) {
    }

    public static void i(Throwable throwable0, String s, Object[] arr_object) {
        Timber.nKh.i(throwable0, s, arr_object);
    }

    public static void log(int v, Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void v(String s, Object[] arr_object) {
    }

    public static void v(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void w(String s, Object[] arr_object) {
    }

    public static void w(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void wtf(String s, Object[] arr_object) {
        Timber.nKh.wtf(s, arr_object);
    }

    public static void wtf(Throwable throwable0) {
    }
}

