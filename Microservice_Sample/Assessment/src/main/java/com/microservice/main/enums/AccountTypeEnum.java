package com.microservice.main.enums;

import java.util.Arrays;

public enum AccountTypeEnum {
    
    Savings("S"),
    Checking("C");

    public final String actType;

    private AccountTypeEnum(String actType){
        this.actType = actType;
    }

    public static AccountTypeEnum fromString(String text) {
        return Arrays.stream(values())
                .filter(a -> a.actType.equalsIgnoreCase(text))
                .findFirst()
                .orElseThrow();
    }
}
