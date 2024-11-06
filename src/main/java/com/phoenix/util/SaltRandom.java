package com.phoenix.util;

import java.util.UUID;

public class SaltRandom {
    public String getRandomSalt() {
        //产生一个随机UUID,全大写
        return UUID.randomUUID().toString().toUpperCase();
    }
}
