/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stopwatch;

/**
 *
 * @author Shahd
 */

public class StopWatch {
    
    private int dailyWorkingHours;
    private int minutes;
    private int hours;
    private int days;
    
    public StopWatch(int dailyWorkingHours) {
        this.dailyWorkingHours = dailyWorkingHours;
        this.minutes = 0;
        this.hours = 0;
        this.days = 0;
    }
    
    public int getMinutes() {
        return minutes;
    }
        
    public int getHours() {
        return hours;
    }
    public int getDays() {
        return days;
    }
    
    public void record(int minutes) {
        if(minutes >= 0)
            this.minutes += minutes;
        else
            this.minutes += 0;
        checkTheMinutes();
        checkTheHours();
    }
    
    
    private void checkTheMinutes() {
        while(this.minutes >= 60){
            this.minutes -= 60;
            this.hours ++;
        }
    }
    
    private void checkTheHours() {
        while(this.hours >= this.dailyWorkingHours){
            this.hours -= dailyWorkingHours;
            this.days ++;
        }
        while(this.hours < this.dailyWorkingHours && this.hours >= 24){
            this.hours -= 24;
            this.days ++;
        }
    }
}
