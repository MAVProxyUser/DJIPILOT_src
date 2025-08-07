package dji.thirdparty.afinal.core;

import java.util.Collection;

public interface Queue extends Collection {
    @Override
    boolean add(Object arg1);

    Object element();

    boolean offer(Object arg1);

    Object peek();

    Object poll();

    Object remove();
}

