package com.example.lab5;
@FunctionalInterface
public interface IdentityExtractor<T>{
    String extract(T item);
}
