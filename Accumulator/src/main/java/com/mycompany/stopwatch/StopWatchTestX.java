/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stopwatch;

/**
 *
 * @author Shahd
 */

public class StopWatchTestX {

    public static void main(String[] args) {

        // stop watch records minutes
        StopWatch stopWatch = new StopWatch(8);
        stopWatch.record(14);
        int minutes = stopWatch.getMinutes();
        if (minutes != 14) {
            System.out.println("RED");
        } else {
            System.out.println("GREEN");
        }

        stopWatch.record(-5);
        minutes = stopWatch.getMinutes();
        if (minutes != 14) {
            System.out.println("RED");
        } else {
            System.out.println("GREEN");
        }
    }
}


