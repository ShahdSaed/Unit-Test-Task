/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test.store;

import com.mycompany.unit.testing.account.*;
import com.mycompany.unit.testing.store.*;
import org.junit.jupiter.api.*;

/**
 *
 * @author Shahd
 */

public class StoreTest {

    @Test
    void test() {
        // Arrange
        AccountManager accountManager = new AccountManagerStub();
        Store store = new StoreImpl(accountManager);
        Product product = new Product();
        product.setQuantity(4);
        Customer customer = new Customer();

        // Act
        store.buy(product, customer);

        // Assert
        Assertions.assertEquals(3, product.getQuantity());
    }

    static class AccountManagerStub implements AccountManager {

        @Override
        public void deposit(Customer customer, int amount) {

        }

        @Override
        public String withdraw(Customer customer, int amount) {
            return "success";
        }
    }

}

