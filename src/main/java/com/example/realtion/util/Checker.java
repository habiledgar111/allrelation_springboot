package com.example.realtion.util;

public class Checker {

    public static boolean anyNull(Object... objs) {
    for (Object o : objs) if (o == null) return true;
    return false;

}

}
