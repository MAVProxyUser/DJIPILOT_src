package net.tsz.afinal.annotation.view;

public @interface ViewInject {
    String click();

    int id();

    String itemClick();

    String itemLongClick();

    String longClick();

    Select select();
}

