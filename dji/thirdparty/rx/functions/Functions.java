package dji.thirdparty.rx.functions;

public final class Functions {
    private Functions() {
        throw new IllegalStateException("No instances!");
    }

    public static FuncN fromAction(Action0 action00) {

        final class dji.thirdparty.rx.functions.Functions.11 implements FuncN {
            final Action0 val$f;

            dji.thirdparty.rx.functions.Functions.11(Action0 action00) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }

            public Void call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromAction(Action1 action10) {

        final class dji.thirdparty.rx.functions.Functions.12 implements FuncN {
            final Action1 val$f;

            dji.thirdparty.rx.functions.Functions.12(Action1 action10) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }

            public Void call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromAction(Action2 action20) {

        final class dji.thirdparty.rx.functions.Functions.13 implements FuncN {
            final Action2 val$f;

            dji.thirdparty.rx.functions.Functions.13(Action2 action20) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }

            public Void call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromAction(Action3 action30) {

        final class dji.thirdparty.rx.functions.Functions.14 implements FuncN {
            final Action3 val$f;

            dji.thirdparty.rx.functions.Functions.14(Action3 action30) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }

            public Void call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromFunc(Func0 func00) {

        final class dji.thirdparty.rx.functions.Functions.1 implements FuncN {
            final Func0 val$f;

            dji.thirdparty.rx.functions.Functions.1(Func0 func00) {
                this.val$f = func00;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromFunc(Func1 func10) {
        return new FuncN(func10) {
            final Func1 val$f;

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        };
    }

    public static FuncN fromFunc(Func2 func20) {

        final class dji.thirdparty.rx.functions.Functions.3 implements FuncN {
            final Func2 val$f;

            dji.thirdparty.rx.functions.Functions.3(Func2 func20) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromFunc(Func3 func30) {

        final class dji.thirdparty.rx.functions.Functions.4 implements FuncN {
            final Func3 val$f;

            dji.thirdparty.rx.functions.Functions.4(Func3 func30) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromFunc(Func4 func40) {

        final class dji.thirdparty.rx.functions.Functions.5 implements FuncN {
            final Func4 val$f;

            dji.thirdparty.rx.functions.Functions.5(Func4 func40) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
                if(arr_object.length == 4) {
                    return this.val$f.call(arr_object[0], arr_object[1], arr_object[2], arr_object[3]);
                }
                throw new RuntimeException("Func4 expecting 4 arguments.");
            }
        }

    }

    public static FuncN fromFunc(Func5 func50) {

        final class dji.thirdparty.rx.functions.Functions.6 implements FuncN {
            final Func5 val$f;

            dji.thirdparty.rx.functions.Functions.6(Func5 func50) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
                if(arr_object.length == 5) {
                    return this.val$f.call(arr_object[0], arr_object[1], arr_object[2], arr_object[3], arr_object[4]);
                }
                throw new RuntimeException("Func5 expecting 5 arguments.");
            }
        }

    }

    public static FuncN fromFunc(Func6 func60) {

        final class dji.thirdparty.rx.functions.Functions.7 implements FuncN {
            final Func6 val$f;

            dji.thirdparty.rx.functions.Functions.7(Func6 func60) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromFunc(Func7 func70) {

        final class dji.thirdparty.rx.functions.Functions.8 implements FuncN {
            final Func7 val$f;

            dji.thirdparty.rx.functions.Functions.8(Func7 func70) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }

    public static FuncN fromFunc(Func8 func80) {

        final class dji.thirdparty.rx.functions.Functions.9 implements FuncN {
            final Func8 val$f;

            dji.thirdparty.rx.functions.Functions.9(Func8 func80) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
                if(arr_object.length == 8) {
                    return this.val$f.call(arr_object[0], arr_object[1], arr_object[2], arr_object[3], arr_object[4], arr_object[5], arr_object[6], arr_object[7]);
                }
                throw new RuntimeException("Func8 expecting 8 arguments.");
            }
        }

    }

    public static FuncN fromFunc(Func9 func90) {

        final class dji.thirdparty.rx.functions.Functions.10 implements FuncN {
            final Func9 val$f;

            dji.thirdparty.rx.functions.Functions.10(Func9 func90) {
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
                if(arr_object.length == 9) {
                    return this.val$f.call(arr_object[0], arr_object[1], arr_object[2], arr_object[3], arr_object[4], arr_object[5], arr_object[6], arr_object[7], arr_object[8]);
                }
                throw new RuntimeException("Func9 expecting 9 arguments.");
            }
        }

    }
}

