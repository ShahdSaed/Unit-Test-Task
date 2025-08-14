/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.accumulator;

/**
 *
 * @author Shahd
 */

public class Accumulator {
    private static final int LIMIT = 10;
    int sum = 0;

    public int add(int x) {
        sum = (sum + x) % LIMIT;
        return sum;
    }
}

