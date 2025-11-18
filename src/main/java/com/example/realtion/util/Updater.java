package com.example.realtion.util;

import java.lang.reflect.Field;
import java.util.Objects;

public class Updater {
    public static <S,T> void updateByFieldChecker(S request, T target){
        if (request == null || target == null){
            return;
        }

        for (Field requestField : request.getClass().getDeclaredFields()){
            requestField.setAccessible(true);
            try {
                Object newValue = requestField.get(request);

                if(newValue != null){
                    try {
                        Field targetField = target.getClass().getDeclaredField(requestField.getName());
                        targetField.setAccessible(true);
                        Object oldValue = targetField.get(target);
                        if(!Objects.equals(newValue, oldValue)){
                            targetField.set(target, newValue);
                        }
                    } catch (NoSuchFieldException ignore) {
                        // TODO: handle exception
                    }
                }
            } catch (IllegalAccessException e) {
                // TODO: handle exception
                throw new RuntimeException("error updating field: "+requestField.getName(),e);
            }
        }
    }
}
