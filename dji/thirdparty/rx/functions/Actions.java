package dji.thirdparty.rx.functions;

public final class Actions {
    public static final class EmptyAction implements Action0, Action1, Action2, Action3, Action4, Action5, Action6, Action7, Action8, Action9, ActionN {
        @Override  // dji.thirdparty.rx.functions.Action0
        public void call() {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action2
        public void call(Object object0, Object object1) {
        }

        @Override  // dji.thirdparty.rx.functions.Action3
        public void call(Object object0, Object object1, Object object2) {
        }

        @Override  // dji.thirdparty.rx.functions.Action4
        public void call(Object object0, Object object1, Object object2, Object object3) {
        }

        @Override  // dji.thirdparty.rx.functions.Action5
        public void call(Object object0, Object object1, Object object2, Object object3, Object object4) {
        }

        @Override  // dji.thirdparty.rx.functions.Action6
        public void call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        }

        @Override  // dji.thirdparty.rx.functions.Action7
        public void call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
        }

        @Override  // dji.thirdparty.rx.functions.Action8
        public void call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        }

        @Override  // dji.thirdparty.rx.functions.Action9
        public void call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
        }

        @Override  // dji.thirdparty.rx.functions.ActionN
        public void call(Object[] arr_object) {
        }
    }

    private static final EmptyAction EMPTY_ACTION;

    static {
    }

    public static EmptyAction empty() {
    }

    public static Func0 toFunc(Action0 action00) {
    }

    public static Func0 toFunc(Action0 action00, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.1 implements Func0 {
            final Action0 val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.1(Action0 action00, Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func0
            public Object call() {
            }
        }

    }

    public static Func1 toFunc(Action1 action10) {
    }

    public static Func1 toFunc(Action1 action10, Object object0) {
        return new Func1(action10, object0) {
            final Action1 val$action;
            final Object val$result;

            @Override  // dji.thirdparty.rx.functions.Func1
            public Object call(Object object0) {
            }
        };
    }

    public static Func2 toFunc(Action2 action20) {
    }

    public static Func2 toFunc(Action2 action20, Object object0) {
        return new Func2(action20, object0) {
            final Action2 val$action;
            final Object val$result;

            @Override  // dji.thirdparty.rx.functions.Func2
            public Object call(Object object0, Object object1) {
            }
        };
    }

    public static Func3 toFunc(Action3 action30) {
    }

    public static Func3 toFunc(Action3 action30, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.4 implements Func3 {
            final Action3 val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.4(Action3 action30, Object object0) {
                this.val$action = action30;
                this.val$result = object0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Func3
            public Object call(Object object0, Object object1, Object object2) {
            }
        }

    }

    public static Func4 toFunc(Action4 action40) {
    }

    public static Func4 toFunc(Action4 action40, Object object0) {
        return new Func4(action40, object0) {
            final Action4 val$action;
            final Object val$result;

            @Override  // dji.thirdparty.rx.functions.Func4
            public Object call(Object object0, Object object1, Object object2, Object object3) {
            }
        };
    }

    public static Func5 toFunc(Action5 action50) {
        return Actions.toFunc(action50, ((Void)0));
    }

    public static Func5 toFunc(Action5 action50, Object object0) {
        return new Func5(action50, object0) {
            final Action5 val$action;
            final Object val$result;

            @Override  // dji.thirdparty.rx.functions.Func5
            public Object call(Object object0, Object object1, Object object2, Object object3, Object object4) {
            }
        };
    }

    public static Func6 toFunc(Action6 action60) {
        return Actions.toFunc(action60, ((Void)0));
    }

    public static Func6 toFunc(Action6 action60, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.7 implements Func6 {
            final Action6 val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.7(Action6 action60, Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func6
            public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
            }
        }

    }

    public static Func7 toFunc(Action7 action70) {
    }

    public static Func7 toFunc(Action7 action70, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.8 implements Func7 {
            final Action7 val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.8(Action7 action70, Object object0) {
                this.val$action = action70;
                this.val$result = object0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Func7
            public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
            }
        }

    }

    public static Func8 toFunc(Action8 action80) {
    }

    public static Func8 toFunc(Action8 action80, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.9 implements Func8 {
            final Action8 val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.9(Action8 action80, Object object0) {
                this.val$action = action80;
                this.val$result = object0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Func8
            public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
            }
        }

    }

    public static Func9 toFunc(Action9 action90) {
    }

    public static Func9 toFunc(Action9 action90, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.10 implements Func9 {
            final Action9 val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.10(Action9 action90, Object object0) {
            }

            @Override  // dji.thirdparty.rx.functions.Func9
            public Object call(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
                this.val$action.call(object0, object1, object2, object3, object4, object5, object6, object7, object8);
                return this.val$result;
            }
        }

    }

    public static FuncN toFunc(ActionN actionN0) {
    }

    public static FuncN toFunc(ActionN actionN0, Object object0) {

        final class dji.thirdparty.rx.functions.Actions.11 implements FuncN {
            final ActionN val$action;
            final Object val$result;

            dji.thirdparty.rx.functions.Actions.11(ActionN actionN0, Object object0) {
                this.val$action = actionN0;
                this.val$result = object0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.FuncN
            public Object call(Object[] arr_object) {
            }
        }

    }
}

