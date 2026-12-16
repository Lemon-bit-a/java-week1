package com.example.demo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class TokenStore {
    public static final Map<String, String> TOKENS = new ConcurrentHashMap<>();
}
