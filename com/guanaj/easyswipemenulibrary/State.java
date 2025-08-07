package com.guanaj.easyswipemenulibrary;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class State extends Enum {
    public static final enum State CLOSE;
    public static final enum State LEFTOPEN;
    public static final enum State RIGHTOPEN;
    private static final State[] hUF;

    static {
        State.LEFTOPEN = new State("LEFTOPEN", 0);
        State.RIGHTOPEN = new State("RIGHTOPEN", 1);
        State.CLOSE = new State("CLOSE", 2);
        State.hUF = new State[]{State.LEFTOPEN, State.RIGHTOPEN, State.CLOSE};
    }

    private State(String s, int v) {
    }

    public static State valueOf(String s) {
    }

    public static State[] values() {
    }
}

