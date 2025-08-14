/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.accumulator;

/**
 *
 * @author Shahd
 */

public class TestRunner {
    int total, succeeded, failed;

    public void execute(String name, Runnable test) {
        try {
            test.run();
            succeeded++;
        } catch (RuntimeException ex) {
            failed++;
            System.out.println("Failed test case: " + name + ": " + ex.getMessage());
        }
        total++;
    }

    public void printSummary() {
        System.out.println("Testing completed total: " + total + " succeeded: " + succeeded + " failed: " + failed);
    }
}

