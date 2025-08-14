/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.unit.testing.account;

/**
 *
 * @author Shahd
 */

public interface AccountManager {

    void deposit(Customer customer, int amount);

    String withdraw(Customer customer, int amount);

}
