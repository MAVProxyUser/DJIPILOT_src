package com.dji.industry.pilot.domain.model;

public final class -..Lambda.4TzWM3uIOBJdgAsPhuXKoSLjuFo implements Command {
    public static final -..Lambda.4TzWM3uIOBJdgAsPhuXKoSLjuFo INSTANCE;

    static {
        -..Lambda.4TzWM3uIOBJdgAsPhuXKoSLjuFo.INSTANCE = new -..Lambda.4TzWM3uIOBJdgAsPhuXKoSLjuFo();
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$Command
    public final void execute(Object object0) {
        ((MultiRcProhibitListener)object0).onMultiRcProhibitStateChanged();
    }
}

