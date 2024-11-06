package com.phoenix.util;

import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.lang.util.ByteSource;

public class ConfPassword {
    public String getPassword(String password, String salt, int times) {
        //可选择加密方式&加密次数
        //SHA256算法不需要多次迭代即可保证安全性，但是谨慎期间选择多次迭代
        SimpleHash simpleHash = new SimpleHash("SHA-256", password, ByteSource.Util.bytes(salt), times);
        return simpleHash.toString();
    }
}
