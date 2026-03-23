package com.example;
public class Calculator {
    private Operations ops = new Operations();
    public int performAdd(int a, int b) {
        return ops.add(a, b);
    }
}
