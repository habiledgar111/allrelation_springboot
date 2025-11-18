package com.example.realtion.util;

import java.lang.reflect.Field;

import javax.management.RuntimeErrorException;

public class Input {
    
    public static <S,T> void inputor(S source, T target){
        try {
            Class <?> dtoClass = source.getClass();
            Class <?> targetClass = source.getClass();

            for(Field dtoField : dtoClass.getDeclaredFields()){
                dtoField.setAccessible(true);
                Object value = dtoField.get(source);

                if(value != null){
                    try {
                        Field targetField = targetClass.getDeclaredField(dtoField.getName());
                        targetField.setAccessible(true);
                        targetField.set(target, value);
                    } catch (NoSuchFieldException ignore) {
                        // TODO: handle exception
                    }
                }
            }
        } catch(IllegalAccessException e){
            throw new RuntimeException("error copying dto to entity",e);
        }
    }
}
